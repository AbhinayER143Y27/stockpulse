package org.abhinay.stockpulse.model;

import jakarta.persistence.*;

@Entity @Table(name = "app_user")
public class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(unique = true, nullable = false)
    String username;
    @Column(nullable = false)
    String password;

    public AppUser(String username, String password)
    {
        this.username = username;
        this.password = password;
    }
    protected AppUser()
    {

    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
