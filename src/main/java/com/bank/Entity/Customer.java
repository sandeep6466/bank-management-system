
package com.bank.Entity;

import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Data // lomobok feature provides getters ,setters and to string.

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id//marks a field as the primary key of the entity
    @GeneratedValue(strategy = GenerationType.IDENTITY)// It tells the jpa hoe the primary key generated automatically by the data base
    private long id;

    private String name;
    private String mobilenumber;
    private String email;

    @JsonIgnore                  // hides password from tostring.
    private String password;

    @OneToMany(mappedBy = "customer")
    private List<Account> accounts = new ArrayList<>();

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
