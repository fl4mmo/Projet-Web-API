package ApiInvocation;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.*;

public class WeightedPickTest {

    @Test
    void weighted_pick_respects_rates() {
        // build catalog
        List<InvocationCatalogEntry> items = new ArrayList<>();
        items.add(entry(1, 0.3));
        items.add(entry(2, 0.3));
        items.add(entry(3, 0.3));
        items.add(entry(4, 0.1));

        // service (only uses pickWeighted)
        InvocationService svc = new InvocationService(null, null, null, null);

        int N = 200_000;
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < N; i++) {
            int id = svc.pickWeighted(items).getId();
            counts.merge(id, 1, Integer::sum);
        }

        assertClose(counts.getOrDefault(1,0) / (double) N, 0.3, 0.015);
        assertClose(counts.getOrDefault(2,0) / (double) N, 0.3, 0.015);
        assertClose(counts.getOrDefault(3,0) / (double) N, 0.3, 0.015);
        assertClose(counts.getOrDefault(4,0) / (double) N, 0.1, 0.015);
    }

    private static InvocationCatalogEntry entry(int id, double rate) {
        InvocationCatalogEntry e = new InvocationCatalogEntry();
        e.setId(id);
        e.setLootRate(rate);
        return e;
    }

    private static void assertClose(double value, double expected, double tol) {
        assertTrue(Math.abs(value - expected) <= tol,
                "value=" + value + " expected=" + expected + " tol=" + tol);
    }
}
