import java.util.HashMap;
import java.util.Scanner;

public class VistasWeb {
    public static void main(String[] args) {
        HashMap<String,Integer> paginas=new HashMap<>();
        Scanner sc=new Scanner(System.in);
        String pagina = "";
        int visitar = 0;

        do {
            //Ingresar la página que se desea visitar
            System.out.println("Ingresa la página que deseas visitar: ");
            pagina=sc.nextLine().toLowerCase();

            if(paginas.containsKey(pagina)){ //verifica si exite la página en el mapa --> Si está se añade 1 al número de visitas
                paginas.put(pagina,paginas.get(pagina)+1);
            } else{
                paginas.put(pagina,1); //Si no está --> Se registra la página con una visita
            }

        } while (!pagina.equalsIgnoreCase("fin")); //Mientras no se escriba la palabra clave "fin"

        paginas.remove("fin"); //Quitar la palabra clave fin --> Que no lo cuente como página

        System.out.println("Nombre de las páginas y número de visitas: ");
        System.out.println(" ");
        for (String key : paginas.keySet()) { //For each --> Para recorrer el mapa
            System.out.println("Página: "+ key); //Imprimir clave (nombre de la página)
            System.out.println("Visitas: "+ paginas.get(key)); //Imprimir valor asociado --> Número de visitas
            System.out.println("------------------");
        }
    }
}
