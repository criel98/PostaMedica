/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Package_Clases;

public class TecnicoEnfermera extends Empleado {

    private int idEnfermera;

    public TecnicoEnfermera(int idEnfermera, int idEmpleado, String turno, Usuario usuario, String nombre, String apellidoPaterno, String apellidoMaterno, String genero, String fechaNacimiento, String tipoDocumento, String numeroDocumento, int numeroTelefono) {
        super(idEmpleado, turno, usuario, nombre, apellidoPaterno, apellidoMaterno, genero, fechaNacimiento, tipoDocumento, numeroDocumento, numeroTelefono);
        this.idEnfermera = idEnfermera;
    }

  
   



}
