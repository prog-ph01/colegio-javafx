package Controlador;

public class Estudiante {

    private String nombre;
    private String apellidos;
    private float n1, n2, notaFinal;

    public Estudiante() {
    }

    public Estudiante(String nombre, String apellidos, float n1, float n2, float notaFinal) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.n1 = n1;
        this.n2 = n2;
        this.notaFinal = notaFinal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public float getN1() {
        return n1;
    }

    public void setN1(float n1) {
        this.n1 = n1;
    }

    public float getN2() {
        return n2;
    }

    public void setN2(float n2) {
        this.n2 = n2;
    }

    public float getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(float notaFinal) {
        this.notaFinal = notaFinal;
    }

    public void mostrarEstudiante() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Apellidos: " + getApellidos());
        System.out.println("Primer Parcial: " + getN1());
        System.out.println("Segundo Parcial: " + getN2());
        System.out.println("Nota Final: " + getNotaFinal());
    }

    public void calcularFinal() {
        notaFinal = (n1 + n2) / 2;
    }
}
