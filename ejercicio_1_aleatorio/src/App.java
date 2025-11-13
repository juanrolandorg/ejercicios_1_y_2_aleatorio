public class App {
    public static void main(String[] args) throws Exception {
        // EJERCICIO 1: dados
        System.out.println("--------------------------------");
        System.out.println("Ejercicio 1: dados");
        System.out.println("");
        // tirada de tres dados y suma del total
        int dado1 = (int) ((Math.random() * 6) + 1);
        int dado2 = (int) (Math.random() * 6) + 1;
        int dado3 = (int) (Math.random() * 6) + 1;

        // Sumar los valores de los dados
        int suma = dado1 + dado2 + dado3;

        // Mostrar el resultado
        System.out.println("El valor del dado 1 es: " + dado1);
        System.out.println("El valor del dado 2 es: " + dado2);
        System.out.println("El valor del dado 3 es: " + dado3);
        System.out.println("La suma de los tres dados es: " + suma);

        // EJERCICIO 2: baraja  
        System.out.println("--------------------------------");
        System.out.println("Ejercicio 2: baraja");
        System.out.println("");
        

        //una carta necesita un numero y un palo
        //primero requiero un numero del 2 al 10; pq A=1; , J, Q, K
        int numero = (int) (Math.random()*12)+1;
        String paraimprimir="";
        switch (numero){
            case 1:
                paraimprimir = ("As");
                break;
            case 2:
                paraimprimir = ("2");
                break;
            case 3:
                paraimprimir = ("3");
                break; 
            case 4:
                paraimprimir = ("4");
                break;
            case 5:
                paraimprimir = ("5");
                break;
            case 6:
                paraimprimir = ("6");
                break;
            case 7:
                paraimprimir = ("7");
                break;
            case 8:
                paraimprimir = ("8"); 
                break;
            case 9:
                paraimprimir = ("9");
                break;
            case 10:
                paraimprimir = ("10");
                break;
            case 11:
                paraimprimir = ("J");  
                break;
            case 12:
                paraimprimir = ("Q");
                break;
            case 13:
                paraimprimir = ("K");
        
            default:
                break;
        }
        //ahora el palo
        int palo = (int) (Math.random() * 4) + 1;
        String palito="";
         String color ="";
        switch (palo) {
            case 1:
                palito =(" De Corazones");
                color ="\033[31m";
                break;
            case 2:
                palito =(" De Diamantes");
                color = ("\033[33m");
                break;
            case 3:
                palito =(" De Tréboles");
                color = ("\033[34m");
                break;
            case 4:
                palito =(" De Picas");
                color = ("\033[32m");
                break;
            
        }

        System.out.println("La carta seleccionada es: " +color + paraimprimir + palito +"\033[0m");


        

    }
}
