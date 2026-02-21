import java.util.Scanner;
public class D_MetodoLength_substring {
    /*CADENA DE CARACTERES
    METODO length() & METODO substring

    Metodo length/(Longitud)-> Indica cuantos caracteres posee una cadena de caracteres (frase o palabras con numeros)
    EJ: Carlos --> Posee 6 caracteres

    Metodo substring -> permite obtener una parte en especifico de la cadena de caracteres. substring (desde, hasta);
    EJ: Carlos --> 6 caracteres
    Obtener 
    desde: 0 
    hasta: 4
    RESULTADO --> Carl

*/
    public static void main(String[] args) {
        /*EJERCICIO
         Realiza un programa que solicite desde teclado una cadena de caracteres, posteriormente el programa debe 
         indicar a través de un mensaje en pantalla, la cantidad de caracteres que pose dicha cadena. Finalmente el 
         programa debe de preguntar al usuario, ¿que parte de la cadena desea obtener? tal y como se vio en el ejemplo 
         pasado
         */

        int num_carac=0, desde=0, hasta=0; //En esta variable se almacenara el numero de caracteres
        Scanner carac = new Scanner (System.in);

        System.out.println("Bienvenido, indice la cadena de caracteres que quiera: ");
        String frase = carac.nextLine();


        System.out.println("La cadena de caracteres " + "'" + frase + "'" + " contiene " 
        + frase.length() + " caracteres");//Como puedes observar, ejecutamos el metodo length solo poniendo un punto despues de la variable

        System.out.println("Ahora indique que parte de la cadena de caracteres quiere obtener");

        System.out.print("Desde: ");
            desde=carac.nextInt();
        System.out.print("Hasta: ");
            hasta=carac.nextInt();

        String outfrase=frase.substring(desde, hasta); 
        /* Dentro de la variable "outfrase", almacenaremos lo que contiene la variable "frase" a la cual
        le aplicamos el metodo ".substring();" en el cual dentro del parentesis pondremos las variables
        "desde" y "hasta" que son donde habremos recibido los datos del usuario para mostrar de que caracter
        hasta cual quiere que se imprima en pantalla.
*/

        System.out.print("La nueva cadena es: " + "'" + outfrase + "'");

    }
}
