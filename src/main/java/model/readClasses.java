/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * 
 */
public class readClasses {
    private String name;
    private String cname;

    public readClasses(String name, String cname) {
        this.name = name;
        this.cname = cname;
    }

    public String getName() {
        return name;
    }

    public String getCname() {
        return cname;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    
    @Override
    public String toString(){
        return name+"\t"+cname;   
    }
    
}
