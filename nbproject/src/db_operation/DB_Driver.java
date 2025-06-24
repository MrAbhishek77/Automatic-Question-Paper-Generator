/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 *
 * @author 91797
 */
public class DB_Driver 
{
    public Statement getStatement()
    {
        Statement st=null;
        try
        {
            Class.forName("com.mysql.jdbc.Driver").newInstance();
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/itr_b_quep_gen","root","root");
       st=con.createStatement();
        }
        catch(Exception ex)
        {
        
        System.out.print("exception of class db_driver"+ex);
        }   
        return st;
    }
    
}
