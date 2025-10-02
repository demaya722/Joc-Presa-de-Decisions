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
        System.out.print("\n=======\"La Trampa del Camí Oblidat\"=======");
        // Introducció a la història
        System.out.println("\nEn Rayo McQueen està fent una ruta dentrenament per una carretera secundària del desert,"); 
        System.out.println("lluny de Radiator Springs, quan de sobte **el seu GPS sapaga, el cel senfosqueix i una estranya boira vermella lenvolta.");
        System.out.println("Quan frena, descobreix que el camí ha desaparegut… i en el seu lloc hi ha una vella estació de servei abandonada, ");
        System.out.println("coberta de cartells rovellats i pneumàtics trencats.");
        System.out.println("Just al costat de lentrada, hi ha un **mapa antic enrotllat** damunt dun bidó doli.");
        System.out.println("\nDecisió 0: Què fas?");
        System.out.println("1. Recollir el mapa antic.");
        System.out.println("2. Ignorar-lo i entrar directament a lestació.");
        System.out.print("Introdueix la teva opció (1 o 2): ");
        decisio0 = scanner.nextInt();

        if (decisio0 == 1) {
            hasMapa = true;
            System.out.println("\nRecollir el mapa antic");
        }
            else {
                System.out.println("\ngnorar-lo i entrar directament a lestació.");
            }
    
        // Descripció després d'entrar
        System.out.println("\nEstàs davant de lestació de servei... La porta grinyola quan sobre.");
        System.out.print("A dins, tot està en silenci… excepte un lleu brunzit mecànic que ve del soterrani. Davant teu, hi ha dos camins:");

        System.out.println("\nDDecisió 1: Baixar al soterrani o explorar el taller? ");
        System.out.println("1. Opció A: Baixar al soterrani");
        System.out.println("2. Opció B: Explorar el taller");
        System.out.print("Introdueix la teva opció (1 o 2): ");
        decisio1 = scanner.nextInt();

        //Si baixa al soterrani (Opció A)
        if (decisio1 == 1) {
            System.out.println("\nOpció A: Baixar al soterrani");
            System.out.println("El soterrani és fosc i ple dengranatges rovellats. Al centre, hi ha una màquina estranya amb palanques, llums intermitents i un cartell que diu:");
            System.out.println("“Compte! Motor del Temps (No tocar).” ");

            // Si té el mapa al soterrani
            if (hasMapa == true) {
                System.out.println("\nCom tens el mapa, podries llegir les instruccions del reves.");
                System.out.println("Decisió 2: Activar la màquina o sortir corrents?");
                System.out.println("1. Seguir les instruccions.");
                System.out.println("2. Improvisar.");
                System.out.print("Introdueix la teva opció (1 o 2): ");
                decisio2 = scanner.nextInt();

                if (decisio2 == 1) {
                    //Final savi
                    System.out.println("\nSeguir instruccions: La màquina t’envia 10 anys enrere, just el dia de la teva primera cursa. Aprens humilitat i tornes amb una nova perspectiva. ");
                    
                }
            }
            
        }

                

        



        
    }
}
