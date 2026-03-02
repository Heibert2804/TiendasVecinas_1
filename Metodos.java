import java.util.Scanner;

public class Metodos {

    public ObjTienda[][] LLenarMatriz(ObjTienda[][] m, Scanner sc) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                ObjTienda o = new ObjTienda();
                System.out.println("---------------------------------------------------------- ");
                System.out.println("Nombre: ");
                o.setDescripcion(sc.next());
                System.out.println("Stok: ");
                o.setCantidad(sc.nextInt());
                System.out.println("Precio: ");
                o.setPrecio(sc.nextDouble());
                System.out.println("'----------------------------------------- '\n");
                m[i][j] = o;
            }
        }
        return m;
    }

    public void MostrarMatriz(ObjTienda[][] m) {

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {

                if (m[i][j] != null) {

                    System.out.println("----------------------------------------- ");
                    System.out.println("Nombre: " + m[i][j].getDescripcion());
                    System.out.println("Stok: " + m[i][j].getCantidad());
                    System.out.println("Precio: " + m[i][j].getPrecio());
                    System.out.println("'----------------------------------------- '\n");
                }
            }
        }
    }

    public ObjTienda[][] FusionarMatrices(ObjTienda[][] m1, ObjTienda[][] m2) {

        int n = m1.length;
        ObjTienda[][] mr = new ObjTienda[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                ObjTienda p1 = m1[i][j];
                boolean encontrado = false;

                for (int x = 0; x < n; x++) {
                    for (int y = 0; y < n; y++) {

                        ObjTienda p2 = m2[x][y];

                        if (p1.getDescripcion()
                            .equalsIgnoreCase(p2.getDescripcion())) {

                            ObjTienda nuevo = new ObjTienda();
                            nuevo.setDescripcion(p1.getDescripcion());
                            nuevo.setCantidad(
                                    p1.getCantidad() + p2.getCantidad());
                            nuevo.setPrecio(p1.getPrecio());

                            mr[i][j] = nuevo;
                            encontrado = true;
                            break;
                        }
                    }
                    if (encontrado) break;
                }

                //SI NO SE ENCUENTRA, COPIAMOS EL ORIGINAL
                if (!encontrado) {

                    ObjTienda copia = new ObjTienda();
                    copia.setDescripcion(p1.getDescripcion());
                    copia.setCantidad(p1.getCantidad());
                    copia.setPrecio(p1.getPrecio());

                    mr[i][j] = copia;
                }
            }
        }

        return mr;
    }

    public void ProductosDiferentes(ObjTienda[][] m1, ObjTienda[][] m2) {

        int n = m1.length;

        System.out.println("----- DIFERENTES DE TIENDA 1 -----");

        //Buscar los que están en m1 pero NO en m2
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                ObjTienda p1 = m1[i][j];
                boolean encontrado = false;

                for (int x = 0; x < n; x++) {
                    for (int y = 0; y < n; y++) {

                        if (p1.getDescripcion()
                            .equalsIgnoreCase(
                                m2[x][y].getDescripcion())) {
                            encontrado = true;
                            break;
                        }
                    }
                    if (encontrado) break;
                }

                if (!encontrado) {
                    System.out.println("Nombre: " + p1.getDescripcion());
                    System.out.println("Stock: " + p1.getCantidad());
                    System.out.println("Precio: " + p1.getPrecio());
                    System.out.println("-----------------------------");
                }
            }
        }

        System.out.println("----- DIFERENTES DE TIENDA 2 -----");

        //Buscar los que están en m2 pero NO en m1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                ObjTienda p2 = m2[i][j];
                boolean encontrado = false;

                for (int x = 0; x < n; x++) {
                    for (int y = 0; y < n; y++) {

                        if (p2.getDescripcion()
                            .equalsIgnoreCase(
                                m1[x][y].getDescripcion())) {
                            encontrado = true;
                            break;
                        }
                    }
                    if (encontrado) break;
                }

                if (!encontrado) {
                    System.out.println("Nombre: " + p2.getDescripcion());
                    System.out.println("Stock: " + p2.getCantidad());
                    System.out.println("Precio: " + p2.getPrecio());
                    System.out.println("-----------------------------");
                }
            }
        }
    }
}

