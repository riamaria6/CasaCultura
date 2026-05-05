package casacultura.models;

import jakarta.persistence.*;

@Entity
@Table(name = "sali")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nume;

    private int locuri;

    private boolean ocupata;

    private String tip; // ex: "SALA_MARE"

    public Sala() {
    }

    public Sala(Integer id, String nume, int locuri, boolean ocupata, String tip) {
        this.id = id;
        this.nume = nume;
        this.locuri = locuri;
        this.ocupata = ocupata;
        this.tip = tip;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }

    public int getLocuri() { return locuri; }
    public void setLocuri(int locuri) { this.locuri = locuri; }

    public boolean isOcupata() { return ocupata; }
    public void setOcupata(boolean ocupata) { this.ocupata = ocupata; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }
}
