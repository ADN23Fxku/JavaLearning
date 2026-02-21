import java.util.Scanner;

public class POO_ProgramacionOrientadaObjetos {

   /* PROGRAMACION ORIENTADA A OBJETOS (POO)
    La POO, es una manera de diseñar y desarrollar software que trata de imitar la realidad tomando algunos conceptos esenciales
    de ella, el primero de estos es, el de objetos, cuyos rasgos son la IDENTIDAD, el ESTADO y el COMPORTAMIENTO.
    
        -La IDENTIDAD es el nombre que distingue a un objeto de otro, lo que hace que un objeto sea único.
        -El ESTADO son las caracteristicas que describen al objeto
        -El COMPORTAMIENTO es lo que puede hacer el objeto

    Por ejemplo, supongamos que tenemos dos perros, con el nombre Anibal y Musa.
    
    "Anibal" y "Musa" son su IDENTDIAD

        Anibal
            -Raza: Salchicha                           |
            -Edad: 10 años                             } todo esto seria el ESTADO
            -Rasgos fisicos: Color negro patas cortas  |
        ---------------------------------------------------------------------------
            ·Ladra
            ·Corre
            ·Dureme                    todo esto seria el COMPORTAMIENTO
            ·Come
 
        Musa
            -Raza: Terrier                                 |
            -Edad: 1 año                                    } ESTADO
            -Rasgos: Color balnco y negro, peludo, pequeño |
        ---------------------------------------------------------------------------
            ·Ladra
            ·Corre
            ·Dureme                 COMPORTAMIENTO
            ·Come       
            ·Juega        
        
    Si pidieran hacer un POO que simule a estos dos perros:
        - Creariamos una clase Perro.Java con: 
            - Variables: Raza, Edad, Color
            - Metodos: ladrar(), correr(), dormir(), comer() y jugar()
            - Identificadores: Anibal y Musa

    Los metodos recuerda que son el COMPORTAMIENTO que puede tener el objeto.

    Conclusión:
        · Un identificador, es el nombre del objeto, es decir, la IDENTIDAD
        · Las variables, son las caracteristicas del objeto
        · Los metodos, son el COMPORTAMIENTO de nuestro objeto
            -todos los perros pueden tener los mismos métodos, pero no todos los objetos los usan igual.
*/

//Vamos a crear un programa basico de suma creando un objeto.

   /* DOS CLASES (Suma)
      
      Creamos dos clases porque en una ira el metodo main donde se ejecutara
      unicamente la solicitud de datos desde teclado por parte del usuario y 
      la impresion del resultado en pantalla
      
      Por otro lado, la clase 2.0 se encargara de ejecutar la parte logica del
      programa.
*/
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);

        System.out.println("Indicame el primer valor: ");
        int val1=in.nextInt();

        System.out.println("Indicame el segundo valor: ");
        int val2=in.nextInt();
        
        Suma valores = new Suma (val1, val2); 
        /*Aqui indicamos que estos valores los queremos enviar a la clase 2.0, esta
        clase sera la parte logica del programa.  
        
         COMO LOGRAMOS ENVIAR LOS VALORES A LA OTRA CLASE?
            Deberemos crear un objeto del TIPO de clase con el que vamos a enviar los
            datos.
            
            Creamos por ejemplo un objeto de tipo 2.0(Nombre de la clase) con el nombre
            valores (el nombre del objeto puede ser el que tu quieras), indicaremos "igual"
            a un nuevo objeto de tipo 2.0 (new 2.0()) y añadimos parentesis.
            
            Esto se permite porque verifica que es un objeto que se va a comunicar con la clase 2.0,
            no solo basta con crear el objeto, debemos indicar que va a enviar dos valores, "val1","val2"
            y colocarlos dentro del parentesis (val1, val2), si tuvieramos mas variables las colocariamos
            aqui dentro.
            
            
            ** EJEMPLO PARA DECLARAR OBJETO
            
            nombreclase nombreObjeto = new nombreclase(NombreVariable,);
            
            POO_ProgramacionOrientadaObjetos2.0 valores = new POO_ProgramacionOrientadaObjetos2.0(val1, val2); 
            
            No obstante, aun no hemos terminado, debemos de colocar las variables dentro de un espacio en memoria,
            de aqui que puede que nos indique error si creamos el objeto. 
            Si que estan dentro de un espacio de memoria en los parentesis de la declaracion del objeto, pero aqui
            solo los enviamos a la clase 2.0 donde buscara ese espacio en memoria, de no encontrarlo regresara al
            main indicado el error al no haber encontrado el espacio en memoria.
            
            **1**
*/
         /*USAR METODO IMPRIMIR
*/
         valores.Imprimir();
    }
}
