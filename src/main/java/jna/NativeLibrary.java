package jna;

import com.sun.jna.Library;
import com.sun.jna.Native;

public interface NativeLibrary extends Library {
    // Загрузите вашу нативную библиотеку. 
    // Замените "nativelib" на имя вашего .so файла (без префикса 'lib' и расширения '.so')
    NativeLibrary INSTANCE = Native.load("nativelib", NativeLibrary.class);

    // Объявление функции LRU, соответствующее C++ коду.
    // Result* становится Result.ByReference
    // int* (массивы) становятся int[]
    Result.ByReference LRU(int amount_of_pages_in_memory, int amount_of_incoming_pages, int[] array_of_incoming_pages);

    // Объявление функции для освобождения памяти, выделенной для структуры Result
    void free_result(Result.ByReference result);
}
