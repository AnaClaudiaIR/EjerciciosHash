import java.util.HashSet;
import java.util.Scanner;

public class SetEmails {
    public static void main(String[] args) {
        HashSet<String> emails = new HashSet<String>(); //Creación del HashSet
        Scanner sc=new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n--MENÚ EMAILS--");
            System.out.println("1. Registrar email.");
            System.out.println("2. Listar emails.");
            System.out.println("3. Comprobar si un email está registrado.");
            System.out.println("0. Salir.");
            System.out.println("Escoge una opción del menú: ");
            menu=sc.nextInt();
            sc.nextLine();

            switch (menu) {
                //1. Agregar un email
                case 1:
                    System.out.println("Inserta el Email: ");
                    String email=sc.nextLine();

                    if (!emails.contains(email)) { //Si el email NO está registrado --> Se agrega al set.
                        emails.add(email);
                    } else {
                        System.out.println("El email está registrado.");
                    }
                    break;
                //2. Mostrar emails
                case 2:
                    System.out.println("Lista de Emails: "); // Mostrar todos los emails
                    for (String e:emails){
                        System.out.println(e);
                    }
                    break;
                //3. Buscar un email
                case 3:
                    System.out.println("Ingresa el email que buscas: ");
                    String emBusca=sc.nextLine();

                    if (emails.contains(emBusca)) {
                        System.out.println("El email "+ emBusca + " está registrado.");
                    } else {
                        System.out.println("El email "+ emBusca + " no está registrado.");
                    }
                    break;
                //4. Salir
                case 0:
                    System.out.println("Has salido.");
                    break;
                default:
                    System.out.println("Opción no permitida");
                    break;
            }
        } while(menu!=0);
        sc.close();
    }
}
