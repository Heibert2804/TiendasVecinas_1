import java.util.Scanner;

public class LlenadoMatriz {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la dimension del Almacen");
        int n = sc.nextInt();

        Metodos M = new Metodos();

        ObjTienda[][] Tienda1 = new ObjTienda[n][n];
        ObjTienda[][] Tienda2 = new ObjTienda[n][n];

        System.out.println("Llene la informacion de la Tienda 1");
        Tienda1 = M.LLenarMatriz(Tienda1, sc);
        M.MostrarMatriz(Tienda1);

        System.out.println("Llene la informacion de la Tienda 2");
        Tienda2 = M.LLenarMatriz(Tienda2, sc);
        M.MostrarMatriz(Tienda2);

        //MATRIZ FUSIONADA
        ObjTienda[][] Mr = M.FusionarMatrices(Tienda1, Tienda2);

        System.out.println("MATRIZ FUSIONADA:");
        M.MostrarMatriz(Mr);

        //PRODUCTOS DIFERENTES
        System.out.println("PRODUCTOS DIFERENTES:");
        M.ProductosDiferentes(Tienda1, Tienda2);
    }
}