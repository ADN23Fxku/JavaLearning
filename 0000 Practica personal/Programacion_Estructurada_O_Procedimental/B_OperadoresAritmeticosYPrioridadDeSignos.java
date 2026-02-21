public class B_OperadoresAritmeticosYPrioridadDeSignos {
    /* OPERADORES ARITMETICOS 
+ --> suma
- --> resta
* --> multiplicación
/ --> division
^ --> potencia
( ) --> prioridad entre operaciones 
La prioridad se sigue de la siguiente manera () > ^ > * Y / > + Y -  
*/
    public static void main(String[] args) {
        int num1 = 4;
        int num2 = 4;
        int result = 0;

        /* result = num1 + num2 / 2; (El resultado que esperariamos seria 4 porque 4+4=8/2=4 pero el codigo se lee de
         *  derecha a izquierda, por lo tanto el resultado seria 6 porque haria el orden segun el simbolo es decir: 
         * 4/2=2+4=6) */
        //result = num1 + num2 /2;

        result = num1 + num2 / 2; 
        System.out.println("Resultado incorrecto es: " + result);

        result = (num1 + num2) / 2; 
        System.out.println("Resultado correcto es: " + result);

    }
}
