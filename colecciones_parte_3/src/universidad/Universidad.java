package universidad;

import java.util.ArrayList;

public class Universidad {
    private String nombre;
    private final ArrayList<Profesor> profesores = new ArrayList<>();
    private final ArrayList<Curso> cursos = new ArrayList<>();

    public Universidad(String nombre) { this.nombre = nombre; }

    public void agregarProfesor(Profesor p) { if (p != null) profesores.add(p); }
    public void agregarCurso(Curso c) { if (c != null) cursos.add(c); }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) if (p.getId().equals(id)) return p;
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) if (c.getCodigo().equals(codigo)) return c;
        return null;
    }

    public boolean asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso c = buscarCursoPorCodigo(codigoCurso);
        Profesor p = buscarProfesorPorId(idProfesor);
        if (c == null || p == null) return false;
        c.setProfesor(p);
        return true;
    }

    public void listarProfesores() {
        for (Profesor p : profesores) p.mostrarInfo();
    }

    public void listarCursos() {
        for (Curso c : cursos) c.mostrarInfo();
    }

    // Rompe la relacion con su profesor si la hubiera
    public boolean eliminarCurso(String codigo) {
        Curso c = buscarCursoPorCodigo(codigo);
        if (c == null) return false;
        c.setProfesor(null);
        return cursos.remove(c);
    }

    // Dejar profesor = null en todos los cursos que dictaba
    public boolean eliminarProfesor(String id) {
        Profesor p = buscarProfesorPorId(id);
        if (p == null) return false;
        for (Curso c : new ArrayList<>(p.getCursos())) {
            c.setProfesor(null);
        }
        return profesores.remove(p);
    }

    public void reporteCantidadCursosPorProfesor() {
        System.out.println("== Cantidad de cursos por profesor ==");
        for (Profesor p : profesores) {
            System.out.printf("%s: %d%n", p.getNombre(), p.getCursos().size());
        }
    }
}
