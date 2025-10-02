public class ayuda {
    import java.util.Scanner;

public class LaTrampaDelCamiOblidat {
    public static void main(String[] args) {
        // Variables declarades al principi
        Scanner scanner = new Scanner(System.in);
        boolean hasMapa = false;
        int decisio0;
        int decisio1;
        int decisio2;

        // Introducció a la història
        System.out.println("La Trampa del Camí Oblidat");
        System.out.println("En Rayo McQueen està fent una ruta d’entrenament per una carretera secundària del desert, lluny de Radiator Springs, quan de sobte **el seu GPS s’apaga**, el cel s’enfosqueix i una estranya boira vermella l’envolta. Quan frena, descobreix que el camí ha desaparegut… i en el seu lloc hi ha **una vella estació de servei abandonada**, coberta de cartells rovellats i pneumàtics trencats.");
        System.out.println("Just al costat de l’entrada, hi ha un **mapa antic enrotllat** damunt d’un bidó d’oli.");
        System.out.println("\nDecisió 0: Què fas?");
        System.out.println("1. Recollir el mapa antic.");
        System.out.println("2. Ignorar-lo i entrar directament a l’estació.");
        System.out.print("Introdueix la teva opció (1 o 2): ");
        decisio0 = scanner.nextInt();

        // Decisió 0: Si recull el mapa
        if (decisio0 == 1) {
            hasMapa = true;
            System.out.println("\nReculls el mapa antic. Ara el tens a la teva disposició.");
        } else {
            System.out.println("\nIgnoras el mapa i entres directament.");
        }

        // Descripció després d'entrar
        System.out.println("\nEstàs davant de l’estació de servei... La porta grinyola quan s’obre. A dins, tot està en silenci… excepte un lleu brunzit mecànic que ve del soterrani. Davant teu, hi ha dos camins:");
        System.out.println("\nDecisió 1: Baixar al soterrani o explorar el taller?");
        System.out.println("1. Opció A: Baixar al soterrani");
        System.out.println("2. Opció B: Explorar el taller");
        System.out.print("Introdueix la teva opció (1 o 2): ");
        decisio1 = scanner.nextInt();

        // Branca principal: Si baixa al soterrani (Opció A)
        if (decisio1 == 1) {
            System.out.println("\nOpció A: Baixar al soterrani");
            System.out.println("El soterrani és fosc i ple d’engranatges rovellats. Al centre, hi ha una màquina estranya amb palanques, llums intermitents i un cartell que diu: “Compte! Motor del Temps – No tocar.”");

            if (hasMapa == true) {
                // Si té el mapa al soterrani
                System.out.println("\nCom que tens el mapa, pots llegir les instruccions del revés.");
                System.out.println("\nDecisió 2: Seguir les instruccions o improvisar?");
                System.out.println("1. Seguir les instruccions.");
                System.out.println("2. Improvisar.");
                System.out.print("Introdueix la teva opció (1 o 2): ");
                decisio2 = scanner.nextInt();

                if (decisio2 == 1) {
                    // Final savi
                    System.out.println("\nSeguir instruccions: La màquina t’envia 10 anys enrere, just el dia de la teva primera cursa. Aprens humilitat i tornes amb una nova perspectiva. (Final savi)");
                } else {
                    // Final confús però feliç
                    System.out.println("\nImprovisar: La màquina explota, però et teletransporta a Radiator Springs sa i estalvi… encara que sense memòria del que ha passat. (Final confús però feliç)");
                }
            } else {
                // Sense mapa al soterrani: Final tràgic
                System.out.println("\nCom que NO tens el mapa, toques una palanca a l’atzar.");
                System.out.println("La màquina se sobrecarrega i et deixa atrapat en un bucle temporal. (Final tràgic)");
            }
        } else {
            // Branca: Explorar el taller (Opció B)
            System.out.println("\nOpció B: Explorar el taller");
            System.out.println("El taller és ple d’eines antigues i fotos de cotxes llegendaris. En una paret, hi ha un tauler amb tres claus penjades:");
            System.out.println("• Una clau daurada (brilla suaument)");
            System.out.println("• Una clau negra (amb marques de cremades)");
            System.out.println("• Una clau blava (coberta de pols)");

            System.out.println("\nDecisió 2: Quina clau tries?");
            System.out.println("1. Clau daurada.");
            System.out.println("2. Clau negra.");
            System.out.println("3. Clau blava.");
            System.out.print("Introdueix la teva opció (1, 2 o 3): ");
            decisio2 = scanner.nextInt();

            if (decisio2 == 1) {
                // Final mític
                System.out.println("\nClau daurada: Obre una porta secreta que porta a un garatge amb un cotxe fantasma que t’ensenya els secrets de la velocitat vertadera. Et converteixes en llegenda. (Final mític)");
            } else if (decisio2 == 2) {
                // Clau negra: Depèn del mapa
                System.out.println("\nClau negra: En tocar-la, el taller s’incendia.");
                if (hasMapa == true) {
                    // Final heroic
                    System.out.println("Com que tens el mapa, pots fer-lo servir per apagar les flames (és resistent al foc). Escapes i salves l’estació. (Final heroic)");
                } else {
                    // Final tràgic
                    System.out.println("Com que NO tens el mapa, quedes atrapat en el foc. (Final tràgic)");
                }
            } else {
                // Final emotiu
                System.out.println("\nClau blava: Obre una caixa amb una carta de Hudson Hornet. Et recorda que “la cursa no és només guanyar, és qui ets al final”. Tornes a casa amb el cor en pau. (Final emotiu)");
            }
        }

        // Fi del programa
        System.out.println("\n--- Fi de la història ---");
        scanner.close();
    }
}

}
