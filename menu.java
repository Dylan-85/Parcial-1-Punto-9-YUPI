    import java.util.*;
public class menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vendedor[][] vendedores = new Vendedor[5][12];
        int contador = 0;
        int opcion;

        do{
            System.out.println("____MENU____");
            System.out.println("1. Registrar vendedor");
            System.out.println("2.");
            System.out.println("3.");
            System.out.println("4.");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    if (contador < vendedores.length) {
                        
                        vendedores = metodos.registrarVendedor(sc, vendedores, contador);
                    }else{
                        System.out.print("Matriz llena");
                    }
                    break;
            
                default:
                    break;
            }            
            
        }while (opcion != 5);


        

    }
}
