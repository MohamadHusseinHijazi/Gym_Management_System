/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.*;
import java.util.ArrayList;
import model.*;

/**
 *
 *
 */
public class fileAccess {

    public void writeToFile(String filename, String str) { //this method lets you choose a file you want to save 
                                                           // whatever data you want to be saved in it
        try {
            FileWriter fw = new FileWriter(filename + ".txt", true);
            fw.write(str);
            fw.close();
        } catch (IOException ioe) {
        }
    }

    public ArrayList<Employee> readEmployees() {
        ArrayList<Employee> allemployees = new ArrayList(); //array to store the employees
        String line; //stores one line read from the file
        String einfo[]; //array that will hold split parts of a line
        try {
            FileInputStream fs = new FileInputStream("employees.txt"); // keep in mind that the employee file has 3 things for each 
                                                                           // employee in the format : name specialty password

            InputStreamReader ir = new InputStreamReader(fs);
            BufferedReader in = new BufferedReader(ir);
            while (in.ready()) {
                line = in.readLine();
                einfo = line.split("\t");
                Employee e = new Employee(einfo[0], einfo[1], einfo[2]);
                allemployees.add(e);
            }
            in.close();
        } catch (IOException ioe) {
        }
        return allemployees;
    }
    // sum up : 

    public ArrayList<Equipment> readEquipment() {
        ArrayList<Equipment> allequipment = new ArrayList();
        String line;
        String einfo[];
        try {
            FileInputStream fs = new FileInputStream("equipment.txt"); // keep in mind that the equipment file has 2 things for each 
                                                                           // equipment in the format : name availability
            InputStreamReader ir = new InputStreamReader(fs);
            BufferedReader in = new BufferedReader(ir);
            while (in.ready()) {
                line = in.readLine();
                einfo = line.split("\t");
                Equipment e = new Equipment(einfo[0], einfo[1]); // 0 for name , 1 for availability
                allequipment.add(e);
            }
            in.close();
        } catch (IOException ioe) {
        }
        return allequipment;
    }

    public ArrayList<Classes> readClasses() {
        ArrayList<Classes> allclasses = new ArrayList();
        String line;
        String cinfo[];
        try {
            FileInputStream fs = new FileInputStream("classes.txt");
            InputStreamReader ir = new InputStreamReader(fs);
            BufferedReader in = new BufferedReader(ir);
            while (in.ready()) {
                line = in.readLine();
                cinfo = line.split("\t");
                Classes c = new Classes(cinfo[0]);
                allclasses.add(c);
            }
            in.close();
        } catch (IOException ioe) {
        }
        return allclasses;
    }

    public ArrayList<Client> readClient() {
        ArrayList<Client> allclients = new ArrayList();
        String line;
        String cinfo[];
        try {
            FileInputStream fs = new FileInputStream("clients.txt");
            InputStreamReader ir = new InputStreamReader(fs);
            BufferedReader in = new BufferedReader(ir);
            while (in.ready()) {
                line = in.readLine();
                cinfo = line.split("\t");
                Client c = new Client(cinfo[0], cinfo[1], cinfo[2]);
                allclients.add(c);
            }
            in.close();
        } catch (IOException ioe) {
        }
        return allclients;
    }

    public ArrayList<readClasses> saveClasses() {
        ArrayList<readClasses> allclasses = new ArrayList();
        String line;
        String cinfo[];
        try {
            FileInputStream fs = new FileInputStream("readclasses.txt");
            InputStreamReader ir = new InputStreamReader(fs);
            BufferedReader in = new BufferedReader(ir);
            while (in.ready()) {
                line = in.readLine();
                cinfo = line.split("\t");
                readClasses rc = new readClasses(cinfo[0], cinfo[1]);
                allclasses.add(rc);
            }
            in.close();
        } catch (IOException ioe) {
        }
        return allclasses;
    }

    public void resetfile(String fileName) {
        try {
            FileWriter stdinf = new FileWriter(fileName + ".txt", false);
            stdinf.close();
        } catch (IOException ioe) {
        }
    }

}
