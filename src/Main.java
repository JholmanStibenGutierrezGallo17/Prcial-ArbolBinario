public class Main {
    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        int[] valores = {55, 25, 75, 15, 35, 65, 85, 25, 75, 15, 35, 65, 85};


        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("Recorrido In-Order inicial:");
        arbol.inOrden();


        System.out.println("Número de hojas del árbol: " + arbol.contarHojas());


        arbol.insertar(30);
        System.out.println("\nRecorrido In-Order después de insertar 30:");
        arbol.inOrden();


        arbol.eliminar(65);
        System.out.println("\nRecorrido In-Order después de eliminar 65:");
        arbol.inOrden();
    }
}
