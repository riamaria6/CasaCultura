package casacultura.models;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nume;

    private String role; // ex: "DIRECTOR", "REGIZOR", "SPECTATOR"

    public User() {
    }

    public User(Integer id, String nume, String role) {
        this.id = id;
        this.nume = nume;
        this.role = role;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
