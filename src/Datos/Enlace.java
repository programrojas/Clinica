package Datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class Enlace {
    Statement Consulta;
    String ruta= "C:\\Users\\home\\Desktop\\Clinica.db";
    String url= "jdbc:sqlite:"+ruta;
    Connection con;
    
    public Connection getConnection(){
        try{
            con = DriverManager.getConnection(url);
            Consulta = con.createStatement();
            System.out.println("Conexion exitosa");
            JOptionPane.showMessageDialog(null, "Conexion Exitosa");
        }catch (Exception e){
            System.out.println("Fallo la conexion"+ e.getMessage());
            JOptionPane.showMessageDialog(null, "Conexion No Exitosa");
        }
        return con;
    }
}
