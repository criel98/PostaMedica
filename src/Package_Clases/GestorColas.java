package Package_Clases;

import java.util.LinkedList;
import java.util.Queue;

public class GestorColas {

    // Patrón Singleton: Una única sala de espera para todo el sistema
    private static GestorColas instancia;

    // Las colas de espera
    private Queue<Paciente> colaTriaje;
    private Queue<Paciente> colaEmergencia;
    private Queue<Paciente> colaConsultorio;
    private int contadorTriaje;
    private int contadorConsultorio;
    private int contadorEmergencia;
    private GestorColas() {
        colaTriaje = new LinkedList<>();
        colaConsultorio = new LinkedList<>();
        colaEmergencia= new LinkedList<>();
        contadorTriaje = 1;
        contadorConsultorio = 1;
        contadorEmergencia=1;
    }

    public static GestorColas getInstancia() {
        if (instancia == null) {
            instancia = new GestorColas();
        }
        return instancia;
    }

    public java.util.Queue<Paciente> getColaTriaje() {
        return colaTriaje;
    }

    public Queue<Paciente> getColaConsultorio() {
        return colaConsultorio;
    }

    public Queue<Paciente> getColaEmergencia() {
        return colaEmergencia;
    }
    

    // --- MÉTODOS PARA TRIAJE ---
    public String encolarTriaje(Paciente p) {
        colaTriaje.add(p); // 1. Lo metemos a la cola del médico

        // 2. Generamos el ticket
        String ticket = String.format("TR-%03d", contadorTriaje);
        contadorTriaje++;

        System.out.println("DEBUG: Paciente " + p.getNombre() + " encolado en Triaje. Ticket: " + ticket);

        return ticket; // 3. Devolvemos el ticket para mostrarlo en pantalla
    }

    public Paciente llamarSiguienteTriaje() {
        return colaTriaje.poll(); // Saca al paciente de la cola y lo devuelve
    }

    // --- MÉTODOS PARA CONSULTORIO ---
    public String encolarConsultorio(Paciente p) {
        colaConsultorio.add(p); // 1. Lo metemos a la cola del médico

        // 2. Generamos el ticket
        String ticket = String.format("CN-%03d", contadorConsultorio);
        contadorConsultorio++;

        System.out.println("DEBUG: Paciente " + p.getNombre() + " encolado en Consultorio. Ticket: " + ticket);

        return ticket; // 3. Devolvemos el ticket
    }

    public Paciente llamarSiguienteConsultorio() {
        return colaConsultorio.poll();
    }

    // --- METODO PARA ENCOLAR DE EMERGENCIA 
    public String encolarConsultorioEmergencia(Paciente p) {

        colaEmergencia.add(p); // Lo coloca al inicio

        String ticket = String.format("EME-%03d", contadorEmergencia);
        contadorEmergencia++;

        return ticket;
    }

}
