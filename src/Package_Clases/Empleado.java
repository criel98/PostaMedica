
package Package_Clases;

public class Empleado extends Persona {
  
    private int idEmpleado;
    private String turno; 
    private Usuario usuario;

    public Empleado(int idEmpleado, String turno, Usuario usuario, String nombre, String apellidoPaterno, String apellidoMaterno, String genero, String fechaNacimiento, String tipoDocumento, String numeroDocumento, int numeroTelefono) {
        super(nombre, apellidoPaterno, apellidoMaterno, genero, fechaNacimiento, tipoDocumento, numeroDocumento, numeroTelefono);
        this.idEmpleado = idEmpleado;
        this.turno = turno;
        this.usuario = usuario;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
    
  
 

 
    
    
    
}
