package casacultura.models;

// Clasa folosita pentru a primi datele la POST /api/spectacole
public class SpectacolRequest {

    private String titlu;
    private int salaId;
    private String dataOra;
    private String numeUtilizator;
    private Role rolUtilizator;

    public SpectacolRequest() { }

    public String getTitlu() { return titlu; }

    public void setTitlu(String titlu) { this.titlu = titlu; }

    public int getSalaId() {
        return salaId;
    }

    public void setSalaId(int salaId) {
        this.salaId = salaId;
    }

    public String getDataOra() {
        return dataOra;
    }

    public void setDataOra(String dataOra) {
        this.dataOra = dataOra;
    }

    public String getNumeUtilizator() {
        return numeUtilizator;
    }

    public void setNumeUtilizator(String numeUtilizator) {
        this.numeUtilizator = numeUtilizator;
    }

    public Role getRolUtilizator() {
        return rolUtilizator;
    }

    public void setRolUtilizator(Role rolUtilizator) {
        this.rolUtilizator = rolUtilizator;
    }
}
