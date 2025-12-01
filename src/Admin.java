/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Martha Thalia
 */
// File: com/sewamobil/model/Admin.java

public class Admin {
    private int id_admin;
    private String username;
    private String password;
    
    public Admin(int id, String username, String password) {
        this.id_admin = id;
        this.username = username;
        this.password = password;
    }

    // --- Getter ---
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    
    // --- Method Login ---
    public boolean login(String inputUsername, String inputPassword) {
        return this.username.equals(inputUsername) && this.password.equals(inputPassword);
    }
}
