/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package universidad;

/**
 *
 * @author andres.piuzzi
 */
public class Root {
    
    public static void main(String[] args) {
            Universidad u = new Universidad("UTN");

            // 1) Crear al menos 3 profesores y 5 cursos
            Profesor pr1 = new Profesor("PR01","Ana Diaz","Bases de Datos");
            Profesor pr2 = new Profesor("PR02","Luis Perez","Programacion");
            Profesor pr3 = new Profesor("PR03","Maria Gomez","Estadistica");

            Curso cu1 = new Curso("C001","Programacion I");
            Curso cu2 = new Curso("C002","Programacion II");
            Curso cu3 = new Curso("C003","Bases de Datos I");
            Curso cu4 = new Curso("C004","Probabilidad y Estadistica");
            Curso cu5 = new Curso("C005","Arquitectura de Computadoras");

            // 2) Agregar profesores y cursos a la universidad
            u.agregarProfesor(pr1);
            u.agregarProfesor(pr2);
            u.agregarProfesor(pr3);

            u.agregarCurso(cu1);
            u.agregarCurso(cu2);
            u.agregarCurso(cu3);
            u.agregarCurso(cu4);
            u.agregarCurso(cu5);

            // 3) Asignar profesores a cursos
            u.asignarProfesorACurso("C001","PR02");
            u.asignarProfesorACurso("C002","PR02");
            u.asignarProfesorACurso("C003","PR01");
            u.asignarProfesorACurso("C004","PR03");

            // 4) Listar cursos con su profesor y profesores con sus cursos
            System.out.println("== Cursos ==");
            u.listarCursos();
            System.out.println("\n== Profesores ==");
            u.listarProfesores();
            pr1.listarCursos();
            pr2.listarCursos();
            pr3.listarCursos();

//            // 5) Cambiar el profesor de un curso (C002 -> PR01) y verificar sincronizacion
//            System.out.println("\n== Cambiar profesor de C002 a PR01 ==");
//            u.asignarProfesorACurso("C002","PR01");
//            u.listarCursos();
//            pr1.listarCursos();
//            pr2.listarCursos();
//
//            // 6) Remover un curso y confirmar que ya no aparece en la lista del profesor
//            System.out.println("\n== Eliminar C003 ==");
//            u.eliminarCurso("C003");
//            u.listarCursos();
//            pr1.listarCursos(); // no debe contener C003
//
//            // 7) Remover un profesor y dejar profesor = null en sus cursos
//            System.out.println("\n== Eliminar PR03 ==");
//            u.eliminarProfesor("PR03");
//            u.listarCursos(); // C004 debe quedar con profesor null
//
//            // 8) Reporte: cantidad de cursos por profesor
//            System.out.println();
//            u.reporteCantidadCursosPorProfesor();
    }
    
}
