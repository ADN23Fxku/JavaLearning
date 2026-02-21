import java.util.Scanner;
public class Ejercicio1{ 

      /* EJERCICIO INVERTIR FRASE
       Crea un programa que invierta la cadena de texto que le pongamos y que lo imprima en pantalla
*/
      public static void main (String [] args){
            String palabra ="Hola Kevin";
            String palabraInvertida="";

            for(int i=palabra.length(); i > 0; i--){
                  int hasta = i;
                  int desde = i -1;
                  palabraInvertida = palabra.substring(desde, hasta);
                  System.err.print(palabraInvertida);

            }
      }  


      public static void OtraFormaConWhile(String[] args) {
          
            String palabra="",palabraInvertida="";
            Scanner Frase = new Scanner(System.in);

            System.out.println("Escribe la frase o palabra para invertirla: ");
            palabra=Frase.nextLine();

            int longitudpalabra = palabra.length(); //aqui le asignamos el numero de caracteres del scanner a la variable "longitudpalabra"

            while(palabra.length() != 0){
                  palabraInvertida += palabra.substring(longitudpalabra-1, longitudpalabra);//usaras la variable palabra y con el metodo substring indicaremos
                  //cuales son los caracteres que recuperaremos uno por uno. 

                  /*La logica que se aplica es que usamos la variable "palabraInvertida" como variable de acumulacion, que se hace usando el signo +=
                   * Luego le indicamos que de la variable palabra, con el metodo substring, va a coger desde la posicion por ejemeplo "HOLA" son 3 posiciones,
                   * 4 caracteres, pues que de la posicion 3 y 4, coga ese caracter y lo almacene en la variable "PalabraInvertida", acumulandose cada vez que 
                   * se ejecute el while, finalmente, longitudpalabra decrementa -1, ahora longitud de palabra cuenta con 3 caracteres. Se vuelve a aplicar el 
                   * bucle pero esta vez del 2 hasta el 3 y asi sucesivamente.
*/
                  longitudpalabra--;
            }
            
            System.out.println("Palabra Invertida: " + palabraInvertida);

      }
}