import java.util.ArrayList;

public class MiniHeap {


    // Atributos
    private ArrayList<Integer> monticulo;

    // Métodos
    // Constructor
    public MiniHeap() {
        monticulo = new ArrayList<>();
    }

    // Operaciones
    private boolean estaVacio() {
        return monticulo.isEmpty();
    }
    private int getPadre(int i) {
        return (i - 1)/2;
    }

    private int getIzq(int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }

    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    public void insertar(int nodo) {
        if (nodo < 0) {
            System.out.println("El monticulo no puede almacenar datos negativos.");
            return;
        }
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    private void upHeapify(int i) {
        if (i <= 0) {
            return;
        }
        int indicePadre = getPadre(i);
        if (monticulo.get(i) < monticulo.get(indicePadre)) {
            intercambiar(i, indicePadre);
            upHeapify(indicePadre);
        }
    }

    public int pop() {
        if (estaVacio()) {
            System.out.println("El monticulo está vacío");
            return -1;
        }

        int minimo = monticulo.get(0);
        int ultimoIndice = monticulo.size() - 1;

        if (ultimoIndice == 0) {
            monticulo.remove(0);
        } else {
            monticulo.set(0, monticulo.remove(ultimoIndice));
            downHeapify(0);
        }

        return minimo;
    }
    
    private void downHeapify(int i) {
        int tamano = monticulo.size();
        int menor = i;
        int izq = getIzq(i);
        int der = getDer(i);

        if (izq < tamano && monticulo.get(izq) < monticulo.get(menor)) {
            menor = izq;
        }

        if (der < tamano && monticulo.get(der) < monticulo.get(menor)) {
            menor = der;
        }

        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    public int peek() {
        if (estaVacio()) {
            System.out.println("El monticulo está vacío");
            return -1;
        }
        return monticulo.getFirst();
    }

    public void heapify(int[] arreglo) {
        if (arreglo == null) {
            System.out.println("El arreglo recibido es nulo.");
            return;
        }

        for (int valor : arreglo) {
            if (valor < 0) {
                System.out.println("El monticulo no puede almacenar datos negativos.");
                return;
            }
        }

        monticulo.clear();
        for (int valor : arreglo) {
            monticulo.add(valor);
        }

        int ultimoNoHoja = (monticulo.size() / 2) - 1;
        for (int i = ultimoNoHoja; i >= 0; i--) {
            downHeapify(i);
        }
    }

    public void imprimirMonticulo() {
        if (estaVacio()) {
            System.out.println("El monticulo está vacío.");
            return;
        }
        System.out.println("Arreglo interno (cima en índice 0): " + monticulo);
    }
}
