package Datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Datos.Doctor;
import java.util.List;
import java.util.ArrayList;

public class DoctorDAO {
  
PreparedStatement ps;
ResultSet rs;
Connection con;
Enlace conectar= new Enlace();
Doctor doc= new Doctor();
    
   public List Listar(){
   List<Doctor> datos= new ArrayList<>();
   try{
       con=conectar.getConnection();
       ps= con.prepareStatement("select * from Doctor");
       rs= ps.executeQuery();
       while (rs.next()){
           Doctor doc = new Doctor();
           doc.setId_doctor(rs.getInt(1));
           doc.setNombre(rs.getString(2));
           doc.setApellido(rs.getString(3));
           doc.setEspecialidad(rs.getString(4));
           datos.add(doc);
       }
   }catch (Exception e){
       
   }
   
   
   return datos;
}
   
   public int agregar(Doctor doc){
       int r=0;
       String sql="insert into Doctor (nombre,apellido,especialidad)values (?,?,?)";
       try{
           con= conectar.getConnection();
           ps= con.prepareStatement(sql);
           ps.setString(1, doc.getNombre());
           ps.setString(2, doc.getApellido());
           ps.setString(3, doc.getEspecialidad());
           r=ps.executeUpdate();
           System.out.println("Filas afectadas: " + r);
           if(r==1){
               return 1;
           }
           else{
               return 0;
           }
       }catch (Exception e){
           e.printStackTrace();
       }
       return r;
   }
   
   public boolean delete(int id_doctor){
    String sql = "DELETE FROM Doctor WHERE id_doctor = ?";

    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id_doctor);
        return ps.executeUpdate() == 1; 
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
}
