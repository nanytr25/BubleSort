import java.util.Arrays;

class BubleSort {
    
  void bubleSort(int array[]) {
    int size = array.length;
    // Implementación del método
    for (int i = 0; i < size - 1; i++) {

      boolean swapped = true;
      for (int j = 0; j < size - i - 1; j++) {

        if (array[j] > array[j + 1]) {
          
          int temp = array[j];
          array[j] = array[j + 1];
          array[j + 1] = temp;
          
          swapped = false;
        }
      }
      
      if (swapped == true)
        break;
    }
  }
}