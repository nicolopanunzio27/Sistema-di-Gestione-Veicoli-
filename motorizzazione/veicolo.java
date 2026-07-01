package motorizzazione;

class veicolo {
    private String marca;
    private String modello;
    private int anno;
    private int costo;
    private int id;

    public veicolo(String marca, String modello, int anno, int costo, int id) {
        this.marca = marca;
        this.modello = modello;
        this.anno = anno;
        this.costo = costo;
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public int getAnno() {
        return anno;
    }

    public double sconto(double percentuale) {
        costo = (int) (costo - (costo * percentuale / 100));
        return costo;
    }

    public int getCosto() {
        return costo;
    }

    public int getId() {
        return id;
    }

}
