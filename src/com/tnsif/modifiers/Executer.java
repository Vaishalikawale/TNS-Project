package com.tnsif.modifiers;

// ----------- Student Class -----------
class Student {

    private int sid;
    private String sname;
    private String address;
    private char gender;

    // Getters and Setters
    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public void display() {
        System.out.println(sid + " " + sname + " " + address + " " + gender);
    }
}

// ----------- Executer Class -----------
public class Executer {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setSid(1);
        s1.setSname("Gaaytri");
        s1.setAddress("Bangalore");
        s1.setGender('f');
        s1.display();

        Student s2 = new Student();
        s2.setSid(2);
        s2.setSname("Geetha");
        s2.setAddress("Mumbai");
        s2.setGender('f');
        s2.display();
    }
}