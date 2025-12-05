package com.akash.banking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "accounts") // creating the table in db with name accounts
@Entity
public class Account {

    @Id // making primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto incrementation of primary key for every new entry in table
    private Long id;

    @Column(name = "account_holder_name")
    private String accountHolderName;

    private double balance;
}
