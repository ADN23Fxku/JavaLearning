public class C_EstructuraDeControl_Switch_Case {
      /*ESTRUCTURA DE CONTROL "Switch case"  
      
      switch(parametro){
         case 1: ..... INSTRUCCION.....;
            break;
      }
      
      Dentro del parentesis lo que tendriamos que poner seria un parametro
      (Un parametro es una variable para recibir valores de entrada, basicamente 
      una variable la cual se le asignara un valor para luego darle un uso a ese 
      valor), switch solo permite dos tipos de datos, "int" (enteros) y "char" (caracteres),
      este tipo de dato solo permite un unico caracter, una letra o un numero.
      
*/
      
    public static void main(String[] args) {
        
        int num_1 = 5, num_2 = 3, result = 0;

        int parametro = 1; //parametro donde ira almacenado el dato donde se seleccionara el case
        
        
        switch (parametro){
            /*Son muy parecidos a los "if" el cual solicita una estructura condicional
            pero el switch solicita una estructura de control, no basta con solo escribirlo,
            hay que poner las opciones dentro del switch las cuales se conocen como "case"
            */
            /*"parametro" vale 1 por lo tanto el switch lo detecta como que 
             vale "1" y irira al "case 1", de no poner un break, ejecutaria el "case 2"
             */
            //despues de indicar la instruccion al case, hay que poner un break, asi indica que ya finalizo de ejecutarse el caso
            
            case 1: result = num_1 + num_2;
                System.out.println("El resultado de la suma es: " + result);
                break;

            case 2: result = num_1 - num_2;
                System.out.println("El resultado de la resta es: " + result);
                break;
                //podemos poner varios "case" como puede ser "case 2" siempre con un break al final
            case 3: result = num_1 * num_2;
                System.out.println("El resultado de la multiplicacion es: " + result);
                break;
            case 4: result = num_1 / num_2;
                System.out.println("El resultado de la division es: " + result);
                break;
            default: System.out.println("Error, parametro indicado no existe.");
                break;
        }
        /*Si en la variable "parametro" colocaramos el valor 10 por ejemplo,
        el programa se romperia debido a que el switch solo tiene 4 casos, pero
        podriamos optar por una alternativa que seria colocar un "default", el 
        cual resuelve este problema, si se acaban las opciones o no se encuentra el 
        parametro que envie una opcion predeterminada al switch.
         */
    }
}
