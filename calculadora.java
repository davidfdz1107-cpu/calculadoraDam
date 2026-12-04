public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }
     
public int restar(int a, int b) {
    return a - b;
}



    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();


        System.out.println(" bienvenido a la calculadora de david: "
                + calculadora.sumar(5, 3));
    }
} 

//borrar este mensaje

//este comentario se va a eliminar