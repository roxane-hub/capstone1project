package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        String db_url="jdbc:postgresql://localhost:5432/school";
        String userName="postgres";
        String password="Hakizimana@12";
        Connection conn = DriverManager.getConnection(db_url,userName ,password );


        Student s1 = new Student("cecile", "business");




        s1.insertStudent(conn);
        Student.deleteStudent(conn,1);
        Student.updateStudent(conn,2,"Daella sine","accounting");
Student.deleteStudent(conn,2);
Student.updateStudent(conn,3,"mariepascale","mathematics");
    }
}
