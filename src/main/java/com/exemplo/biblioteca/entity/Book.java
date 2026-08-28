/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exemplo.biblioteca.entity;

/**
 *
 * @author jvicente
 */

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    public void setName(String name){
        this.name = name;
    }
    
    public String getName(){
        return(name);
    }
    
    public void setDescription(String description){
        this.description = description;
    }
    
    public String getDescription(){
        return(description);
    }
    
    public void setId(long id){
        this.id = id;
    }
    
    public long getId(){
        return(id);
    }
}

