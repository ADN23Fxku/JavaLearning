
import javax.swing.text.StyledEditorKit;

public class CF_Ciclos_Bucles_EstructuraRepetitiva_for_while {
    /*Un Ciclo o un Bucle es una ESTRUCTURA REPETITIVA que se repite una y otra vez
    hasta que la propuesta se cumpla.

    ESTRUCTURA REPETITIVA FOR;

    for(inicio; condicion; incremento/decremento;){
        Instruccion...
    }

        ·El inicio solo se ejecuta una vez se inicia el for, consiste en una variable
        y que tu le indiques a esa variable con que valor va a iniciar.

        ·La condicion es quien rige el comportamiento del for, la que dice en que momento
        se debe de detener.

        ·El incremento es como un contador para llegar a la condicion.

    Se abre la llave ya que el for es un metodo/instruccion para crear ciclos.
    Dentro de la llave ponemos una instruccion que queremos que se ejecute caada vez que 
    el for de una vuelta.
    
    El bucle for es ideal cuando sabes exactamente cuántas veces quieres que se repita un 
    bloque de código. Agrupa la inicialización, la condición de parada y el incremento/decremento 
    en una sola línea, haciéndolo muy legible para tareas contables. 
    
    Es más útil para:
      Iterar un número fijo de veces: Como en tus ejemplos de Fibonacci, donde sabes que quieres exactamente 10 números.
      Recorrer Arrays o Listas: Es la forma estándar de visitar cada elemento de una estructura de datos indexada.
    ------------------

    EJEMPLO: realiza un programa que imprima la siguiente serie numerica: 1, 2, 3, 4, 5
    
    Se nombra la variable como "i" debido a que hace referencia a indice, es un estandar de 
    programacion. El "for" permite crear variables dentro de el pero no es obligatorio más no 
    es recomendado a no ser que tengas que usar esa variable fuera del for.

    Si queremos que incremente de dos o tres seria "i+=2", asi la incrementaria de dos en dos,
    y asi vicebersa.

    El valor de "i" iria incrementando hasta que se llegue hasta la condicion que es que 
    i es mas pequeño o igual a 5, si llega a 6 se dentendra el bucle.
    
    for(int i=1; i<=5; i++){
        System.out.println(i + ", ");
    }
*/
    public static void main1(String[] args) {
        for(int i=1; i<=5; i++){
            System.out.println(i + ", ");
        }
    }
    
    /* ESTRUCTURA REPETITIVA for each
    
    for(<dato> nombre_variable : <array/vector>){
      INSTRUCCION....
    }
    
    for each significa "para cada", esta pensado para aplicar unas instrucciones para cada
    elemento de una lista o coleccion, por tanto, solo lo usaremos cuando necesitemos hacer
    algo a todos los elementos. 
    
    Aunque lo llamemos "for each", solo se usa la palabra for en el codigo, a diferencia del
    for normal, dentro de los parentesis del "for each" tendremos los dos puntitos que no estan
    en el for clasico.
    
    El bucle for-each en Java es una forma simplificada de iterar sobre colecciones o arrays. 
    Es ideal para recorrer elementos sin necesidad de manejar índices o iteradores manualmente.
    
    EJEMPLO* 
    String[] array = {"Madrid", "Barcelona", "Valencia"};

      for (String ciudad : array) {
      System.out.println(ciudad);
      }
      // Salida:
      // Madrid
      // Barcelona
      // Valencia
      
    No se puede usar para modificar elementos directamente: Si necesitas cambiar valores, utiliza un bucle for tradicional.

------------------------------------------------------------------*/

    /* ESTRUCTURA REPETITIVA while
    

    while (condicion){ 
            INSTRUCCION...
        }

    El bucle "while" es ideal cuando la cantidad de iteraciones es indefinida, pero la repetición 
    depende de que una condición se mantenga verdadera. La condición se comprueba antes de cada iteración. 
    
    Es más útil para:
      Esperar a que algo cambie: Leer datos de un archivo hasta llegar al final, o procesar elementos de una cola mientras no esté vacía.
      Validación de entrada de usuario (básico): Seguir pidiendo al usuario que ingrese un número hasta que ingrese uno válido.
      Bucles controlados por centinela: Continuar un proceso hasta que se introduzca un valor "centinela" específico (como ingresar -1 para terminar).
   

---------------------------

    EJEMPLO: realiza un programa que imprima la siguiente serie numerica: 1, 3, 5, 7, 9

    int i = 1;
        while (i<10){ //mientras i<10 (i menor a 10) se cumplira la instruccion
        System.out.print(i + ",")
        i+=2;
        }

     */
    public static void main2(String[] args) {
        int i = 1;
        while (i<10){ 
        System.out.print(i + ", "); //el ln de print significa que deja linea separadora
        i+=2;
        }

    }

    /*ESTRUCTURA REPETITIVA do-while

    Primero se escribe el "do" abrimos y cerramos corches y entre ellos colocamos las instrucciones 
    que queremos que se ejecuten, depspues escribimos "while" y entre llaves la condicion que se
    deba de cumplir para que el ciclo siga ejecutandose.
    "while" en este caso ya no actua como ciclo si no que realiza la funcion de una instruccion.
     
    do{
        instrucciones...
    } while (condicion);

   El bucle "do-while" es muy similar al while, pero con una diferencia crucial: garantiza que el 
   bloque de código se ejecute al menos una vez. La condición se comprueba después de la primera 
   ejecución.
   
   Es más útil para:
      Menús de usuario interactivos: Siempre quieres mostrar el menú al menos una vez antes de preguntar al usuario qué opción elige y luego decidir si continuar.
      Validación donde necesitas obtener datos primero: Obtener una entrada del usuario antes de poder validar si es correcta.
   
   
    ---------------------------------
    EJEMPLO: realiza un programa que imprima la siguiente serie numerica: 1000, 800, 600, 400, 200, 0

    int i = 1000;

    do{
        System.out.print(i + ", ");
        i-=200; 
    } while (i>=0);
*/

    public static void main3(String[] args) {
        int i = 1000;

        do{
            System.out.print(i + ", ");
            i-=200; 
        } while (i>=0);
    }

    // EJERCICIOS PRACTICA
    /*1. Realiza las siguientes series numericas utilizando las estructuras repetitivas:
    for, while y do-while 
    A) 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
    B) 1, 99, 2, 98, 3, 97, 4, 96, 5, 95
    C) 0, 1, 1, 2, 3, 5, 8, 13, 21, 34
 */
 
    public static void main(String[] args) {
//EJERCICIO A
        int i=0, x=99;

        System.out.println("Serie A con for: ");

        for(i=1; i<=10; i++){
            if(i<10){
                System.out.print(i +",");
            } else{
                System.out.print(i);
            }
        }
        i=1;

        System.out.println("");

        System.out.println("Serie A con while: ");
        while(i<=10){
            if(i<10){
                System.out.print(i +",");
            } else{
                System.out.print(i);
            } 
        i++;
        }

        i=1;
        System.out.println("");

        System.out.println("Serie A con do-while: ");
        do{
            if(i<10){
                System.out.print(i +",");
            } else{
                System.out.print(i);
            } 
        i++;
        }while(i<=10);
    

//EJERCICIO B
    i=1;
    x=99;

    System.out.println("");

    System.out.println("Serie B con for");

    for(i=1; i<=5; i++, x--){
                if(i<5){
                    System.out.print(i +", " + x + ", ");
                } else{
                    System.out.print(i + ", " + x );
                }
            }

    i=1;
    x=99;

    System.out.println("");

    System.out.println("Serie B con while");

    while (i<=5) { 
        if(i<5){
            System.out.print(i +", " + x + ", ");

        } else{
            System.out.print(i + ", " + x );
        } 
        i++;
        x--;
    }

    i=1;
    x=99;

    System.out.println("");

    System.out.println("Serie B con do-while");
        do{
            if(i<5){
                System.out.print(i +", " + x + ", ");
                
            } else{
                System.out.print(i + ", " + x );
            } 
            i++;
            x--;
        }while(i<=5);


//EJERCICIO C (sucesion Fibonacci)

   /* ASI LO HICE YO AL PRINCIPIO, MUESTRA EL VALOR CORRECTO MAS NO APLICA EL PATRON DE FIBONACCI
    i=1;
    x=1;

    System.out.println("");

    int result=0;
    System.out.println("Serie C con for");

    for(i=0; i<5; i++){
         if (i<4){
            System.out.print(result + ", " + x + ", ");
            result=x+result;
            x=result+x;
        } else {
            System.out.print(result + ", " + x);
            result=x+result;
            x=result+x;
        }
    }
    
    i=1;
    x=1;
    result=0;

    System.out.println("");

    System.out.println("Serie C con while");

    while(i<6){
         if (i<5){
            System.out.print(result + ", " + x + ", ");
            result=x+result;
            x=result+x;
        } else {
            System.out.print(result + ", " + x);
            result=x+result;
            x=result+x;
        } 
        i++;
    }

    i=1;
    x=1;
    result=0;

    System.out.println("");

    System.out.println("Serie C con do-while");

    do{
        if (i<5){
            System.out.print(result + ", " + x + ", ");
            result=x+result;
            x=result+x;
        } else {
            System.out.print(result + ", " + x);
            result=x+result;
            x=result+x;
        } 
        i++;
    }while(i<6);
    
*/
        
        
        int a=0, b=1, c=0;
        /*
        int a = 0: Almacena el primer número de la secuencia (el número actual a imprimir).
        int b = 1: Almacena el segundo número (el siguiente en la secuencia).
        int c = 0: Una variable temporal para guardar el valor del siguiente número calculado.
*/
        
        System.out.println("");

        System.out.println("Serie C con for");
        
        //Se ejecuta 10 veces (i de 0 a 9) para imprimir 10 números.
        for(i=0; i<10; i++){
         if(i<9){
            System.out.print(a + ","); //Imprime el valor actual de a (el término de la serie) seguido de una coma.
            c=a+b; //Calcula el siguiente término de la serie sumando los dos anteriores (a y b) y lo guarda temporalmente en c
            a=b; //Actualiza a al valor que tenía b, moviéndose un paso adelante en la secuencia.
            b=c; //Actualiza b al valor que se acaba de calcular en c, preparándose para la próxima iteración.
         }else {
            System.out.print(a);
         }
       }
        
        a=0; b=1; c=0; i=0;
        
        System.out.println("");

        System.out.println("Serie C con while");
        
        while(i<10){
        if(i<9){
         System.out.print(a + ",");
         c=a+b;
         a=b;
         b=c;
        }else{
          System.out.print(a);
        }
        i++;
      }

         a=0; b=1; c=0; i=0;
        
        System.out.println("");

        System.out.println("Serie C con do-while");
        
        do{
        if(i<9){
         System.out.print(a + ",");
         c=a+b;
         a=b;
         b=c;
        }else{
          System.out.print(a);
        }
        i++;
      }while(i<10);
      
    }
}