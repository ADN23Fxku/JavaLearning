public class AA_kevin {
    public static void main (String args [])/*Esto es el metodo main, esto permite arrancar nuestro programa
    ·El tipo de retorno es "void", es decir, no retorna ningún valor.
    ·Su único parámetro es un 'Array de Strings'. Esta lista se recibe al ejecutar la aplicación con el comando 
    java por consola.
    ·Da igual si colocamos los corchetes despues del "String" o "args", ambas son completamente validas, esto lo
      que hace es crear una array de String que se llama args.  
*/
    {

      /*EJEMPLO ARRAY METODO MAIN
        Para utilizarlo iniciamos un bucle for que dara tantas vueltas como "args.length" que es el tamaño de la array
        de String que estamos recibiendo como parametro. Dependiendo de la cantidad de parametros que reciba, el args.length 
        devolvera un valor u otro.
        Si convertimos el .java en un .class, le podremos pasar los parametros que se guardaran en el array de String
        Pata conveertirlo en .class, escribimos en la terminal "javac nombre_de_class.java" y luego ejecutamos con
        "java nombre_de_class" 
        Debemos acceder al dir para ver los ficheros en los que nos encontramos, escribimos "dir" y luego "cd" + espacio +
        tabulador (para que seleccione las carpetas dentro de la ubicacion actual)
        Una vez compilado a .class , si se realiza alguna modificacion debemos de compilar el .java nuevamente para aplicar los
        cambios, si no estara ejecutando el codigo anterior a la modificacion. 
        
*/
        System.out.print("Hola");
        for (int i=0; i<args.length; i++) System.out.print(" " + args[i]); 
        System.out.println(", que tal estas? ");

        /*SIMBOLOS GENERALES
      \n --> SALTO DE LINEA, se puede aplicar dentro de un println, Cuando lo usas en un System.out.println o System.out.printf, el texto que venga después se imprime en la siguiente línea.
      %2d --> Se usa dentro de "System.out.printf" (que permite formatear cadenas)
         %d -> Significa que se va a imprimir un número entero (d de decimal).
          2 -> Indica el ancho mínimo del campo: reserva al menos 2 espacios para mostrar el número.
      %4d -->Igual que %2d, pero reserva 4 espacios.Útil para alinear columnas en tablas.
      %s --> Igual que el "%d" pero para datos tipo String. EJEMPLO = %2s
*/

// Ejemplo de salto de línea con \n
        System.out.println("Hola\nMundo");

// Ejemplo de %2d (mínimo 2 espacios)
        System.out.printf("Con %%2d:\n");
        System.out.printf("|%2d|\n", 5);
        System.out.printf("|%2d|\n", 15);
        System.out.printf("|%2d|\n", 123);

  // Ejemplo de %4d (mínimo 4 espacios)
        System.out.printf("\nCon %%4d:\n");
        System.out.printf("|%4d|\n", 7);
        System.out.printf("|%4d|\n", 45);
        System.out.printf("|%4d|\n", 678);
      }  
}
