package jna;

public class JnaManager {

    // Этот метод инкапсулирует всю логику вызова нативной функции
    // Этот метод принимает данные, вызывает нативную функцию и возвращает результат
    public static String runLruAlgorithm(int amount_of_pages_in_memory, int[] array_of_incoming_pages) {
        int amount_of_incoming_pages = array_of_incoming_pages.length;
        String resultString = "";

        Result.ByReference result = null;
        try {
            // Вызов нативной функции
            result = NativeLibrary.INSTANCE.LRU(
                amount_of_pages_in_memory,
                amount_of_incoming_pages,
                array_of_incoming_pages
            );

            // Формирование строки с результатом
            resultString = result.toString();

        } catch (UnsatisfiedLinkError e) {
            System.err.println("Ошибка загрузки нативной библиотеки: " + e.getMessage());
            resultString = "Ошибка на сервере: не удалось загрузить нативную библиотеку.";
        } finally {
            // Обязательно освобождаем память, выделенную в C++
            if (result != null) {
                NativeLibrary.INSTANCE.free_result(result);
            }
        }
        return resultString;
    }
}
