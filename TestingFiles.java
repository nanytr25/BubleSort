import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestingFiles{

    public static void printIntArray(int[] array){
        if (array == null) {
            System.out.println("El arreglo es nulo.");
            return;
        }
        for (int i=0; i<array.length; i++)
            System.out.println(array[i]);
    }

    public static void main(String[] args) throws IOException{
        Files files = new Files();
        BubleSort sorter = new BubleSort(); // Instancia de BubbleSort
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        String fileNameIn; 
        String fileNameOut; 
        int[] numeros; 

        System.out.println("--------------------------------------");
        System.out.println("Programa que lee, ordena y escribe archivos de números");
        
        System.out.println("Escribe el nombre del archivo de números a leer (e.g., numeros.txt): ");
        fileNameIn = bufer.readLine();
        numeros = files.fileToIntArray(fileNameIn);
        
        if (numeros != null && numeros.length > 0) {
            System.out.println("\n Contenido del arreglo ANTES de ordenar:");
            printIntArray(numeros);

            System.out.println("\n Ordenando el arreglo con Bubble Sort...");
            sorter.bubleSort(numeros); // Llama al método bubbleSort

            System.out.println("\n Contenido del arreglo DESPUÉS de ordenar:");
            printIntArray(numeros);
            
            System.out.println("\nEscribe el nombre del nuevo archivo para guardar los números ordenados (e.g., numeros_ordenados.txt): ");
            fileNameOut = bufer.readLine();
            files.writeIntArrayToFile(fileNameOut, numeros);
            System.out.println("\n Archivo '" + fileNameOut + "' creado y guardado en C:\\archivos\\ con los números ordenados.");

        } else {
             System.out.println("\nNo se pudo leer el archivo o está vacío. La operación de ordenamiento fue omitida.");
        }
        
        System.out.println("\n--------------------------------------");
    }
}