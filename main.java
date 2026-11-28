import java.util.Scanner;

public class main {
    Scanner reader = new Scanner(System.in);
    private MiniHeap heap;

    public void pausa() {
        System.out.println("\n Presione Enter para continuar...");
        new java.util.Scanner(System.in).nextLine();
    }

    public void limpiaConsola() {
        try {
            String sistemOperativo = System.getProperty("os.name");
            if (sistemOperativo.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void bInsertar() {
        System.out.print("Digite el valor entero a insertar (>= 0): ");
        int valor = reader.nextInt();
        reader.nextLine();
        heap.insertar(valor);
        System.out.println("\n    Proceso de inserción finalizado.");
        heap.imprimirMonticulo();
    }

    private void bPop() {
        int eliminado = heap.pop();
        if (eliminado != -1) {
            System.out.println("\n    Elemento mínimo extraído con pop(): " + eliminado);
        }
        heap.imprimirMonticulo();
    }

    private void bPeek() {
        int cima = heap.peek();
        if (cima != -1) {
            System.out.println("\n    Elemento en la cima (mínimo actual): " + cima);
        }
    }

    private void bHeapify() {
        System.out.print("Digite la cantidad de elementos del arreglo: ");
        int n = reader.nextInt();
        reader.nextLine();

        if (n < 0) {
            System.out.println("\n    La cantidad de elementos no puede ser negativa.");
            return;
        }

        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite el elemento [" + i + "] (>= 0): ");
            arreglo[i] = reader.nextInt();
            reader.nextLine();
        }

        heap.heapify(arreglo);
        System.out.println("\n    Operación heapify aplicada.");
        heap.imprimirMonticulo();
    }

    private void bMostrarMonticulo() {
        System.out.println("\n    --- Estado actual del Mini-Heap ---");
        heap.imprimirMonticulo();
    }

    public void menu() {
        int opcion = -1;
        while (opcion != 0) {
            limpiaConsola();
            System.out.println("\n****** OPERACIONES DEL MINI-HEAP ******\n");
            System.out.println("    1. Insertar");
            System.out.println("    2. Extraer mínimo (pop)");
            System.out.println("    3. Consultar cima (peek)");
            System.out.println("    4. Construir montículo desde arreglo (heapify)");
            System.out.println("    5. Mostrar montículo");
            System.out.println("    0. Salir del programa\n");
            System.out.print("    Digite la opción: ");
            opcion = reader.nextInt();
            reader.nextLine();

            switch (opcion) {
                case 1:
                    limpiaConsola();
                    bInsertar();
                    pausa();
                    break;
                case 2:
                    limpiaConsola();
                    bPop();
                    pausa();
                    break;
                case 3:
                    limpiaConsola();
                    bPeek();
                    pausa();
                    break;
                case 4:
                    limpiaConsola();
                    bHeapify();
                    pausa();
                    break;
                case 5:
                    limpiaConsola();
                    bMostrarMonticulo();
                    pausa();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("\n *** Opción Inválida. ***");
                    pausa();
                    break;
            }
        }
    }

    public static void main(String[] args) {
        main app = new main();
        app.heap = new MiniHeap();
        app.menu();
    }
}