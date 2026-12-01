public class Main {

    public static void main(String[] args) {
        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("Arreglo original:");
        mostrarArreglo(numeros);

        invertirArreglo(numeros);

        System.out.println("\nArreglo invertido:");
        mostrarArreglo(numeros);

        System.out.println("\nBusquedas:");
        int pos20 = buscarNumero(numeros, 20);
        imprimirResultadoBusqueda(20, pos20);

        int pos99 = buscarNumero(numeros, 99);
        imprimirResultadoBusqueda(99, pos99);
    }

    public static void mostrarArreglo(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void invertirArreglo(int[] arr) {
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio < fin) {
            int aux = arr[inicio];
            arr[inicio] = arr[fin];
            arr[fin] = aux;

            inicio++;
            fin--;
        }
    }

    public static int buscarNumero(int[] arr, int objetivo) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == objetivo) {
                return i + 1;
            }
        }
        return -1;
    }

    public static void imprimirResultadoBusqueda(int numero, int posicion) {
        if (posicion != -1) {
            System.out.println("El " + numero + " quedo en la posicion " + posicion);
        } else {
            System.out.println("El " + numero + " no esta en el arreglo (-1)");
        }
    }
}
