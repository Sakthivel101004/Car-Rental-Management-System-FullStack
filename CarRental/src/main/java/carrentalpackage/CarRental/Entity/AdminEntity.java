package carrentalpackage.CarRental.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="Admintable")
public class AdminEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int serialno;
    @Column(name="adminid",nullable = false,unique=true)
    private String id;
    @Column(name="Adminrole",nullable=false)
    private String role;
    @Column(nullable=false)
    private String password;


    public AdminEntity(String id, String role, String password) {
        this.id = id;
        this.role = role;
        this.password = password;
    }

    public AdminEntity() {

    }

    public int getSerialno() {
        return serialno;
    }

    public void setSerialno(int serialno) {
        this.serialno = serialno;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
