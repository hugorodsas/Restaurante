import java.util.Scanner;

public class MainRestaurante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("¿Cuantos platos contendra el pedido?");
            int n = sc.nextInt();
            sc.nextLine();

            Pedido pedido = new Pedido(n);

            boolean continuar = true;
            while(continuar){
                System.out.println("==============OPCIONES DEL MENU=============");
                System.out.println("1. Agregar Entrada");
                System.out.println("2. Agregar Plato Fuerte");
                System.out.println("3. Agregar Postre");
                System.out.println("4. Ver total sin propina");
                System.out.println("5. Ver total con propina");
                System.out.println("6. Salir");
                System.out.println("Elige una opcion");

                int opcion = sc.nextInt();
                sc.nextLine();

                switch(opcion){
                    case 1:
                        System.out.println("Nombre de la entrada:");
                        String nombreEntrada = sc.nextLine();
                        System.out.println("Precio de la entrada:");
                        double precioEntrada = sc.nextDouble();
                        sc.nextLine();
                        Entrada entrada = new Entrada(nombreEntrada, precioEntrada);
                        pedido.agregarPlato(entrada);
                        System.out.println("Entrada agregada correctamente");
                        break;
                    case 2:
                        System.out.println("Nombre del plato Fuerte:");
                        String nombreFuerte = sc.nextLine();
                        System.out.println("Precio del plato Fuerte:");
                        double precioFuerte = sc.nextDouble();
                        System.out.println("");
                        sc.nextLine();
                        PlatoFuerte fuerte = new PlatoFuerte(nombreFuerte,precioFuerte);
                        pedido.agregarPlato(fuerte);
                        System.out.println("Plato agregado correctamente");
                        break;
                    case 3:
                        System.out.println("Nombre del postre:");
                        String nombrePostre = sc.nextLine();
                        System.out.println("Precio del postre:");
                        double precioPostre = sc.nextDouble();
                        sc.nextLine();
                        Postre postre = new Postre(nombrePostre, precioPostre);
                        pedido.agregarPlato(postre);
                        System.out.println("Postre agregado correctamente");
                        break;
                    case 4:
                        System.out.println("Total sin propina: " + pedido.calcularTotal());
                        break;
                    case 5:
                        System.out.println("Ingresa la propina:");
                        double propina = sc.nextDouble();
                        System.out.println("Total con propina: " + pedido.calcularTotalconPropina(propina));
                        break;
                    case 6:
                        continuar = false;
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opcion invalida");
                        break;
                }
            }
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
