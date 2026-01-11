#include <cstddef>

extern "C" {

    struct Result {
        int interuptions;
        int* result_array;
        int amount_of_pages_in_memory;
    };

    bool Is_page_in_result_array(int page, int* result_array, int amount_of_pages_in_memory) {
        for (size_t i = 0; i < amount_of_pages_in_memory; i++) {
            if (page == result_array[i]) return true;
        }
        return false;
    }

    int Find_Index(int page, int* result_array, int amount_of_pages_in_memory) {
        for (size_t i = 0; i < amount_of_pages_in_memory; i++) {
            if (page == result_array[i]) return i;
        }
        return -1;
    }

    int Find_index_MAX_element(int* counter_array, int amount_of_pages_in_memory) {
        int max = -1;
        int tempindex = -1;
        for (size_t i = 0; i < amount_of_pages_in_memory; i++) {
            if (max < counter_array[i]) {
                max = counter_array[i];
                tempindex = i;
            }
        }
        return tempindex;
    }

    Result* LRU(int amount_of_pages_in_memory, int amount_of_incoming_pages, int* array_of_incoming_pages) {
        int interuptions = 0;
        int* result_array = new int[amount_of_pages_in_memory] {0};
        int* counter_array = new int[amount_of_pages_in_memory] {0};

        int tempindex = -1;

        for (size_t i = 0; i < amount_of_incoming_pages; i++) {
            int incomig_page = array_of_incoming_pages[i];

            for (size_t j = 0; j < amount_of_pages_in_memory; j++) {
                counter_array[j]++;
            }

            if (Is_page_in_result_array(incomig_page, result_array, amount_of_pages_in_memory)) {
                tempindex = Find_Index(incomig_page, result_array, amount_of_pages_in_memory);
                counter_array[tempindex] = 0;
            }
            else {
                tempindex = Find_index_MAX_element(counter_array, amount_of_pages_in_memory);
                result_array[tempindex] = incomig_page;
                counter_array[tempindex] = 0;
                interuptions++;
            }
        }

        Result* result = new Result;
        result->amount_of_pages_in_memory = amount_of_pages_in_memory;
        result->interuptions = interuptions;
        result->result_array = result_array;

        delete[] counter_array; 
        return result;
    }

    void free_result(Result* res) {
        delete[] res->result_array;
        delete res;
    }

}
