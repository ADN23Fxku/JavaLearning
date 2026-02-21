import java.util.Scanner;
/*El import siempre se deve de abrir al principio del todo para que java
  utilice la libreria Scanner
 */
public class BOP_IntroduccionDeDatosCon_Scanner {
    public static void main (String [] args){
        /* Para hacer el Scanner se sigue el mismo metodo que declarar una variable;
            Primero el tipo de objeto en este caso Scanner
                * Scanner
            Posteriormente el nombre del objeto, le llamaremos "in" que es entrada
                * Scanner in
            Ahora hay que inicianizarlo indicado que es un tipo scanner añadiendo = new Scanner
                * Scanner in = new Scanner 
            Falta indicar cual sera la funcionalidad del objeto, como queremos introducir datos
            escribiremos "(System.in)" que seria indicar que entraremos al sistema unos datos.
            Siempre sera ".in" independientemente de como se llame nuestro objeto
                * Scanner in = new Scanner(System.in) 
*/
        Scanner in = new Scanner(System.in);

/* Declaramos las variables 

*/
        String nombre = "";
        int num1 = 0, num2 = 0, resultado =0;

        System.out.println("Cual es tu nombre? ");
        nombre = in.nextLine(); //"Line" debido a que es un dato tipo texto, si fuera numerico seria nextInt 
        
        System.out.println("Dame el primer valor para la suma: ");
        num1 = in.nextInt();

        System.out.println("Dame el segundo valor para la suma: ");
        num2 = in.nextInt();

        resultado = num1 + num2;
        System.out.println("Hola " + nombre + ", el resultado de la suma es: " + resultado);
    }
}
