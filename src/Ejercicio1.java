
import java.util.Scanner;
//konne mondanai
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, aprob = 0, susp = 0, edad, people;
        double price = 32, totalprice =0;
        boolean exit = false;
        char select;
        System.out.println("Selecciona una opcion: Aprobados y suspendidos (a), Billetes a Madrid (b), Salir del programa (c u otros)");
        select = input.next().charAt(0);
        switch(select) {
            case 'A':
            case 'a':
                System.out.println("Introduce una nota del 0 al 10. Introduce un valor invalido (<0 o >10) para salir del programa");
                while(!exit) {
                    n = input.nextInt();
                    if (n == -1||n>10){
                        if (aprob == susp){
                            System.out.println("Han habido tantos aprobados como suspendidos ("+ aprob +" y "+ susp +").");
                        }else if(aprob > susp){
                            System.out.println("Han habido más aprobados que suspendidos ("+ aprob +" a "+ susp +").");
                        }else{
                            System.out.println("Han habido más suspendidos que aprobados ("+ susp +" a "+ aprob +").");
                        }
                        exit = true;
                    }else if(n<5){
                        susp++;
                        System.out.println("Introduce otra nota. (<0 / >10 para salir)");
                    }else if(n>5){
                        aprob++;
                        System.out.println("Introduce otra nota. (<0 / >10 para salir)");
                    }
                }
                break;
            case 'B':
            case 'b':
                System.out.println("¿Cuantos vais a viajar?");
                people = input.nextInt();
                for (int i = 0; i<= people; i++){
                    System.out.println("Introduce la edad.");
                    edad = input.nextInt();
                    if (edad >110){
                        System.out.println("...Haz que tenga sentido."); //me sentía gracioso perdona
                        i = people +12;
                    }
                    else if(edad>65){
                        totalprice = totalprice + (price*0.9);
                        System.out.println("Aplicando descuento de tercera edad...");
                        i++;
                    }else if(edad >= 12 && edad <=15){
                        totalprice = totalprice + (price*0.92);
                        System.out.println("Aplicando descuento joven...");
                        i++;
                    }else if(edad<= 11 && edad >=4){
                        totalprice = totalprice + (price*0.65);
                        System.out.println("Aplicando descuento niño...");
                        i++;
                    }else if(edad < 4){
                        System.out.println("Los menores de 4 viajan gratis.");
                        i++;
                    }else{
                        totalprice = totalprice + price;
                        System.out.println("Aplicando tarifa estandar...");
                        i++;
                    }
                }
                System.out.println("Coste total: "+ totalprice);
                break;
            default:
        }
    }
}