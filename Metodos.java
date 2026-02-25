import java.util.Scanner;

public class Metodos {

    public ObjTienda[][] LLenarMatriz(ObjTienda[][] m, Scanner sc) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                ObjTienda o = new ObjTienda();
                System.out.println("'---------------------------------------------------------- '\n");
                System.out.println("Nombre: ");
                o.setDescripcion(sc.next());
                System.out.println("Stok: ");
                o.setCantidad(sc.nextInt());
                System.out.println("Precio: ");
                o.setPrecio(sc.nextDouble());
                m[i][j] = o;
            }
        }
        return m;
    }

    public void MostrarMatriz(ObjTienda[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("'----------------------------------------- '\n");
                System.out.println("Nombre: " + m[i][j].getDescripcion());
                System.out.println("Stok: " + m[i][j].getCantidad());
                System.out.println("Precio: " + m[i][j].getPrecio());
            }

        }
    }

    public ObjTienda[][] FucionarMatrices(ObjTienda[][] m, ObjTienda[][] m2, ObjTienda[][] mr) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                for (int i1 = 0; i1 < m.length; i1++) {
                    for (int j1 = 0; j1 < m.length; j1++) {
                        if (m[i][j].getDescripcion().equalsIgnoreCase(m2[i1][j1].getDescripcion())) {
                            m[i][j].setCantidad(m[i][j].getCantidad() + m2[i1][j1].getCantidad());
                        }
                    }
                }
            }
        }
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                m[i][j].setCantidad(m[i][j].getCantidad());
                m[i][j].setDescripcion(m[i][j].getDescripcion());
                m[i][j].setPrecio(m[i][j].getPrecio());
            }
        }
        return m;
    }

    public ObjTienda[][] MostrarProductos(ObjTienda[][] Mp){
        for (int i = 0; i < Mp.length; i++) {
            boolean encontrado = false;
            for (int j = 0; j < Mp.length; j++) {
                if()
            }
        }
        return Mp;
    }
}

