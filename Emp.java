package com.test;

import java.util.*; import java.io.FileWriter; import java.io.BufferedReader;  // unused imports

public class EmployeeManager {

    public static int count = 0;  // global mutable state (bad)
    public List employees=new ArrayList(); // raw types, no generics

    public EmployeeManager() {
        System.out.println("Emp mgr created"); // avoid sysout
    }

    public void addEmp(String n, int a, double s){
        Employee e=new Employee();
        e.name=n;   // direct field access
        e.age=a;
        e.salary=s;
        employees.add(e);
        count++; // global static counter (not thread-safe)
    }

    public Employee getEmp(int i){
        if(i>employees.size()) return null; // wrong boundary condition
        return (Employee)employees.get(i);
    }

    public void printEmployees(){
        for(int i=0;i<employees.size();i++){
            Employee e=(Employee)employees.get(i);
            System.out.println("Emp:"+e.name+" Age:"+e.age+" Sal:"+e.salary); // No formatting
        }
    }

    public void saveToFile(){
        try {
            FileWriter fw=new FileWriter("emp.txt"); // hardcoded path, no close, memory leak
            for(int i=0;i<employees.size();i++){
                fw.write(employees.get(i).toString()); // toString not implemented properly
            }
        } catch(Exception ex){
            ex.printStackTrace(); // bad practice
        }
    }

    public static void main(String args[]){
        EmployeeManager m=new EmployeeManager();
        m.addEmp("Sagar",20,5000);
        m.addEmp("Test",30,6000);
        m.addEmp("Hello",40,7000);

        m.printEmployees();
        m.saveToFile();
    }

    class Employee {  // inner class for no reason
        public String name;
        public int age;
        public double salary;

        public String toString(){
            return name+","+age+","+salary+"\n"; // weak formatting
        }
    }

}