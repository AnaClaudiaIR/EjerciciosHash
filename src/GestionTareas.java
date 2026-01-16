import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public  class GestionTareas {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int menu;
        List<String> tareas = new ArrayList<>(); //Creación de la lista de tareas

        do {
            //Creación del menú
            System.out.println("\n--MENÚ TAREAS--");
            System.out.println("1. Añadir una tarea.");
            System.out.println("2. Insertar una tarea en una posición concreta.");
            System.out.println("3. Eliminar una tarea por posición.");
            System.out.println("4. Mostrar las tareas numeradas.");
            System.out.println("0. Salir.");
            System.out.println("Escoja una opción: ");
            menu=sc.nextInt();
            sc.nextLine();
                switch (menu) {
                    //1. Añadir una tarea
                    case 1:
                        System.out.println("Ingresa la tarea: ");
                        String tarea=sc.nextLine();

                        tareas.add(tarea); //Añadir la tarea a la lista
                        break;
                    //2. Agregar una tarea en una posición determinada
                    case 2:
                        try{ //Lanzará un error si la posición está fuera de rango
                            System.out.println("Ingresa la posición donde deseas guardar la tarea: ");
                            int pos=sc.nextInt();
                            sc.nextLine();

                            System.out.println("Ingresa la tarea que deseas guardar: ");
                            String tarea2=sc.nextLine();

                            tareas.add(pos-1,tarea2); //Restar a la posición para que coincida con el índice
                        } catch (IndexOutOfBoundsException e){
                            System.out.println("ERROR: La posición está fuera de rango.");
                        }
                        break;
                    //3. Eliminar una tarea
                    case 3:
                       try{
                           System.out.println("Inserta la posición de la tarea que deseas eliminar: ");
                           int tareaElim=sc.nextInt();

                           tareas.remove(tareaElim-1);
                       } catch (IndexOutOfBoundsException e){
                           System.out.println("ERROR: La posición está fuera de rango.");
                       }
                        break;
                    //4. Mostrar las tareas
                    case 4:
                        System.out.println("Tareas pendientes: ");
                        for (int i = 0; i < tareas.size(); i++) {
                            System.out.println((i+1) + ". " + tareas.get(i)); //Imprimir la tarea y la posición
                        }
                        break;
                    //5. Salir
                    case 0:
                        System.out.println("Has salido.");
                        break;
                    default:
                        System.out.println("Has escogido una opción incorrecta.");
                        break;
                }
        } while (menu != 0);
        sc.close();
    }
}