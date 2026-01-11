package jna;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;

import java.util.Arrays;
import java.util.List;

// Этот класс должен точно соответствовать структуре Result в C++
@Structure.FieldOrder({"interuptions", "result_array", "amount_of_pages_in_memory"})
public class Result extends Structure {
    public static class ByReference extends Result implements Structure.ByReference {}
    public static class ByValue extends Result implements Structure.ByValue {}

    public int interuptions;
    public Pointer result_array; // C-указатель (int*) становится Pointer в JNA
    public int amount_of_pages_in_memory;

    // Вспомогательный метод для получения данных из указателя в виде Java-массива
    public int[] getResultArray() {
        if (result_array == null) {
            return new int[0];
        }
        return result_array.getIntArray(0, amount_of_pages_in_memory);
    }

    @Override
    public String toString() {
        return "Result{" +
               "interuptions=" + interuptions +
               ", amount_of_pages_in_memory=" + amount_of_pages_in_memory +
               ", resultArray=" + Arrays.toString(getResultArray()) +
               '}';
    }
}
