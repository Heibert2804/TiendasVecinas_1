import java.util.Random;
import java.util.Scanner;

public class LlenadoMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.println("Ingrese la dimension del Almacen");
        n = sc.nextInt();
        int[][] m = new int[n][n];
        Metodos M = new Metodos();

        System.out.println("Llene la informacion de la Tienda 1 \n Ingrese los valores de descripcion, Stok y precio");
        ObjTienda[][] Tienda1 = new ObjTienda[n][n];
        ObjTienda[][] Tienda2 = new ObjTienda[n][n];
        Tienda1 = M.LLenarMatriz(Tienda1, sc);
        M.MostrarMatriz(Tienda1);

        System.out.println("Llene la informacion de la Tienda 2\n Ingrese los valores de descripcion, Stok y precio");
        Tienda2 = M.LLenarMatriz(Tienda2, sc);
        M.MostrarMatriz(Tienda2);
        ObjTienda[][] Mr = new ObjTienda[n * n][n];
        Mr = M.FucionarMatrices(Tienda1, Tienda2, Mr);
        M.MostrarMatriz(Mr);

        ObjTienda[][] Mp = new ObjTienda[n][n];
        Mp = M.MostrarProductos(Mp);

    }

}
