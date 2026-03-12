public class Armes {
    private String tipus;
    private boolean armaFisica;
    private int dany;

    // Constructor
    public Armes(String tipus, boolean armaFisica, int dany) {
        this.tipus = tipus;
        this.armaFisica = armaFisica;
        this.dany = dany;
    }

    // Getters
    public String getTipus() {
        return tipus;
    }

    public boolean isArmaFisica() {
        return armaFisica;
    }

    public int getDany() {
        return dany;
    }

    // Setters
    public void setTipus(String tipus) {
        this.tipus = tipus;
    }

    public void setArmaFisica(boolean armaFisica) {
        this.armaFisica = armaFisica;
    }

    public void setDany(int dany) {
        this.dany = dany;
    }
}