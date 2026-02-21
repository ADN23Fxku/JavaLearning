public class AB_VariablesYDatos {
    /*Tipos de datos en JAVA

        ·Primitivos
        ENTEROS 
            byte (-128 hasta 127)
            short (-32,768 hasta 32,767)
            int (-2,147,483,648 hasta 2,147,483,647)
            long (numero muy grande) 

        DECIMALES 
            float (permite 8 valores decimales a partir del coma)
            double (permite 15 valores decimales a partir del coma)

        OTROS 
            char (un solo caracter)
            boolean (true | false) 
        
        ·Tipos Objeto
            String (cadenas de texto) 
 */
    public static void main2 (String[] args){
        int num1 = 1;
        int num2 = 2;
        int result = 0;

        result = num1 + num2;

        System.out.println ("La suma de " + num1 +/*El simbolo de suma es un signo de concatenación, es necesario para añadir las variables en un print */ 
        " y " + num2 + " da como resultado: " + result);
    }
   
    /* Variable CONSTANTE
        Una 'constante' es una variable cuyo valor no puede cambiar después de ser inicializada. 
        En Java, se definen utilizando la palabra clave "final". Las constantes son útiles para 
        representar valores que nunca cambiarán, como el valor de PI, los meses del año o los tipos de IVA.

        Nombres de las constantes:
            Los nombres de las constantes en Java deben seguir ciertas reglas para facilitar su identificación y comprensión:

            Normalmente se escriben en mayúsculas para distinguirlas de las variables.
            Si el nombre consta de varias palabras, se separan con el carácter de subrayado _

            Ejemplos de nombres de constantes válidos:

                final int EDAT_MINIMA
                final double PI
                final String COLOR_PREFERIDO

                */
                        public static void main1(String[] args) {
                            final int EDAD_MINIMA = 18; // Declara una constante de tipo int para guardar la edad
                            System.out.println("L'edat mínima per votar és: " + EDAD_MINIMA); // Imprime la constante EDAD
                        }
                        
   
}
