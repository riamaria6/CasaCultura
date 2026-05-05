package casacultura.models;

import jakarta.persistence.*;

@Entity
@Table(name = "spectacole")
public class Spectacol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titlu;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;

    @Column(name = "data_ora")
    private String dataOra;

    @Column(name = "locuri_disponibile")
    private int locuriDisponibile;

    public Spectacol() {
    }

    public Spectacol(Integer id, String titlu, Sala sala, String dataOra, int locuriDisponibile) {
        this.id = id;
        this.titlu = titlu;
        this.sala = sala;
        this.dataOra = dataOra;
        this.locuriDisponibile = locuriDisponibile;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitlu() { return titlu; }
    public void setTitlu(String titlu) { this.titlu = titlu; }

    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }

    public String getDataOra() { return dataOra; }
    public void setDataOra(String dataOra) { this.dataOra = dataOra; }

    public int getLocuriDisponibile() { return locuriDisponibile; }
    public void setLocuriDisponibile(int locuriDisponibile) { this.locuriDisponibile = locuriDisponibile; }
}
