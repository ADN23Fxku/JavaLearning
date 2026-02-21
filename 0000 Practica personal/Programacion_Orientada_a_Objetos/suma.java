
public class Suma {
   /* CLASE Suma DEL OBJETO "VALOR"
         Si te fijas, esto es como el css de un html, donde añades las caracteristicas de los 
         divs al css y lo declaras en el html
*/

   /**1**
   Vamos a crear el espacio en memoria a las variables "val1" y "val2".
   
   Estando dentro, crearemos tres variables con un modificador de acceso de tipo privado, por
   que solo quiero que se utilicen dentro de la clase "2.0", indicaremos que es de tipo "int"
   y indicaremos el nombre.
   
      ·MODIFICADOR DE ACCESO PRIVADO
         Es el nivel más restrictivo en java, cuando un atributo, método o constructor se 
         declara como private, solo puede ser accedido desde dentro de la misma clase que 
         lo define. Nadie fuera de esa clase (ni otras clases del mismo paquete, ni clases 
         hijas) puede usarlo directamente
         
         ¿Para qué sirve?
            El uso de private es fundamental para aplicar encapsulamiento, uno de los pilares 
            de la programación orientada a objetos. Encapsular significa proteger los datos 
            internos de un objeto, evitando que otras partes del programa los modifiquen de forma 
            incorrecta o inesperada
   
      **EJEMPLO
      
      private int v1, v2, result;
      
      v1 sera valor1, v2 sera valor2 y result donde se almacenara el resultado de la suma. 
*/

      private int v1, v2, result;
      
      /*CONSTRUCTOR
         Ahora vamos a proceder a recibir las variables indicadas en el objeto, utilizaremos
         un metodo especial conocido como "CONSTRUCTOR" cuya función principal es inicializar 
         objetos cuando se crea una instancia de una clase. Es decir, se ejecuta automáticamente 
         al usar new para crear un objeto.
         
         Crearemos un constructor que se llame exactamente igual del tipo de la clase que estamos
         utilizando, es decir, nuestro objeto "valores" es de tipo ...2.0, entonces, cuando llegue 
         aqui buscara un constructor que se llame ...2.0, lo declararemos de la siguiente manera.
         
         
         public POO_ProgramacionOrientadaObjetos2.0(int val1, int val2){
            this.v1 = val1;
            this.v2 = val2;
      }
      
         Cuando nuestro objeto "valores" llegue aqui, va a encontrar dos espacios en memoria donde 
         podra depositar los datos que trae consigo, es decir, el objeto cuando va a la clase, se 
         lleva consigo las dos variables indicadas y buscara donde colocarlas, entonces el constructor 
         ...2.0 le indicara que los podra depositar dentro del parentesis indicando en este caso el 
         tipo de dato "int" puesto que las variables son de tipo entero. 
        
         Dentro del constructor debemos agregar algo que almacene los valores que acabamos de recibir 
         en nuevas variables porque si no, no se podran utilizar, por eso creamos las variables anteriormente.
        
         Usaremos la palabra clave "this"
          La palabra clave this en Java es una referencia al objeto actual, es decir, al objeto sobre el cual 
          se está ejecutando un método o un constructor.  
          
         Seguidamente pondremos punto y  usaremos la variable donde querremos guardar el valor 1 "val1" y 
         el valor 2 "val2", v1 y v2.
         
*/      
      public Suma(int val1, int val2){
            this.v1 = val1;
            this.v2 = val2;
      }
      
      /* Metodo (OPERACION)
          Creamos un metodo nuevo para realizar la suma, escribimos "public" porque queremos que este 
          metodo tenga comunicacion con otros metodos o con otras clases y escribimos la palabra "void" 
          la cual nos ayudara a indicar a este metodo que tiene que retornar un valor, de no utilizar 
          esta palabra no podremos utilizar el valor que de como resultado la suma.  
          
          Finalmente le ponemos un nombre "Operacion" y añadimos parentesis porque es un metodo,  y 
          abrimos corchetes.
          
          Dentro del metodo, ponemos que result= v1 + v2;
          
          Usamos esas variables porque son las que asignamos anteriormente que van a almacenar el valor 
          de las variables main.
     
*/
      
      
      public void Operacion(){
         result = v1 + v2;
      }
      
      /* Metodo (Imprimir)
          Creamos un metodo nuevo para hacer un print, escribimos "public" y "void" 
          la cual nos ayuda a indicar a este metodo que tiene que retornar un valor.  
          
          Finalmente le ponemos un nombre "Imprimir", añadimos parentesis y abrimos corchetes.
          
          Dentro del metodo, llamamos al metodo "Operacion" porque el es el que tiene el resultado.
          
          Ahora solo utilizamos el print y mostramos el resultado.
          
          Si no llamaramos al metodo Operacion, no daria error puesto que la variable resultado si 
          existe y puede imprimir el valor, pero la suma solo se ha realizado dentro del metodo
          Operacion, por lo cual, al haber escrito void en dicho metodo, ese resultado lo tiene Operacion.
          Por eso mismo, antes de realizar el print, llamamos al metodo de la suma.
     
*/
      
      public void  Imprimir(){
         Operacion();
         System.out.println("El resultado de la suma es: " + result);
      }

}
