import java.util.ArrayList;
import java.util.Scanner;

public class jocRPG {
    public static void main(String[] args) {
        jocRPG p = new jocRPG();
        p.principal();
    }

    public void principal() {
        Scanner sc = new Scanner(System.in);
        // Creem l'ArrayList de personatges
        ArrayList<Personatge> personatges = new ArrayList<>();

        // Creem l'ArrayList d'armes
        ArrayList<Armes> armes = new ArrayList<>();

        // Les armes es creen de manera automàtica al iniciar el programa
        creacioArmes(armes);
        boolean sortir = false;

        while (sortir == false) {
            System.out.println("=== Menú inicial ===");
            System.out.println("1. Crear un nou personatge");
            System.out.println("2. Jugar una partida");
            System.out.println("3. Sortir del programa");
            int opcioPrincipal = sc.nextInt();

            switch (opcioPrincipal) {
                case 1:
                    System.out.println("== Com vols crear el personatge? ==");
                    System.out.println("1. Manualment");
                    System.out.println("2. Automàticament");
                    int menupj = sc.nextInt();

                    switch (menupj) {
                        case 1:
                            creacioPersonatge(sc, personatges);
                            break;
                        case 2:
                            crearPersonatgeAleatori(personatges);
                            break;
                        default:
                            System.out.println("Error, torna-ho a intentar");
                            break;
                    }

                    break;
                case 2:
                    // Aquí deixem escollir els personatges
                    System.out.println("Selecciona el jugador 1");
                    for (int i = 0; i < personatges.size(); i++) {
                        System.out.println((i + 1) + ". " + personatges.get(i).getNomPropi());
                    }
                    int opcioJugador1 = sc.nextInt();
                    // El "-1" és perquè la posició d'un pj a l'Array és 0 però al menú és el 1r
                    Personatge jugador1 = personatges.get(opcioJugador1 - 1);
                    System.out.println("Selecciona el jugador 2");
                    for (int i = 0; i < personatges.size(); i++) {
                        System.out.println((i + 1) + ". " + personatges.get(i).getNomPropi());
                    }
                    int opcioJugador2 = sc.nextInt();
                    Personatge jugador2 = personatges.get(opcioJugador2 - 1);

                    // Aquí filtrem que no puguin escollir els dos jugadors el mateix personatge
                    if (jugador1 == jugador2) {
                        System.out.println("No pots seleccionar el mateix personatge!");
                    }
                    System.out.println("Iniciant partida...");
                    metodeJoc(sc, personatges, armes, jugador1, jugador2);
                    break;
                case 3:
                    sortir = sortirDelPrograma();
                    System.out.println("Sortint del programa...");
                    break;
                default:
                    System.out.println("Error, torna-ho a intentar!");
                    break;
            }
        }
    }

    public boolean sortirDelPrograma() {
        return true;
    }

    public void creacioPersonatge(Scanner sc, ArrayList<Personatge> personatges) {
        System.out.println("Introdueix el nom del personatge");
        String nomPropi = sc.next();
        System.out.println("Escriu la raça del personatge que vols crear (humà, elf, orcs o nans");
        String raça = sc.next();
        System.out.println("Introdueix l'edat del personatge");
        int edat = sc.nextInt();
        sc.nextLine();
        System.out.println("Ara definirem les estadístiques del nostre personatge...");

        System.out.println("Totes les estadístiques tenen 5 punts base i tu pots repartir 25 al teu gust");
        int força = 5;
        int destresa = 5;
        int constitucio = 5;
        int inteligencia = 5;
        int saviesa = 5;
        int carisma = 5;
        int velocitat = 5;
        int salut = 0;
        int mana = 0;

        // Afegim una variable de puntsRestants per afegir 60 exactes
        int puntsRestants = 25;
        int menupunts;
        while (puntsRestants > 0) {
            System.out.println("Punts restants = " + puntsRestants);
            System.out.println("On vols afegir 1 punt?");
            System.out.println("1. Força");
            System.out.println("2. Destresa");
            System.out.println("3. Constitució");
            System.out.println("4. Intel·ligència");
            System.out.println("5. Saviesa");
            System.out.println("6. Carisma");
            System.out.println("7. Velocitat");
            menupunts = sc.nextInt();
            switch (menupunts) {
                case 1: // Força
                    if (força < 20) {
                        força += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Força ja és 20, no es pot augmentar més.");
                    }
                    break;

                case 2: // Destresa
                    if (destresa < 20) {
                        destresa += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Destresa ja és 20, no es pot augmentar més.");
                    }
                    break;

                case 3: // Constitució
                    if (constitucio < 20) {
                        constitucio += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Constitució ja és 20, no es pot augmentar més.");
                    }
                    break;

                case 4: // Intel·ligència
                    if (inteligencia < 20) {
                        inteligencia += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Intel·ligència ja és 20, no es pot augmentar més.");
                    }
                    break;

                case 5: // Saviesa
                    if (saviesa < 20) {
                        saviesa += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Saviesa ja és 20, no es pot augmentar més.");
                    }
                    break;

                case 6: // Carisma
                    if (carisma < 20) {
                        carisma += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Carisma ja és 20, no es pot augmentar més.");
                    }
                    break;

                case 7: // Velocitat
                    if (velocitat < 20) {
                        velocitat += 1;
                        puntsRestants -= 1;
                    } else {
                        System.out.println("Velocitat ja és 20, no es pot augmentar més.");
                    }
                    break;

                default:
                    System.out.println("Error, torna-ho a intentar");
                    break;
            }
            // Calculem la salut i el mana un cop tenim la constitució i la intel·ligència
            salut = (constitucio * 50);
            mana = (inteligencia * 30);
        }
        // Utilitzem el mètode constructor per crear un objecte nou "Personatge"
        Personatge p = new Personatge(nomPropi, raça, edat, força, destresa, constitucio, inteligencia, saviesa,
                carisma,
                salut, mana, velocitat);
        // L'afegim a l'ArrayList
        personatges.add(p);
        sc.nextLine();
        mostrarEstadistiques(p);
    }

    public void mostrarEstadistiques(Personatge p) {

        System.out.println("====== INFORMACIÓ =========");
        System.out.println("Nom = " + p.getNomPropi());
        System.out.println("Edat = " + p.getEdat());
        System.out.println("Raça = " + p.getRaça());

        System.out.println("====== ESTADÍSTIQUES ======");
        System.out.println("Força = " + p.getForça());
        System.out.println("Destresa = " + p.getDestresa());
        System.out.println("Constitució = " + p.getConstitucio());
        System.out.println("Intel·ligència = " + p.getInteligencia());
        System.out.println("Saviesa = " + p.getSaviesa());
        System.out.println("Carisma = " + p.getCarisma());
        System.out.println("Velocitat = " + p.getVelocitat());

        System.out.println("Salut = " + p.getSalut());
        System.out.println("Mana = " + p.getMana());
    }

    public void crearPersonatgeAleatori(ArrayList<Personatge> personatges) {

        // Creem un Array amb els possibles noms que poden tocar per als personatges
        // aleatoris
        String[] noms = { "Carles", "Cristian", "Isabel", "Jessica", "Blai", "Ruben", "Laies", "Martí", "Jordi" };
        // El mateix amb les possibles raçes
        String[] races = { "Humà", "Elf", "Orcs", "Nans" };

        // Li afegim a la varialbe "nomPropi" el nom aleatori
        String nomPropi = noms[(int) (Math.random() * noms.length)];
        // El mateix amb la raça
        String raça = races[(int) (Math.random() * races.length)];

        // Edat random també
        int edat = (int) (Math.random() * 60) + 18;

        // Totes les estadístiques comencen a 5
        int força = 5;
        int destresa = 5;
        int constitucio = 5;
        int inteligencia = 5;
        int saviesa = 5;
        int carisma = 5;
        int velocitat = 5;

        // Establim els punts per repartir en 25 i quan arribin a 0 el bucle acabarà
        int puntsRestants = 25;

        while (puntsRestants > 0) {

            int stat = (int) (Math.random() * 7); // 0-6

            switch (stat) {

                case 0:
                    if (força < 20) {
                        força++;
                        puntsRestants--;
                    }
                    break;

                case 1:
                    if (destresa < 20) {
                        destresa++;
                        puntsRestants--;
                    }
                    break;

                case 2:
                    if (constitucio < 20) {
                        constitucio++;
                        puntsRestants--;
                    }
                    break;

                case 3:
                    if (inteligencia < 20) {
                        inteligencia++;
                        puntsRestants--;
                    }
                    break;

                case 4:
                    if (saviesa < 20) {
                        saviesa++;
                        puntsRestants--;
                    }
                    break;

                case 5:
                    if (carisma < 20) {
                        carisma++;
                        puntsRestants--;
                    }
                    break;

                case 6:
                    if (velocitat < 20) {
                        velocitat++;
                        puntsRestants--;
                    }
                    break;
            }
        }

        int salut = constitucio * 50;
        int mana = inteligencia * 30;

        // Creem l'objecte personatge
        Personatge p = new Personatge(
                nomPropi, raça, edat,
                força, destresa, constitucio,
                inteligencia, saviesa, carisma,
                salut, mana, velocitat);
        // L'afegim a l'ArrayList
        personatges.add(p);

        System.out.println("Personatge aleatori creat!");
        System.out.println(nomPropi + " (" + raça + ")");
    }

    public void creacioArmes(ArrayList<Armes> armes) {

        // Creem i afegim manualment les armes diferents a l'array
        armes.add(new Armes("Espasa", true, (int) (Math.random() * 100) + 1));
        armes.add(new Armes("Destral", true, (int) (Math.random() * 100) + 1));
        armes.add(new Armes("Bastó", false, (int) (Math.random() * 100) + 1));
        armes.add(new Armes("Arc", true, (int) (Math.random() * 100) + 1));
    }

    public void metodeJoc(Scanner sc, ArrayList<Personatge> personatges, ArrayList<Armes> armes, Personatge jugador1,
            Personatge jugador2) {

        sc.nextLine();
        System.out.println("========= Comença el combat! ============");
        System.out.println("========= " + jugador1.getNomPropi() + " VS " + jugador2.getNomPropi() + " =========");

        // Creem dues variables per guardar qui es el primer i segon (primer ho deixem
        // en null perquè no ho sabem)
        Personatge primer = null;
        Personatge segon = null;

        // Com que la velocitat és l'atribut que he afegit nou, l'utilitzaré per saber
        // qui comença el combat. En aquest cas, tirare un random de l'1 al 100 i el
        // multiplicare per la velocitat de cada jugador. El nombre més alt d'aquesta
        // operació serà qui començi el combat. En cas d'empat, tirarem un altre nombre
        // aleatori (1 - 100) per desempatar (si el nombre =< 50 --> comença jugador1)
        // (si el nombre > 50 --> comença jugador2)

        // Aquí agafem la velocitat de cadascú i la multipliquem per un nombre random.
        double valor1 = jugador1.getVelocitat() * (Math.random() * 100 + 1);
        double valor2 = jugador2.getVelocitat() * (Math.random() * 100 + 1);

        // Mirem quin es més gran
        if (valor1 > valor2) {
            primer = jugador1;
            segon = jugador2;
        } else if (valor2 > valor1) {
            primer = jugador2;
            segon = jugador1;
        } else if (valor1 == valor2) {
            int empat = (int) (Math.random() * 100) + 1;
            if (empat <= 50) {
                primer = jugador1;
                segon = jugador2;
            } else if (empat > 50) {
                primer = jugador2;
                segon = jugador1;
            }
        }
        System.out.println("Gràcies al càlcul de la velocitat, comença el combat el jugador " + primer.getNomPropi());
        // Afegirem una variable la qual pugui fer que diferents accions (com equipar
        // una arma o consultar estadístiques) no passin de torn
        boolean canviTorn = false;

        // El bucle funciona mentres la vida dels jugadors no ha arribat a 0
        while (primer.getSalut() > 0 && segon.getSalut() > 0) {
            sc.nextLine();
            System.out.println("==== Jugador " + primer.getNomPropi() + " =============");
            System.out.println(primer.getSalut() + " PS");
            System.out.println(primer.getMana() + " Manà");
            System.out.println("========= Menú d'accions =========");
            System.out.println("1. Atacar");
            System.out.println("2. Equipar arma");
            System.out.println("3. Regenerar vida");
            System.out.println("4. Regenerar manà");
            System.out.println("5. Defensar-se");
            System.out.println("6. Consultar estadístiques");
            System.out.println("==================================");
            int menuaccions = sc.nextInt();

            switch (menuaccions) {

                case 1:
                    int dany = primer.atacar();

                    // A cada atac, comprovem si l'altre ho esquiva o no (si ho esquiva, el dany que
                    // realitzem es 0)
                    if (segon.esquivar()) {
                        System.out.println(segon.getNomPropi() + " ha esquivat l'atac!");
                        dany = 0;
                    }

                    // A cada atac, comprovem si l'altre ha seleccionat defensar-se (si ho ha fet,
                    // el dany es reudiex a la meitat)
                    else if (segon.isDefensant()) {
                        dany = dany / 2;
                        // Un cop reduit el dany, ho posem a false un altre cop
                        segon.setDefensant(false);
                        System.out.println(segon.getNomPropi() + " s'ha defensat!");
                    }
                    // Si no hi ha cap mecànica que modifiqui el dany, ataquem normal
                    segon.setSalut(segon.getSalut() - dany);

                    System.out.println(primer.getNomPropi() + " ha fet " + dany + " de dany!");
                    canviTorn = true;
                    break;
                case 2:
                    System.out.println("=== Inventari d'armes ===");
                    System.out.println("1. " + armes.get(0).getTipus());
                    System.out.println("2. " + armes.get(1).getTipus());
                    System.out.println("3. " + armes.get(2).getTipus());
                    System.out.println("4. " + armes.get(3).getTipus());
                    int menuInventariArmes = sc.nextInt();
                    switch (menuInventariArmes) {
                        case 1:
                            primer.setArmaEquipada(armes.get(0));
                            System.out.println("Espasa equipada!");
                            break;
                        case 2:
                            primer.setArmaEquipada(armes.get(1));
                            System.out.println("Destral equipada!");
                            break;
                        case 3:
                            if (primer.getInteligencia() < 10) {
                                System.out.println(
                                        "No et pots equipar el bastó, ja que tens menys de 10 d'intel·ligència");
                            } else {
                                primer.setArmaEquipada(armes.get(2));
                                System.out.println("Bastó equipat!");
                            }
                            break;
                        case 4:
                            primer.setArmaEquipada(armes.get(3));
                            System.out.println("Arc equipat!");
                            break;
                        default:
                            System.out.println("Error, torna-ho a intentar");
                    }
                    // Fem que equipar una arma no canvi el torn
                    canviTorn = false;
                    sc.nextLine();
                    break;
                case 3:
                    System.out.println("Regenerant vida...");
                    primer.regenerarVida();
                    canviTorn = true;
                    sc.nextLine();
                    break;
                case 4:
                    System.out.println("Regenerant manà...");
                    primer.regenerarMana();
                    canviTorn = true;
                    break;
                case 5:
                    // Si el jugador es defensa, l'atribut defensant passa a true.
                    // Al canviar de jugadors (el 1r passa a ser el 2n i al contrari) també es passa
                    // el valor modificat
                    // Quan rep un atac, si defensant és true el dany es redueix a la meitat.
                    // Després de rebre l'atac, defensant torna a false.
                    primer.setDefensant(true);
                    System.out.println(primer.getNomPropi() + " es prepara per defensar-se.");
                    canviTorn = true;
                    break;
                case 6:
                    mostrarEstadistiques(primer);
                    canviTorn = false;
                default:
                    System.out.println("Opció incorrecta");
                    canviTorn = false;
            }

            // canvi de torn intercanviant primer amb segon creant una variable temporal
            if (canviTorn) {
                Personatge temp = primer;
                primer = segon;
                segon = temp;
            }
        }
        if (primer.getSalut() <= 0) {

            // En cas de començar el torn i veure que la vida del jugador és <= 0, li donarà
            // la victòria a l'altre
            System.out.println("========= Ha guanyat el jugador " + segon.getNomPropi() + " =========");
        }
    }
}
