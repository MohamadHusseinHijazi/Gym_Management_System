/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 *
 */
public class Client {

    private String name;
    private String id;
    private String hasPT;

    public Client(String name, String id, String hasPT) {
        this.name = name;
        this.id = id;
        this.hasPT = hasPT;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getHasPT() {
        return hasPT;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setHasPT(String hasPT) {
        this.hasPT = hasPT;
    }

    @Override
    public String toString() {
        return name + "\t" + id + "\t" + "Personal Trainer: " + hasPT;
    }
}
