import java.util.Scanner;

public class metodos {
    public static Vendedor[][] registrarVendedor(Scanner sc, Vendedor[][] vendedores, int contador)
    {
        Vendedor[][] v = new Vendedor[5][12];
        for (int i = 0; i < v.length; i++) {
            for (int j = 0; j < v.length; j++) {
                Vendedor vO = new Vendedor(null, j, null);
                System.out.println("Ingrese el nombre del vendedor" );
                vO.setNombre(sc.next());
                System.out.println("ingrese el telefono del vendedor");
                vO.setTelefono(sc.next());
                Vendedor[i][j] = vO;
            }
        }
        return contador;

    }
}
