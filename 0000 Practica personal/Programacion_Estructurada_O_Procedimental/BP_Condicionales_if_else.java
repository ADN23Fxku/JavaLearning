import java.util.Scanner;
public class BP_Condicionales_if_else {
    /* ESTRUCTURAS CONDICIONALES;
 Una estructura condicional es una instruccion a saber que proceso debe seguir 
 un programa, ependiendo de la situacion que se encuentre.

 Para esto usaremos el "if-else"
 La condicion es la que rige el comportamiento de una estructura condicional.

 TIPOS DE ESTRUCTURA;
 · Estructura condicional simples --> Uno de los dos caminos van a tener instrucciones
 
 · Estructura condicional compuestas --> Ambos van a recibir instrucciones sean false o true
 
*/
    public static void main(String[] args){
        /*EJERCICIO
        Realiza un programa que calcule el promedio final de tres materias y que el programa
        nos indique si el alumno aprobó o reprobó

        Las calificaciones son;
        Mates: 5
        Biologia: 8
        Química: 7
*/
        int promedio=0;

            Scanner matematicas = new Scanner(System.in);
        System.out.println("INDICAR NOTA Matemáticas: ");
            int mates = matematicas.nextInt();

            Scanner biologia = new Scanner(System.in);
        System.out.println("INDICAR NOTA Biologia: ");
            int biolo = biologia.nextInt();

            Scanner quimica = new Scanner(System.in);
        System.out.println("INDICAR NOTA Química: ");
            int quimic = quimica.nextInt();

        promedio = (mates + biolo + quimic)/3;

        if (promedio >=6) {

            System.out.println("El alumno ha aprobado " );
            
        } else {

            System.out.println("El alumno no ha aprobado: " );

        }
        System.out.println("Tu promedio es: " + promedio);

    }

    /* ESTRUCTURAS CONDICIONALES ANIDADAS;
     Son estructurasa condicionales con condiciones dentro de condiciones.

     ·Realiza un programa que pueda realizar una suma, resta, 
     multiplicacion y division de dos numeros enteros, dependiendo de la decision del usuario.
     1 = SUMA
     2 = RESTA
     3 = MULTIPLICACION
     4 = DIVISION 
*/
    public static void main2(String[] args) {
        Scanner numero1 = new Scanner(System.in);
        Scanner mode = new Scanner(System.in);

        int num1 = 0, num2 = 0, resultado = 0; 

        System.out.println("Bienvenido, indique el primer numero;");
        num1 = numero1.nextInt();
        
        System.out.println("Ahora indique el segundo numero;");
        num2 = numero1.nextInt();

        System.out.println("Indique el modelo de la operacion;");
        int operac = mode.nextInt();

        if (operac == 1) {
            resultado = num1 +num2;
            System.out.println("El resulado de la suma es: " + resultado);
        } else if (operac == 2) {
            resultado = num1 - num2;
            System.out.println("El resulado de la resta es: " + resultado);
        } else if(operac == 3){
            resultado = num1 * num2;
            System.out.println("El resulado de la multiplicación es: " + resultado);
        } else if(operac == 4){
            resultado = num1 / num2;
            System.out.println("El resulado de la división es: " + resultado);
        } else {
            System.out.println("El modelo indicado no existe.");
        }

    }
}