// Un paquete que llega al centro logistico
public class Paquete {

    // Atributos
    private int id;
    private String tipo;
    private long hora_llegada;
    private String tarea;
    private int tiempo_procesamiento;

    // Constructor
    public Paquete(int id, String tipo, long hora_llegada, String tarea, int tiempo_procesamiento) {
        this.id = id;
        this.tipo = tipo;
        this.hora_llegada = hora_llegada;
        this.tarea = tarea;
        this.tiempo_procesamiento = tiempo_procesamiento;
    }

    // Getters
    public int get_id() {
        return id;
    }

    public String get_tipo() {
        return tipo;
    }

    public long get_hora_llegada() {
        return hora_llegada;
    }

    public String get_tarea() {
        return tarea;
    }

    public int get_tiempo_procesamiento() {
        return tiempo_procesamiento;
    }

    // Setters (solo hacen falta los de la tarea, la pone el clasificador)
    public void set_tarea(String tarea) {
        this.tarea = tarea;
    }

    public void set_tiempo_procesamiento(int tiempo_procesamiento) {
        this.tiempo_procesamiento = tiempo_procesamiento;
    }

    @Override
    public String toString() {
        return "Paquete " + id + " (" + tipo + ")";
    }
}
