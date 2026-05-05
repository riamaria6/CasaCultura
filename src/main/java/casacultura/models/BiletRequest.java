package casacultura.models;

// Clasa folosita pentru a primi datele la POST /api/bilete
public class BiletRequest {

    private int spectacolId;
    private String numeSpectator;
    private double pret;

    public BiletRequest() {
    }

    public int getSpectacolId() {
        return spectacolId;
    }

    public void setSpectacolId(int spectacolId) {
        this.spectacolId = spectacolId;
    }

    public String getNumeSpectator() {
        return numeSpectator;
    }

    public void setNumeSpectator(String numeSpectator) {
        this.numeSpectator = numeSpectator;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }
}
