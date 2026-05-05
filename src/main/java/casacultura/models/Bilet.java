package casacultura.models;

import jakarta.persistence.*;

@Entity
@Table(name = "bilete")
public class Bilet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "spectacol_id")
    private Spectacol spectacol;

    @Column(name = "nume_spectator")
    private String numeSpectator;

    private double pret;

    public Bilet() {
    }

    public Bilet(Integer id, Spectacol spectacol, String numeSpectator, double pret) {
        this.id = id;
        this.spectacol = spectacol;
        this.numeSpectator = numeSpectator;
        this.pret = pret;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Spectacol getSpectacol() { return spectacol; }
    public void setSpectacol(Spectacol spectacol) { this.spectacol = spectacol; }

    public String getNumeSpectator() { return numeSpectator; }
    public void setNumeSpectator(String numeSpectator) { this.numeSpectator = numeSpectator; }

    public double getPret() { return pret; }
    public void setPret(double pret) { this.pret = pret; }
}
