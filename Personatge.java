public class Personatge {
    private String nomPropi;
    private String raça;
    private int edat;
    private int força;
    private int destresa;
    private int constitucio;
    private int inteligencia;
    private int saviesa;
    private int carisma;
    private int salut;
    private int mana;
    private int velocitat;
    private Armes armaEquipada; // Guardem aquest valor per saber si porta o no una arma equipada
    private boolean defensant;

    // Constructor
    public Personatge(String nomPropi, String raça, int edat, int força, int destresa, int constitucio,
            int inteligencia, int saviesa, int carisma, int salut, int mana, int velocitat) {
        this.nomPropi = nomPropi;
        this.raça = raça;
        this.edat = edat;
        this.força = força;
        this.destresa = destresa;
        this.constitucio = constitucio;
        this.inteligencia = inteligencia;
        this.saviesa = saviesa;
        this.carisma = carisma;
        this.salut = salut;
        this.mana = mana;
        this.velocitat = velocitat;
    }

    // Getters
    public String getNomPropi() {
        return nomPropi;
    }

    public String getRaça() {
        return raça;
    }

    public int getEdat() {
        return edat;
    }

    public int getForça() {
        return força;
    }

    public int getDestresa() {
        return destresa;
    }

    public int getConstitucio() {
        return constitucio;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getSaviesa() {
        return saviesa;
    }

    public int getCarisma() {
        return carisma;
    }

    public int getSalut() {
        return salut;
    }

    public int getMana() {
        return mana;
    }

    public int getVelocitat() {
        return velocitat;
    }

    // Getter per poder calcular el dany d'una arma
    public int getDanyArma() {
        if (armaEquipada != null) {
            return armaEquipada.getDany(); // crida al getDany() de l’arma
        } else {
            return 0; // si no porta arma
        }
    }

    // Getter per saber l'arma que tens equipada
    public Armes getArmaEquipada() {
        return armaEquipada;
    }

    // Setters
    public void setNomPropi(String nomPropi) {
        this.nomPropi = nomPropi;
    }

    public void setRaça(String raça) {
        this.raça = raça;
    }

    public void setEdat(int edat) {
        this.edat = edat;
    }

    public void setForça(int força) {
        this.força = força;
    }

    public void setDestresa(int destresa) {
        this.destresa = destresa;
    }

    public void setConstitucio(int constitucio) {
        this.constitucio = constitucio;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public void setSaviesa(int saviesa) {
        this.saviesa = saviesa;
    }

    public void setCarisma(int carisma) {
        this.carisma = carisma;
    }

    public void setSalut(int salut) {
        this.salut = salut;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public void setVelocitat(int velocitat) {
        this.velocitat = velocitat;
    }

    public void setArmaEquipada(Armes armaEquipada) {
        this.armaEquipada = armaEquipada;
    }

    // Mètode per atacar
    public int atacar() {
        int danyRealitzat = 0;

        if (armaEquipada == null) {
            // No porta arma --> dany = força
            danyRealitzat = força;
        } else if (armaEquipada.isArmaFisica()) {
            // Porta arma física --> El random generat al iniciar la partida el dividim
            // entre 10 (per no ser molt bestia l'augment) i el sumem a la força
            danyRealitzat = (int) (força + (armaEquipada.getDany() / 10));
        } else {
            // Arma màgica --> El random geneerat al iniciar partida, el dividim entre 10 i
            // el multipliquem per l'intel·ligència
            danyRealitzat = (int) (inteligencia + (armaEquipada.getDany() / 10));
        }

        return danyRealitzat;
    }

    // Mètode per regenerar vida
    public void regenerarVida() {
        salut += constitucio * 3;
        int salutMax = constitucio * 50;
        if (salut > salutMax) {
            salut = salutMax;
            System.out.println("Ja tens la màxima salut permesa!");
        } else {
            System.out.println("Has conseguit recuperar vida fins a " + salut + " punts de salut");
        }
    }

    // Mètode per regenerar mana
    public void regenerarMana() {
        mana += inteligencia * 2;
        int manaMax = inteligencia * 30;
        if (mana > manaMax) {
            mana = manaMax;
            System.out.println("Ja tens el màxim manà permès!");
        } else {
            System.out.println("Has conseguit recuperar manà fins a " + mana + " de maná");

        }
    }

    // Mètode per esquivar
    public boolean esquivar() {
        double probEsquivar = (destresa - 5) * 3.33;
        int tirada = (int) (Math.random() * 100) + 1;
        if (probEsquivar >= tirada) {
            System.out.println("Has conseguit esquivar!");
            return true;
        } else {
            System.out.println("No has conseguit esquivar");
            return false;
        }
    }

    // Mètode per defensar-se
    public boolean isDefensant() {
        return defensant;
    }

    // Setter per defensar-se
    public void setDefensant(boolean defensant) {
        this.defensant = defensant;
    }
}
