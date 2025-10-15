/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package universidad;

public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor; // puede ser null

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }

    // Mantener sincronizados ambos lados siempre
    public void setProfesor(Profesor p) {
        if (this.profesor == p) return;

        // quitar del profesor anterior
        if (this.profesor != null) {
            Profesor anterior = this.profesor;
            this.profesor = null;      // cortar lazo para evitar recursion
            anterior._removeCursoSoloLista(this);
        }

        // asignar nuevo
        this.profesor = p;
        if (p != null) p._addCursoSoloLista(this);
    }

    public void mostrarInfo() {
        String nomProf = (profesor == null ? "(sin profesor)" : profesor.getNombre());
        System.out.printf("Curso[%s] %s - Profesor: %s%n", codigo, nombre, nomProf);
    }
}
