
import org.example.algos.SelectionSort;
import org.example.metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SelectionSortTest {

    @Test
    public void testEmpty() {
        PerformanceTracker pt = new PerformanceTracker();
        SelectionSort ss = new SelectionSort(pt);
        int[] a = new int[0];
        ss.sort(a);
        assertTrue(SelectionSort.isSorted(a));
    }

    @Test
    public void testSingleElement() {
        PerformanceTracker pt = new PerformanceTracker();
        SelectionSort ss = new SelectionSort(pt);
        int[] a = {42};
        ss.sort(a);
        assertTrue(SelectionSort.isSorted(a));
    }

    @Test
    public void testDuplicates() {
        PerformanceTracker pt = new PerformanceTracker();
        SelectionSort ss = new SelectionSort(pt);
        int[] a = {3, 1, 2, 3, 3, 0, 1};
        ss.sort(a);
        assertTrue(SelectionSort.isSorted(a));
    }

    @Test
    public void testAlreadySorted() {
        PerformanceTracker pt = new PerformanceTracker();
        SelectionSort ss = new SelectionSort(pt);
        int[] a = {1,2,3,4,5};
        ss.sort(a);
        assertTrue(SelectionSort.isSorted(a));
        // Early termination should mean zero swaps
        assertEquals(0, pt.getSwaps());
    }

    @Test
    public void testReverseSorted() {
        PerformanceTracker pt = new PerformanceTracker();
        SelectionSort ss = new SelectionSort(pt);
        int[] a = {5,4,3,2,1,0};
        ss.sort(a);
        assertTrue(SelectionSort.isSorted(a));
    }
}
