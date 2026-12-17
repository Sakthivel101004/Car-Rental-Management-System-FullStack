package carrentalpackage.CarRental.DTO;

import jakarta.persistence.Column;
import org.springframework.stereotype.Component;


public class AdminDTO {

    private int serialno;

    private String id;
    private String role;
    private String password;

    public AdminDTO(String id, String role, String password) {
        this.id = id;
        this.role = role;
        this.password = password;
    }

    public AdminDTO(int serialno, String id, String role, String password) {
        this.serialno = serialno;
        this.id = id;
        this.role = role;
        this.password = password;
    }

    public AdminDTO() {
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSerialno() {
        return serialno;
    }

    public void setSerialno(int serialno) {
        this.serialno = serialno;
    }
}
