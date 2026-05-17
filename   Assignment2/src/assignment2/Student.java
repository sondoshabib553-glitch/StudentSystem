/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assignment2;

import java.io.Serializable;

 import java.io.Serializable;

public class Student implements Serializable {

    private int id;
    private String name;
    private float gpa;
    private int level;

    
    public Student(int id, String name, float gpa, int level) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.level = level;
    }
 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

 
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

 
    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

 
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

  
}