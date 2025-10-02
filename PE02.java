package ENTREGAS;

import java.util.Scanner;
public class PE02 {
    public static void main(String[] args) {

        // Variables
        boolean hasMapa;
        int recullMapa;
        int baixaSoterrani;
        int activarcioMaquina;
        int elecioClaus;

        Scanner scanner = new Scanner(System.in);

        // Introducció
        System.out.print("\n=======\"La Trampa del Camí Oblidat\"=======");

        // Introducció a la història
        System.out.println("\nEn Rayo McQueen està fent una ruta dentrenament per una carretera secundària del desert,");
        System.out.println("lluny de Radiator Springs, quan de sobte **el seu GPS sapaga, el cel senfosqueix i una estranya boira vermella lenvolta.");
        System.out.println("Quan frena, descobreix que el camí ha desaparegut… i en el seu lloc hi ha una vella estació de servei abandonada, ");
        System.out.println("coberta de cartells rovellats i pneumàtics trencats.");
        System.out.println("Just al costat de lentrada, hi ha un **mapa antic enrotllat** damunt dun bidó doli.");

        // ! Decició 1
        System.out.println("\nDecisió 0: Què fas?");
        System.out.println("1. Recollir el mapa antic.");
        System.out.println("2. Ignorar-lo i entrar directament a lestació.");
        
        System.out.print("Introdueix la teva opció (1 o 2): ");
        recullMapa = scanner.nextInt();

        hasMapa = recullMapa == 1;
        if (hasMapa) {
            System.out.println("\nRecollir el mapa antic");
        } else {
            System.out.println("\ngnorar-lo i entrar directament a lestació.");
        }

        // Descripció després d'entrar
        System.out.println("\nEstàs davant de lestació de servei... La porta grinyola quan sobre.");
        System.out.println("A dins, tot està en silenci… excepte un lleu brunzit mecànic que ve del soterrani. Davant teu, hi ha dos camins:");
        
        // ! Decició 2
        System.out.println("\nDecisió 1: Baixar al soterrani o explorar el taller? ");
        System.out.println("1. Opció A: Baixar al soterrani");
        System.out.println("2. Opció B: Explorar el taller");
        System.out.print("Introdueix la teva opció (1 o 2): ");
        baixaSoterrani = scanner.nextInt();

        // Si baixa al soterrani (Opció A)
        if (baixaSoterrani == 1) {
            System.out.println("\nOpció A: Baixar al soterrani");
            System.out.println("\nEl soterrani és fosc i ple dengranatges rovellats. Al centre, hi ha una màquina estranya amb palanques, llums intermitents i un cartell que diu:");
            System.out.println("Compte! Motor del Temps (No tocar). ");

            // Si té el mapa al soterrani
            if (hasMapa) {
                System.out.println("\nCom tens el mapa, podries llegir les instruccions del reves.");
                System.out.println("\nDecisió 2: Activar la màquina o sortir corrents?");
                System.out.println("1. Seguir les instruccions.");
                System.out.println("2. Improvisar.");
                System.out.print("\nIntrodueix la teva opció (1 o 2): ");
                activarcioMaquina = scanner.nextInt();

                if (activarcioMaquina == 1) {
                    // Final savi
                    System.out.println("\nSeguir instruccions: La màquina tenvia 10 anys enrere, just el dia de la teva primera cursa. Aprens humilitat i tornes amb una nova perspectiva. ");
                    System.out.println("Final savi");

                    //Final confús però feliç
                } else {
                    System.out.println("\nLa màquina explota, però et teletransporta a Radiator Springs sa i estalvi… encara que sense memòria del que ha passat. ");
                    System.out.println("Final confús però feliç");
                }
            } else {
                // Si NO tens el mapa: Final tràgic
                System.out.println("\nCom que NO tens el mapa, toques una palanca a latzar.");
                System.out.println("La màquina se sobrecarrega i et deixa atrapat en un bucle temporal. (Final tràgic)");
            }

            // Explorar el taller (Opció B)
        } else {
            System.out.println("\nOpció B: Explorar el taller");
            System.out.println("El taller és ple deines antigues i fotos de cotxes llegendaris. En una paret, hi ha un tauler amb tres claus penjades:");

            // CLAUS
            System.out.println("\n====================CLAUS====================");
            System.out.println("• Una clau daurada (brilla suaument)");
            System.out.println("• Una clau negra (amb marques de cremades)");
            System.out.println("• Una clau blava (coberta de pols)");
            System.out.println("Introdueix la teva opció (1, 2 o 3): ");
            elecioClaus = scanner.nextInt();

            if (elecioClaus == 1) {
                // Final mític
                System.out.println("\nClau daurada:");
                System.out.println("Obre una porta secreta que porta a un garatge amb un cotxe fantasma que tensenya els secrets de la velocitat vertadera. Et converteixes en llegenda.");
                System.out.println("Final mític");
                
            } else if (elecioClaus == 2) {
                System.out.println("\nClau negra:");
                System.out.println("En tocar-la, el taller sincendia.");
                
                if (hasMapa) { //Final heroic
                System.out.println("Si tens el mapa, pots fer-lo servir per apagar les flames (és resistent al foc). Escapes i salves l’estació.");
                System.out.println("Final heroic");

            }   else { //Final tràjic
                System.out.println("Com que NO tens el mapa, quedes atrapat en el foc");
                System.out.println("Final tràjic");
            }

            } else { //Final emotiu
                System.out.println("\nClau blava:");
                System.out.println("Obre una caixa amb una carta de Hudson Hornet. Et recorda que “la cursa no és només guanyar, és qui ets al final”. Tornes a casa amb el cor en pau. (Final emotiu)");

            }

        }

    }
}
