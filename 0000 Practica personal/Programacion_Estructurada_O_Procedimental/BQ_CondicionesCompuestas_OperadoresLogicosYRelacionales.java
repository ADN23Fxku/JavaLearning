import java.util.Scanner;
public class BQ_CondicionesCompuestas_OperadoresLogicosYRelacionales {
    /* OPERADORES RELACIONALES; (solo puede funcionar si lo colocas entre dos elementos)
        < -- menor que / 5<4 elemento 5 y 4
        > -- mayor que / ..
        == -- igual a / ..
        != -- no igual a (diferente) / ..
        <= -- menor que o igual a / ..
        >= -- mayor que o igual a / ..
        Aqui solo comparamos elementos.

    OPERADORES LOGICOS;
    Nos permite comparaciones y decir que una condicion se debe de cumplir por la condicion 
    A o B , aqui comparamos condiciones, no elementos.
        && -- seria un AND (Haz la tarea && lava la ropa), nos indica ambas acciones
        || -- seria un OR (Haz la tarea || lava la ropa), nos plantea una alternativa
            
    OPERADORES DE ASSIGNACION;
    = -- asigna un valor a una variable / int num = 5; num=10; ahora "num" vale 10
    += -- suma y asigna el resultado a la variable
    -= -- resta y asigna el resultado a la variable
    *= -- multiplica y asigna el resultado a la variable
    /= -- divide y asigna el resultado a la variable    

    El ORDEN DE PRECEDENCIA DE LOS OPERADORES siguen la siguiente jerarquia;
        OPERADORES ARITMETICOS (*,/,%) > OPERADORES  DE RELACION (==,!=.>,<) > OPERADORES LOGICOS (&&,||)
*/

     /* PRACTICA
        La Coca-Cola Company solicita un sistema que determine los dias de vacaciones
        los que tiene derecho un trabajador, tomando en cuenta las siguientes caracteristicas;
        Existen tres departamentos dentro de la empresa con sus respectivas claves:
            1. Departamento de Atención al cliente (Clave 1)
            2. Departamento de Logística (Clave 2)
            3. Gerencia (Clave 3)

        Trabajadores con clave1 (Atención al cliente)
            1. Con 1 año servicio, reciben 6 dy de vacaciones
            2. Con 2 a 6 años, reciben 14 dy
            3. A partir de 7 años, reciben 20 dy

            Trabajadores con clave2 (Logistica)
            1. Con 1 año servicio, reciben 7 dy de vacaciones
            2. Con 2 a 6 años, reciben 15 dy
            3. A partir de 7 años, reciben 22 dy

            Trabajadores con clave3 (Gerencia)
            1. Con 1 año servicio, reciben 10 dy de vacaciones
            2. Con 2 a 6 años, reciben 20 dy
            3. A partir de 7 años, reciben 30 dy

            EJEMPLO; 
                ·Gerardo clave 3, tiene 3 años de servivio - Recibe 20 dias.
                ·Luis clave 1, tiene 1 años de servivio - Recibe 6 dias.
                ·Felix clave 2, tiene 12 años de servivio - Recibe 22 dias.
                
        NOTA: El sistema debe solicitar el "Nombre", "Clave del departamento" y 
        "Antigüedad" del trabajador, posteriormente mostrar un mensaje que contenga 
        el nombre del trabajador y los dias de vacaciones a los que tiene derecho.


            SIEMPRE HACER UN DIAGRAMA DE FLUJO ANTES DE INICIAR UN PROGRAMA, ASI SABREMOS
            COMO EMPEZARIAMOS A CODIFICARLO

*/
    public static void main(String[] args) {

        //Declaramos el scanner para la recepcion de datos, .in sirve para indicar al objeto que va a recibir datos
        Scanner NombreEmpleado = new Scanner(System.in);
        Scanner datos = new Scanner(System.in);

        //Indicamos las variables donde se almacenara el dato que queremos
        String nombre = "";
        int clave = 0, Antiguedad = 0;

        // Inicio del programa y solicitud de la variable "nombre"
        System.out.println("Bienvenido al sistema vacacional de Coca-Cola Company");
        
        System.out.println("Cual es el nombre del trabajador? ");
         
        /*Leemos de dercha a izquierda, el usuario insertara un .nextLine (.nextInt seria un valor numerico)
        con su nombre el cual sera recibido por el Scanner "NombreEmpleado" y se
        almacenara en la variable "nombre"
        */
        nombre = NombreEmpleado.nextLine();
        
        System.out.println("Bienvenido " + nombre + ", cuantos años de servicio tiene? ");

        Antiguedad = datos.nextInt();

        System.out.println("¿Cuál es la clave de su departamento? ");

        clave = datos.nextInt();

        //Ahora formaremos una ESTRUCTURA CONDICIONAL ANIDADA  y compararemos elementos con un operador relacional
        if (clave == 1){ 
            /*Seguimos la estructura dentro de la misma solicitando el
            dato "Antiguedad" haciendo a demas una operacion racional con 
            otro elemento que seria un valor
*/
            if (Antiguedad == 1) {
                System.out.println(nombre + ", le pertocan 6 dias libres.");
            } 
            /*Abrimos un "else if" para que en caso de no ser 1, entonces 
            comprobar si son de 2 a 6 años, comparando las condiciones de
            la operacion racional con un operador logico entre medio, en este
            caso "AND" --> &&
*/
            else if (Antiguedad >= 2 && Antiguedad <=6) {
                System.out.println(nombre + ", le pertocan 14 dias libres.");
            } else if (Antiguedad == 7) {
                System.out.println(nombre + ", le pertocan 20 dias libres.");
            } else {
                System.out.println("Usted no tiene actualmente disponible dias libres.");
            }
        } else if (clave ==2){
            if (Antiguedad == 1) {
                System.out.println(nombre + ", le pertocan 7 dias libres.");
            } else if (Antiguedad >= 2 && Antiguedad <6) {
                System.out.println(nombre + ", le pertocan 15 dias libres.");
            } else if (Antiguedad == 7) {
                System.out.println(nombre + ", le pertocan 22 dias libres.");
            } else {
                System.out.println("Usted no tiene actualmente disponible dias libres.");
            }
        } else if (clave == 3){
            if (Antiguedad == 1) {
                System.out.println(nombre + ", le pertocan 10 dias libres.");
            } else if (Antiguedad >= 2 && Antiguedad <6) {
                System.out.println(nombre + ", le pertocan 20 dias libres.");
            } else if (Antiguedad == 7) {
                System.out.println(nombre + ", le pertocan 30 dias libres.");
            } else {
                System.out.println("Usted no tiene actualmente disponible dias libres.");
            }
            //Fin del programa
        } else {
            System.out.println("La calve indicada no existe, por favor inserte una clave valida");
        }
    }
}
