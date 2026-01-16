package jna;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LruNativeLibraryTest {

    @Test
    void lru_withThreeFrames_threeDistinctPages() {
        Result.ByReference result = null;
        try {
            int[] pages = new int[]{1, 2, 3};
            result = NativeLibrary.INSTANCE.LRU(3, pages.length, pages);
            assertNotNull(result);
            result.read();

            assertEquals(3, result.interuptions);
            assertEquals(3, result.amount_of_pages_in_memory);
            assertArrayEquals(new int[]{1, 2, 3}, result.getResultArray());
        } finally {
            if (result != null) {
                NativeLibrary.INSTANCE.free_result(result);
            }
        }
    }

    @Test
    void lru_withTwoFrames_repeatedAccess_noExtraInterruptions() {
        Result.ByReference result = null;
        try {
            int[] pages = new int[]{1, 2, 1, 2};
            result = NativeLibrary.INSTANCE.LRU(2, pages.length, pages);
            assertNotNull(result);
            result.read();

            assertEquals(2, result.interuptions);
            assertEquals(2, result.amount_of_pages_in_memory);
            assertArrayEquals(new int[]{1, 2}, result.getResultArray());
        } finally {
            if (result != null) {
                NativeLibrary.INSTANCE.free_result(result);
            }
        }
    }

    @Test
    void lru_withTwoFrames_threeDistinctPages_evictionOccurs() {
        Result.ByReference result = null;
        try {
            int[] pages = new int[]{1, 2, 3};
            result = NativeLibrary.INSTANCE.LRU(2, pages.length, pages);
            assertNotNull(result);
            result.read();

            assertEquals(3, result.interuptions);
            assertEquals(2, result.amount_of_pages_in_memory);
            assertArrayEquals(new int[]{3, 2}, result.getResultArray());
        } finally {
            if (result != null) {
                NativeLibrary.INSTANCE.free_result(result);
            }
        }
    }
}
