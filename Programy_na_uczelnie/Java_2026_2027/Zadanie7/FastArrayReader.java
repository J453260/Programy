import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class FastArrayReader implements ConcurrentArrayReader {
    private ArrayReader arrayReader;
    private List<Range2D> threadRanges = new ArrayList<>();
    private final List<Tuple> pairs = Collections.synchronizedList(new ArrayList<>());
    private final Map<Integer, List<Index2D>> valuesMap = new ConcurrentHashMap<>();

    @Override
    public void setArrayReader(ArrayReader arrayReader){
        this.arrayReader = arrayReader;
    }

    @Override
    public void setThreadRanges(List<Range2D> threadRanges){
        this.threadRanges = new ArrayList<>(threadRanges);
    }

    @Override
    public void find(){
        valuesMap.clear();
        List<Thread> threads = new ArrayList<>();
        for (Range2D range : threadRanges) {
            Thread t = new Thread(() -> readRange(range));
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();            // po join() wątek jest w stanie TERMINATED
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        buildPairs();
    }

    private void buildPairs() {
        pairs.clear();
        for (List<Index2D> indices : valuesMap.values()) {
            for (int i = 0; i < indices.size(); i++) {
                for (int j = i + 1; j < indices.size(); j++) {
                    pairs.add(new Tuple(indices.get(i), indices.get(j)));
                }
            }
        }
    }

    private void readRange(Range2D range) {
        for (int col = range.cols().min(); col <= range.cols().max(); col++) {
            for (int row = range.rows().min(); row <= range.rows().max(); row++) {
                try {
                    int value = arrayReader.get(col, row);
                    valuesMap.computeIfAbsent(value, k -> Collections.synchronizedList(new ArrayList<>()))
                            .add(new Index2D(col, row));
                } catch (ArrayReader.NoDataException e) {
                    // brak danych pod tym indeksem, więc pomijamy
                }
            }
        }
    }

    @Override
    public List<Tuple> getPairsPositions(){
        return new ArrayList<>(pairs);
    }
}