
import java.util.Scanner;

//close to me
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int seg, min, hora;
        boolean exit = false;
        char movfe;
        String select, dia;
        while (!exit) {
            System.out.println("Selecciona una opcion: España, Japón, Salir del programa (cualquier otro valor)");
            select = input.nextLine();
            switch (select) {
                case "España":
                case "españa":
                    System.out.println("Introduce las horas");
                    hora = input.nextInt();
                    while (hora > 23 || hora < 0) {
                        System.out.println("No, no es correcto. Introduce las horas.");
                        hora = input.nextInt();
                    }
                    System.out.println("Introduce los minutos");
                    min = input.nextInt();
                    while (min > 60 || min < 0) {
                        System.out.println("No, no es correcto. Introduce los minutos.");
                        min = input.nextInt();
                    }
                    System.out.println("Introduce los segundos");
                    seg = input.nextInt();
                    while (seg > 60 || seg < 0) {
                        System.out.println("No, no es correcto. Introduce los segunds.");
                        seg = input.nextInt();
                    }
                    System.out.println("Hora introducida: " + hora + ":" + min + ":" + seg);
                    System.out.println("Introduce el día de la semana.");
                    System.out.println();
                    dia = input.nextLine();
                    dia = input.nextLine();
                    switch (dia) {
                        case "Lunes":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Martes";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Martes":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Miercoles";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Miercoles":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Jueves";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Jueves":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Viernes";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Viernes":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Sábado";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Sabado":
                        case "Sábado":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Domingo";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Domingo":
                            System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora + 8 > 23) {
                                hora = hora + 8 - 24;
                                dia = "Lunes";
                                System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("Japón: " + dia + ", " + (hora + 8) + ":" + min + ":" + seg);
                            }
                            break;
                        default:
                            System.out.println("Algo ha salido mal. No se ha podido hacer.");
                            break;
                    }
                    System.out.println("¿Quieres salir (Y/N)?");
                    movfe = input.next().charAt(0);
                    if (movfe == 'Y' || movfe == 'y') {
                        exit = true;
                    }
                    break;
                case "Japón":
                case "japón":
                    System.out.println("Introduce las horas");
                    hora = input.nextInt();
                    while (hora > 23 || hora < 0) {
                        System.out.println("No, no es correcto. Introduce las horas.");
                        hora = input.nextInt();
                    }
                    System.out.println("Introduce los minutos");
                    min = input.nextInt();
                    while (min > 60 || min < 0) {
                        System.out.println("No, no es correcto. Introduce los minutos.");
                        min = input.nextInt();
                    }
                    System.out.println("Introduce los segundos");
                    seg = input.nextInt();
                    while (seg > 60 || seg < 0) {
                        System.out.println("No, no es correcto. Introduce los segunds.");
                        seg = input.nextInt();
                    }
                    System.out.println("Hora introducida: " + hora + ":" + min + ":" + seg);
                    System.out.println("Introduce el día de la semana.");
                    System.out.println();
                    dia = input.nextLine();
                    dia = input.nextLine();
                    switch (dia) {
                        case "Lunes":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                                hora = hora - 8 + 24;
                                dia = "Martes";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Martes":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                                hora = hora - 8 + 24;
                                dia = "Miercoles";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Miercoles":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                            hora = hora - 8 + 24;
                            dia = "Jueves";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            }else{
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Jueves":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                                hora = hora - 8 + 24;
                                dia = "Viernes";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Viernes":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                                hora = hora - 8 + 24;
                                dia = "Sábado";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Sabado":
                        case "Sábado":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                                hora = hora - 8 + 24;
                                dia = "Domingo";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        case "Domingo":
                            System.out.println("Japón: " + dia + ", " + hora + ":" + min + ":" + seg);
                            if (hora - 8 < 0) {
                                hora = hora - 8 + 24;
                                dia = "Lunes";
                                System.out.println("España: " + dia + ", " + hora + ":" + min + ":" + seg);
                            } else {
                                System.out.println("España: " + dia + ", " + (hora-8) + ":" + min + ":" + seg);
                            }
                            break;
                        default:
                            System.out.println("Algo ha salido mal. No se ha podido hacer.");
                    }
                    System.out.println("¿Quieres salir (Y/N)?");
                    movfe = input.next().charAt(0);
                    if (movfe == 'Y' || movfe == 'y') {
                        exit = true;
                    }
                    break;
                default:
            }
        }
    }
}