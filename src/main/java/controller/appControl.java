/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * 
 */
import model.*;
import java.util.ArrayList;
public class appControl {
    fileAccess fA;
    
    public appControl(){
        fA = new fileAccess();
    }
    
    public void addEmployee(String name, String speciality, String password){
        /* this method creates an employee that has name specialty and password, then saves the employee 
         with their toString to the file called "employees.txt" , using writeToFile method, in which we can 
         read from later on in ex: readEmployees method*/
        
        Employee e = new Employee(name,speciality,password);
        fA.writeToFile("employees", e.toString()+"\n");
    }
    
    public void addEquipment(String name, String availability){
        Equipment e = new Equipment(name,availability);
        fA.writeToFile("equipment", e.toString()+"\n");
    }
    
    public void addClient(String name, String id, String hasPT){
        Client c = new Client(name,id,hasPT);
        fA.writeToFile("clients", c.toString()+"\n");
    }
    
    public void addClasses(String name){
        //same as addemployee , works by taking in a class and creating a class object 
        //to be saved with its toString in the classes.txt file 
        Classes c = new Classes(name);
        fA.writeToFile("classes", c.toString()+"\n");
    }
    
    public void saveClasses(String name, String cname){
        readClasses c = new readClasses(name,cname);
        fA.writeToFile("readclasses", c.toString()+"\n");
    }
    
    public void removeEquipment(String name){
        /*removeEquipment method saves all the content of the eqipment.txt file in an array
        so as to use .remove to remove the item you want to be removed, now you have a 
        new array having this item missing because you removed it . Now , save this new array
        as the new equipment.txt file content by removing the content of the previous file 
        and saving the new array as the content of the new equipment.txt file */
        ArrayList<Equipment>allequipment=fA.readEquipment();
        
        for(int i=0;i<allequipment.size();i++){
            if(allequipment.get(i).getName().equalsIgnoreCase(name))
                allequipment.remove(i); 
        }
        
        fA.resetfile("equipment");
        for(int i=0;i<allequipment.size();i++){
            fA.writeToFile("equipment",allequipment.get(i).toString()+"\n");
        }
        
    }
    
    public void removeClass(String name){
        ArrayList<Classes>classes=fA.readClasses();
        
        for(int i=0;i<classes.size();i++){
            if(classes.get(i).getName().equalsIgnoreCase(name))
                classes.remove(i);
        }
        
        fA.resetfile("classes");
        for(int i=0;i<classes.size();i++){
            fA.writeToFile("classes",classes.get(i).toString()+"\n");
        }
        
    }
    
    public void removeClient(String id){
        ArrayList<Client>clients=fA.readClient();
        
        for(int i=0;i<clients.size();i++){
            if(clients.get(i).getId().equalsIgnoreCase(id))
                clients.remove(i);
        }
        
        fA.resetfile("clients");
        for(int i=0;i<clients.size();i++){
            fA.writeToFile("clients",clients.get(i).toString()+"\n");
        }
        
    }
    
    public ArrayList<Equipment> getAllEquipment(){
        ArrayList<Equipment>alle=fA.readEquipment();
        return alle;
    }
    
    public ArrayList<Classes> getAllClasses(){
        ArrayList<Classes>allc=fA.readClasses();
        return allc;
    }
    
    public ArrayList<Employee> getAllEmployees(){
        ArrayList<Employee>alle=fA.readEmployees();
        return alle;
    }
    
    public ArrayList<Client> getAllClients(){
        ArrayList<Client>allc=fA.readClient();
        return allc;
    }
    
    public ArrayList<readClasses> getRClasses(){
        ArrayList<readClasses>allc=fA.saveClasses();
        return allc;
    }
    
    public ArrayList<String> getEquipmentData(){
        //This method reads all equipments from equiment.txt, 
        //converts them into text, and returns them as one big string (each item on a new line)
        //yes they are already in text form in the eqipment.txt file but once you call them in the 
        //readEquipment they no longer become text , so the .toString() below converts them to text
        //so as to be displayed on the out box
        ArrayList<Equipment>alle=fA.readEquipment();
        ArrayList<String>alles= new ArrayList();
        for(int i=0 ; i<alle.size();i++){
            alles.add(alle.get(i).toString());
        }
        return alles;   
    }
    
    public String getAllClientsData(){
        //This method reads all clients from clients.txt, 
        //converts them into text, and returns them as one big string (each client on a new line)
        ArrayList<Client>allc=fA.readClient();
        String clientdata="";
        for(int i=0 ; i<allc.size();i++){
            clientdata+=allc.get(i).toString()+"\n";
        }
        return clientdata;   
    }
    
    public ArrayList<String> getAllClassesName(){
        ArrayList<Classes>allc=fA.readClasses();
        ArrayList<String>allcs= new ArrayList();
        for(int i=0 ; i<allc.size();i++){
            allcs.add(allc.get(i).getName());
        }
        return allcs;   
    }
    
    public ArrayList<String> getAllClientsName(){
        ArrayList<Client>allc=fA.readClient();
        ArrayList<String>allcs= new ArrayList();
        for(int i=0 ; i<allc.size();i++){
            allcs.add(allc.get(i).getName());
        }
        return allcs;   
    }
    
    
    public String printRegClasses(String classes){
        ArrayList<readClasses>rc = fA.saveClasses();
        String out="";
        for(int i=0 ; i<rc.size() ; i++){
            if(rc.get(i).getName().equalsIgnoreCase(classes))
                out+=rc.get(i).getCname()+"\n";   
        }
        return out; 
    }
       
}
