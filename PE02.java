package ENTREGAS;

import java.util.Scanner;

public class PE02 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        boolean hasMapa = false;
        int decisio0;
        int decisio1;
        int decisio2;

        //Introducció
        System.out.print("=======\"La Trampa del Camí Oblidat\"=======");
        // Introducció a la història
        System.out.println("En Rayo McQueen està fent una ruta d’entrenament per una carretera secundària del desert, lluny de Radiator Springs, quan de sobte **el seu GPS s’apaga**, el cel s’enfosqueix i una estranya boira vermella l’envolta. Quan frena, descobreix que el camí ha desaparegut… i en el seu lloc hi ha **una vella estació de servei abandonada**, coberta de cartells rovellats i pneumàtics trencats.");
        System.out.println("Just al costat de l’entrada, hi ha un **mapa antic enrotllat** damunt d’un bidó d’oli.");
        System.out.println("\nDecisió 0: Què fas?");
        System.out.println("1. Recollir el mapa antic.");
        System.out.println("2. Ignorar-lo i entrar directament a l’estació.");
        System.out.print("Introdueix la teva opció (1 o 2): ");
        decisio0 = scanner.nextInt();

        if (decisio0 == 1) {
            hasMapa = true;
            System.out.println("\nRecollir el mapa antic");
        }
            else {
                System.out.println("\ngnorar-lo i entrar directament a l’estació.");
            }
    
                

        



        
    }
}
