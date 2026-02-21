import java.util.Scanner;
public class E_ArreglosUnidimensionales_Vectores {
    /*ARRAY / ARREGLO
    
    Un arreglo es una estructura de datos que almacena bajo el mismo nombre a 
    una coleccion de datos, cuando nosotros declaramos un arreglo estamos abriendo 
    un espacio en memoria como las variables lo que los arreglos estan seccionados 
    o divididos en varias partes.

    *EJEMPLO;
    
    Lista de alumnos --> Nombre de la coleccion de datos
    # de lista    Nombre
        1         Juan -->Posicion1
        2         Guillermo  --> p2  }--> Coleccion de datos
        3         Ana   --> p3
        4         Luis  -->p4

        Se caracterizan por:
            1- Almacenar los elementos en posiciones contiguas de mnemoria, los elementos
             estan uno al lado del otro (1 - 2 - 3 - 4)
            2- Tienen un mismo nombre de variable que representa a todos los elementos (Lista de alumnos)
            3- Los elementos son asignados a una posicion dentro del vector (p1 - p2 - p3 - p4)
            4- Los arreglos trabajan en conjunto con índices que especifican la posicion de cada 
            elemento dentro del arreglo

    ··TIPOS DE ARRAY
        ·ARRAY UNIDIMENSIONALES o conocido como "VECTORES"
        [][][][]

        ·ARRAY BIDIMENSIONALES o conocido como "MATRICES"
        [][][][]
        [][][][]

        ··VECTORES 
               Se representa graficamente de esta manera: [Juan][Guillermo][Ana][Luis]
               Es unidimensional porque es una lista de una sola dimension, la longitud o tamaño
               depende del numero de posiciones que nosotros asignamos al momento de declarar el VECTOR
               en este caso cuenta con 5 posiciones, la primera posicion SIEMPRE SERA 0 por lo tanto en este
               ejemplo tendriamos 4 posiciones porque contamos desde 0

            ·INDICE DE UN VECTOR
                Se representa graficamente como una flecha ^ y deben ser declarada como una variable de tipo 
                entero "int" y deben contener un nombre y un valor de inicio o arranque, esto ayuda a 
                recorrer todo el ARREGLO tanto de ida o vuelta con la finalidad de consultar, modificar,
                eliminar o insertar algun elemento en cualquier posicion del vector.

            ·SINTAXIS PARA PROGRAMAR VECTOR
                Hay que indicar el tipo de dato que vamos a utilizar puesto que todos los elementos que ingresen
                deberan de ser del mismo tipo de dato, luego asignamos un nombre, abrimos corchetes y 
                pasamos a poner "=" para inicializar el vector, escribimos la palabra "new" y el tipo de dato
                que vamos a usar para este vector seguido de corchetes el cual colocaremos el numero de posiciones 
                que deseamos que contenga nuestro vector: 
                
                EJEMPLO CREAR UN VECTOR*
                   int nombre[] = new int [numero de posiciones que contiene el vector]; 
                 
                   int lista[] = new int [5]; 
                   [][][][][]

                Para introducir elementos o datos dentro del vector debemos apoyarnos del indice que acompaña a 
                nuestro vector, el indice puede tener dos comportamientos, estatico o dinamico.

                    ·INDICE ESTATICO
                        No es necesario declararlo, solo basta con indicar el nombre y la posicion del vector donde queremos
                        que se mueva nuestro indice, no se movera de su posicion hasta que lo hagamos de manera manueal, escribiendo 
                        un codigo que indique al indice que se debe de mover a una determinada posicion.
                        
                        EJEMPLO*
                           nombredelvector[posicion_vector]=elemento_a_guardar;

                           lista[2]=8;
                        
                        -Aqui lo que acabamos de indicar es que en la "posicion 2" del vector "lista" se almacene
                        el numero "8"

                        Para imprimir los datos de un vector seria de la siguiente manera:

                           System.out.println(lista[2]);
                        SALIDA PANTALLA: 8
                      
                    ·INDICE DINAMICO
                        A diferencia de los indices estaticos, no requiere que le indiques que posiciones debe de
                        recorrer, tanto la ida como la vuelta la hara de manera automatica. Al igual que el estatico, 
                        no se debe declarar, esto lo haremos con una estructura repetitiva "for".
                        
                        EJEMPLO*
                           for(int i=0; i<numeros.length; i++){
                              vector[i]=i+10;
                           }
                        
                        Esta estructura repetitiva es la que se utiliza generalmente cuando trabajas con vectores en
                        java, ya que esta, nos permite declarar el indice dentro de su mismo cuerpo, mientras que las
                        otras no podemos, por lo tanto resulta mas comodo a la hora de trabajar con vector dinamico. 
                        
                        EJEMPLO* 
                           int numeros[]=new int[5];
                           
                           for(int i=0; i<numeros.length; i++){
                              numeros[i]=i+10;
                           }
                           
                              0     1     2     3     4
                           [null][null][null][null][null]
                              ^
                        Lo que hara este bucle es aplicarse hasta que "i" sea igual a la longitud del vector,
                        en este ejemplo hemos puesto 5 posiciones al vector, por lo tanto iniciaria el bucle 
                        de manera que i(0)<numeros.length(5), si, por lo tanto pasa a la instruccion la cual
                        indica que el vector "numeros" con la posicion [i](0), recibira el valor de i+10(10+0)
                        por lo tanto, en la posicion 0 se le añadira el valor 10, luego como ha finalizado la
                        instruccion, el valor de i aumeanta en 1, ahora i=1, volvemos a lo mismo, i(1)<numeros.length(5)
                        si, entonces en numeros[i](1)se le añadira el valor de i+10(1+10).
                       
                        La palabra "null" significa un valor nulo, vacio, si imprimieras una posicion
                        de un vector la cual no le has puesto ningun tipo de valor, te mostraria esta
                        palabra.
                        
                        El metodo lenght nos ayuda a saber cuantos caracteres o cual es la longitud de
                        tamaño de dicha cadena, no solo sirve para las cadena tipo string, sirve para los
                        vectores, con su ayuda podemos saber el numero o tamaño de POSICIONES que tiene 
                        dicho array, no el contenido. 
                        Es util sobretodo en casos donde el vector recibe por parte del usuario la cantidad
                        de posiciones que el quiere que tenga el vector, porque de ser asi, no importa la 
                        longitud que tenga, siemnpre que "i" sea menor que el nº de posiciones, se aplicara 
                        el bucle
                        
------------------------------------------------------------------------------------------------------------------------

        ··MATRICES
             Una matriz es un espacio de memoria seccionado o dividido en varias partes, pero aqui, a diferencia
             del vector, podemos guardar datos en dos dimensiones. Para poder hacer uso de una matriz, necesitamos
             de dos indices.
             
             ·SINTAXIS DE UNA MATRIZ
               Tal y como si se tratara de un vector, el proceso es practicamente el mismo, la diferencia es que como
               indicamos antes, necesitaremos de dos indices, por lo tanto, crearemos la matriz con dos corchetes donde
               iran los indices "i" y "j". 
               Indicamos primero el tipo de dato que va almacenar nuestra matriz, seguidamente le indicamos un nombre y 
               abrimos los dos corchetes, asi indicamos que es bidimensional, seguidamente despues del igual, indicamos
               el new con el tipo de dato asignado y el numero de filas y columnas que queremos que tenga nuestra matriz.   
             
                *EJEMPLO DE CREAR UNA MATRIZ
                
                    Dato nombre_matriz[j][i]=new int[nºfilas][nºcolumnas];
                     
                    String matriz[][]=new String [4][4];
              
               Se representaria graficamente de esta manera:
             
                  *EJEMPLO
                  
                      ^i
                       0     1      2        3
             ^j  0  [Juan][Luis][Guillermo][Pedro] 
                 1  [Gerardo][Esteban][Mario][Ana]
                 2 [Fernando][Carlos][Ernesto][Carmen]
                 3 [Eduardo][Santiago][Noemi][Maria]  
             
                        ^ Indice i -> posicion 0
                        ^ Indice j -> posicion 0    
                        
                    El indice "i" se encargara de recorrer las columnas (vertical) y el indice j de recorrer las filas(horizontal).
                    Hacemos uso de dos indices puesto que un solo indice no puede recorrer dos dimensiones. 
                    Al igual que los vectores, las matrices cuentan con indices estaticos y dinamicos.
              
                      ·INDICE MATRIZ ESTATICO
                          La funcion es la misma que en un vector, solo que hay que indicar a dos indices para llegar
                          al dato que deseamos, por ejemplo, en el ejemplo anterior, si quisieramos imprimir el valor 
                          "Carmen" habria que primero indicar al indice "i" que se mueva a la columna "3" y despues que el 
                          indice "j" se mueva a la fila "2" 
                           
                             *EJEMPLO
                                System.out.print(matriz[j][i]);
                               
                                  System.out.print(matriz[2][3]);
                                  
                          Si quisieramos añadir un dato dentro de una de las posiciones lo hariamos de la siguiente manera:
                               
                                nombre_matriz[nºfila][ºcolumna]=elemento_a_guardar;

                                matriz[0][0]="Kevin";
                           
                          De esta manera, donde esta almacenado el dato "Juan" se cambiaria por "Kevin" puesto que hemos indicado
                          que se almacene dicho dato en la columna 0 y la fila 0.

                      ·INDICE MATRIZ DINAMICO
                        Las matrices puede tener un comportamiento dinamico, que se rellene automaticamente, para esto recurrimos a
                        la estructura repetitiva for, esta nos ayuda a darle ese comportamiento dinamico a nuestras arrays. 
                      
                        *EJEMPLO
                        
                        Filas = 3
                        Columnas = 3
                        Contador = 1
                        
                        int numeros[][]=new int [filas][columnas];
                        
                           for(int j=0; j<filas; i++){
                              for(int i=0; i<columnas; i++){
                                 numeros[j][i]=contador;
                                 contador++;
                                 
                                 System.out.print("[" + numeros[j][i] + "]");                              
                              }
                              System.out.print("");
                           }
                                   ^i
                                    0  1  2        
                            ^j  0  [1][2][3]
                                1  [4][5][6]
                                2  [7][8][9]
                                
                          i=0
                          j=0      
                          contador = 1
                 
                        Empezamos declarando la matriz, una vez recibido los valores y se crea la matriz entramos en la primera parte,
                        el primer for lo iniciamos con una variable local llamada "j" que sera el numero de fila en el que se encontrara
                        el indice por lo cual tendra un valor de "0", como se cumple la condicion entra a la instruccion la cual es otro for.
                       
                        Entramos en la misma estructura repetitiva pero con la variable local llamada "i", como se cumple la condicion puesto que
                        i=0 y columnas=3 entonces i<columnas, se cumple la condicion y entramos en la instrucción, la instruccion dice que debe de 
                        guardar dentro de la matriz "numeros" en la posicion j y i lo que esta dentro de la variable contador, como i y j tienen un
                        valor 0 entonces se almacenara en la posicion 0, como contador tiene un valor de "1", se almacenara en 0,0.
                       
                        Seguidamente el programa despues de almacenar el valor, incrementara el valor de contador "contador++", que pasa de valer "1" 
                        a valer "2", despues de incrementar la variable, pasara ha hacer el print el cual en parentesis concatena con "numeros[j][i]",
                        como la posicion actual es 0 de ambas, imprimira la posicion 0,0. 
                        
                        Una vez finalizada la instruccion, incrementa el valor de la variable "i" y nuevamente da la vuelta en el mismo for, es decir, el 
                        for de "columnas" debido a que aun no ha terminado, sigue activo debido a que se sigue cumpliendo la condicion y hasta que no termine
                        de finalizar su instrucción ejecutara la misma instruccion hasta llegar a la columna 2 que seria la ultima, es decir, 3<3(i<columnas),
                        es igual mas no es menor, por lo tanto, deja de cumplirse la condicion y por lo tanto finaliza el bucle y pasa a la ultima instruccion de 
                        "filas", el cual es un print vacio que sirve como enter para que la pantalla siga escribiendo en la parte de abajo. 
                        
                        Volvemos al for de filas, como ya finalizo las instrucciones, incrementa el valor de j y pasa de ser "0" a "1", se mantiene la condicion por 
                        lo tanto sigue con la instruccion y entra en el for de columnas nuevamente, como ya habia finalizado este for por completo, vuelve a empezar 
                        de nuevo, es decir, que olvidara el valor de "i" al que se habia quedado y vuelve a declarar la variable "i" con un valor de "0". 
                                                                                                                                                                           
*/
    public static void main(String[] args) {
        /*EJERCICIO VECTOR ESTATICO
         Crea un vector de cinco posiciones, posteriormente guarda un número en cada una de las 
         posiciones del vector y finalmente imprimir en pantalla cada una de las posiciones para
         verificar que se hayan guardado los numeros de manera correcta.
*/

        int datos[] = new int [5];//creamos el array unidimensional con 5 posiciones: [][][][][]
        Scanner insert = new Scanner(System.in);
        int numeros=0;//variable para solicitar el dato al usuario para rellenar las posiciones del vector

        System.out.println("Bienvenido, indique los numeros que quiere almacenar dentro del vector: ");
        System.out.print("Posicion 1:  ");
        numeros = insert.nextInt();//solicitamos el dato que se almacenara dentro de la posicion 1 (0) en el vector "datos"
        datos[0]=numeros;//indicamos que la posicion 0 contendra el mismo valor que "numeros" que es el dato solicitado anteriormente

        System.out.print("Posicion 2:  ");
        numeros = insert.nextInt();
        datos[1]=numeros;
        
        System.out.print("Posicion 3:  ");
        numeros = insert.nextInt();
        datos[2]=numeros;
        
        System.out.print("Posicion 4:  ");
        numeros = insert.nextInt();
        datos[3]=numeros;
        
        System.out.print("Posicion 5:  ");
        numeros = insert.nextInt();
        datos[4]=numeros;
         
        //Aplicamos la estructura repetitiva "for each" para mostrar todo el contenido del vector
        for(int s : datos){
        System.out.print("'" + s + "'");
        }
        
        System.out.println(""); 
        
        /*EJERCICIO VECTOR DINAMICO
        Realiza un programa que contenga un vector cuya longitud sea proporcionado por el usuario,
        posteriormente solicitar al usuario los números necesarios para llenar todas las 
        posiciones del vector, es decir, si el usuario solicito un arreglo de 10 posiciones, entonces
        el programa deberá de solicitarle al usuario 10 números, y finalmente se debe de imprimir el 
        array en pantalla de la siguiente manera: [5][54][12][65][6][54][897]
*/
      Scanner in = new Scanner(System.in);
      int dato=0;//variable para almacenar el valor que cada posicion del vector
      
      System.out.print("Bienvenido al creador de array, indica la longitud del vector: "); 
      int longitud=in.nextInt();//solicitamos el valor al user que sera la longitud del vector
      
      int vector[]=new int[longitud];//creamos el array con el valor de la variable "longitud" que sera las posiciones que asigne el user

      
      System.out.println("Usted le ha asignado una longitud de: " + vector.length);//"vector.length" para verificar las posiciones asignadas al vector
     
      System.out.println("Ahora, indique los datos que quiere insertar en cada posicion del vector:  "); 

      //bucle para aplicar el vector dinamico
      for(int i=0; i<vector.length; i++){
         System.out.print("Posicion "+(i+1)+": ");//añadimos (i+1) al print para indicar la posicion del bloque al que solicitamos el dato al user, si solo pusieramos "i", seria "Posicion 0:"
         dato=in.nextInt();//solicitamos valor de la variable "dato" para asignarla a la posicion "i", como al principio
         //del bucle, "i=0", entonces la primera posicion sera 0, recuerda que el i++ solo se aplica cuando finaliza la instruccion  
         vector[i]=dato;//insertamos el valor de "dato" dentro de la posicion "i"=0, asi sucesivamente hasta llegar a la longitud del vector
      }
      
      System.out.println("Datos del vector:");
        for (int i = 0; i < vector.length; i++) {//aplicamos el bucle dinamico 
            System.out.print("Bloque " + (i + 1) + ": " + vector[i]);//print del numero de bloque (i=0 / i+1=bloque 1) y del valor de la posicion "i" del vector 
            if (i < vector.length - 1) {//solo imprime el separador si NO estamos en el último índice, leer de derecha a izq, i tiene que ser menor a la longitud del vector -1
            //si la longitud es 5, la 4ta posicion seria la ultima donde se imprimiria el separador
                System.out.print(" | "); // separador entre bloques
            }
        }
        
        
        /*EJERCICIO MATRIZ ESTATICA
        Crea un programa que muestre en pantalla una Matriz de 2 Filas y 2 Columnas con un numero
        dentro de cada posicion tal y como se muestra a continuacion:
        [5][2]
        [2][1]
*/

        System.out.println("");
        System.out.println("-------------------------");

      int matrix[][]=new int [2][2];
      
      matrix[0][0]=5;
      matrix[1][0]=2;
      matrix[0][1]=2;
      matrix[1][1]=5;
      
      System.out.println("Contenido de la matriz en formato tabla:");
      System.out.println("+---------+---------+");

      // for-each externo que recorre cada fila
      for (int[] fila : matrix) {
          // for-each interno recorre cada valor de la fila
          for (int valor : fila) {
              System.out.printf("| %7d ", valor); // %7d reserva 7 espacios
          }
      System.out.println("|"); // cierre de la fila
       System.out.println("+---------+---------+");
     }  
      
     /*EJERCICIO MATRIZ DINAMICA
     Crear un programa el cual solicite al usuario el nº de filas y columnas que quiere que tenga la matriz, seguidamente
     que el propio usuario rellene los bloques con caracteres y que se muestren reflejados en pantalla.
*/

        System.out.println("");
        System.out.println("-------------------------");
        
        Scanner on = new Scanner (System.in);
        
        System.out.println("Bienvenido al menu de matrices, cree la matriz indicando los siguientes datos: ");
        
        System.out.print("Nº Filas: ");
        int filas = on.nextInt();
        
        System.out.print("Nº Columnas: ");
        int columnas = on.nextInt();
        
        on.nextLine();//Limpia el salto de linia 
        
        String matriz[][] = new String [filas][columnas];
        
        System.out.println("Matriz de " + filas + " x " + columnas);
        
        for(int j=0; j<filas; j++){
         for(int i=0; i<columnas; i++){
            System.out.print("\nIndique el valor de la posicion " + (j+1) + "," + (i+1) + ": ");
            String info = on.nextLine();
            matriz[j][i]=info;
         }
         System.out.println("");
        }

        System.out.println("Contenido de la matriz:");
        System.out.println("+---------+---------+");
        
        for(String[] fila : matriz){
         for(String valor : fila){
             System.out.printf("| %4s ", valor);//Como estás guardando texto (String), debes usar %s para imprimir cadenas.
         }
         System.out.println("|");
         System.out.println("+---------+---------+");
        }
     
  }
}
