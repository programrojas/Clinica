package Datos;



public class Paciente {
    
    private int id_paciente;
    private String nombre;
    private int edad;
    private int id_doctor;

    public Paciente(){
        
    }
    
    public Paciente(int id_paciente, String nombre, int edad, int id_doctor) {
        this.id_paciente = id_paciente;
        this.nombre = nombre;
        this.edad = edad;
        this.id_doctor = id_doctor;
    }

    public int getId_paciente() {
        return id_paciente;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getId_doctor() {
        return id_doctor;
    }

    public void setId_paciente(int id_paciente) {
        this.id_paciente = id_paciente;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setId_doctor(int id_doctor) {
        this.id_doctor = id_doctor;
    }
    
    
    
}
