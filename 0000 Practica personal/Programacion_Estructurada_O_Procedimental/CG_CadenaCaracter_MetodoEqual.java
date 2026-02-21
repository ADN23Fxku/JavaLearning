import java.util.Scanner;

public class CG_CadenaCaracter_MetodoEqual {
/* CADENAS DE CARACTERES 
String --> Permite declarar variables para alojar cadenas de caracteres (Texto)

Para declarar la variables seria;

    Tipo nombrevariable = "contenido";
    
    String nombre ="";

Para comprobar valores podemos hacer;
    nombre=="Juan"; --> Esto es valido, mas sin embargo 
    
    METODO EQUALS
    
      nombre.equals("Juan"); 
       
      aqui usamos el metodo "equals", lo que hace es indicar al programa que 
      quieres comparar una cadena de caracteres especificos, en este caso compara la cadena "Juan" de si
      esta dentro de la variable "nombre".
 */
    public static void main (String [] args){
        /*EJERCICIO 1
         Realiza un programa que compare dos nombres para verificar que son iguales, mostrando un mnensaje
         en pantalla final que diga: los nombres son iguales / los nombres son diferentes.
         Los nombres debe introducirlos el usuario desde teclado.
         */

        Scanner newName = new Scanner(System.in);

        System.out.println("Bienvenido, inserte el primer nombre para realizar la comparacion");
        String name = newName.nextLine();
        
        System.out.println("Inserte el segundo nombre para realizar la comparacion");
        String name2 = newName.nextLine();

        System.out.println("Nombres insertados: " + name + " || " + name2);

        if (name.equalsIgnoreCase(name2)) {
            System.out.print("Los nombres son iguales");
        } else {
            System.out.println("Los nombres son diferentes");
        }

        /*NOTA
         Si pusieramos por ejemplo: "Kevin" y "kevin", nos saltaria como que son iguales ambos a pesar
         de que uno tiene una mayuscula y el otro no, debido a que el metodo "IgnoreCase" del "equals"
         indicamos que no se fije si hay mayus o no, solo en que se fije si el texto es exactamente igual
         en caracteres, si quisieramos ser mas estrictos, descartariamos usar el metodo "IgnoreCase"
        */

        /*EJERCICIO 2
         Realiza un programa que simnule un inicio de sesión solicitando el nombre de usuario y la contraseña,
         para posteriormente compararlos y mostrar un mensaje en pantalla que diga: inicio de sesión correcto / 
         nombre de usuario o contraseña incorrectos. 
         */

        System.out.println("");

        Scanner account = new Scanner(System.in);

        String user="User1", password="000";

        System.out.println("Bienvenido al panel de inicio de sesion.");

            System.out.print("Usuario/Nickname: ");
            String user1 = account.nextLine();

            System.out.print("Contraseña: ");
            String password1 = account.nextLine();
            
            if (!user.equals(user1) && !password.equals(password1)) {
                while (!user.equals(user1) && !password.equals(password1)) { 
                    System.out.println("Nombre de usuario o contraseña incorrecto");
    
                    System.out.print("Usuario/Nickname: ");
                    user1 = account.nextLine();
    
                    System.out.print("Contraseña: ");
                    password1 = account.nextLine();
                }
            } else { 
            }

            System.out.println("Inicio de sesión correcto");

            /*OTRO METODO CORRECTO
            Otra forma de hacer el ejercicio seria en vez de crear dos variables para cada dato,
            insertar dentro del parentesis el caracter exacto, ejemplo:
            
             if (!user.equals("KEVIN") && !password.equals("23354")) {
                while (!user.equals(user1) && !password.equals(password1)) { 
                    System.out.println("Nombre de usuario o contraseña incorrecto");
    
                    System.out.print("Usuario/Nickname: ");
                    user1 = account.nextLine();
    
                    System.out.print("Contraseña: ");
                    password1 = account.nextLine();
                }
            } else { 
            }
             */
    }
}