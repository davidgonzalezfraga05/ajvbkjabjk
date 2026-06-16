package examefinalprog;

import java.util.ArrayList;

public class MainCursos {

    public static void main(String[] args) {
        ArrayList<Curso> cursos = new ArrayList<>();

        Curso c1 = new CursoVideo("CUR-V-2026-001", "Programacion Java", "Carlos Perez", 120, 30);
        Curso c2 = new CursoVideo("CUR-x-2026-002", "Desarrollo Web", "Ana Lopez", 95, 25);
        Curso c3 = new CursoVideo("CUR-V-2026-003", "Python para Data Science", "Javier Martin", 150, 40);
        Curso c4 = new CursoPractico("CUR-P-2026-001", "Bases de Datos", "Laura Gomez", 80, 20);
        Curso c5 = new CursoPractico("CUR-P-2026-002", "Programacion Orientada a Objetos", "Miguel Sanchez", 110, 35);
        Curso c6 = new CursoPractico("CUR-P-2026-003", "Java Avanzado", "Elena Ruiz", 90, 25);

        cursos.add(c1);
        cursos.add(c2);
        cursos.add(c3);
        cursos.add(c4);
        cursos.add(c5);
        cursos.add(c6);

        //llamo al método para ver todos los cursos del arraylist
        mostrarArray(cursos);

        //muestro todos los títulos con un for
        mostrarTitulos(cursos);

        //pruebo el método generarAlias con 2 cursos cualesquiera
        System.out.println("\nGENERANDO ALIAS-----------------------------------------------------------");
        System.out.println(c1.generarAlias());
        System.out.println(c5.generarAlias());

        //pruebo el método esPremium con otros 2 cursos
        System.out.println("\nCURSOS PREMIUM--------------------------------------------------------------");
        System.out.println("El curso " + c2.getTitulo() + " es premium? " + esPremium(c2));
        System.out.println("El curso " + c3.getTitulo() + " es premium? " + esPremium(c3));

        //EXPRESIÓNS REGULARES: VALIDAR TODOS LOS IDS DE LOS RECURSOS DEL REPOSITORIO 
        String regex = "^CUR-[VP]-20\\d{2}-\\d{3}$";
        System.out.println("\nEXPRESIONES REGULARES----------------------------------------------------------");
        System.out.println("el primer id es válido? " + c1.getCodigo().matches(regex));
        System.out.println("el segundo id es válido? " + c2.getCodigo().matches(regex));
        
        //BUSCAR CURSOS
        System.out.println("\nBUSCADOR DE CURSOS-----------------------------------------------------------\n");
        if(!buscarCurso(cursos, "java"))    System.out.println("No existen coincidencias");
    }

    static void mostrarArray(ArrayList cursos) {
        System.out.println("\nCONTENIDO DEL ARRAY-------------------------------------------------------------\n");
        System.out.println(cursos);
    }

    static void mostrarTitulos(ArrayList<Curso> cursos) {
        System.out.println("\nTÍTULOS----------------------------------------------------------------------------\n");
        for (Curso c : cursos) {
            System.out.println(c.getTitulo() + "\n");
        }
    }

    static boolean esPremium(Curso curso) {
        return curso.getPrecio() > 100;
    }

    static boolean buscarCurso(ArrayList<Curso> cursos, String palabra){
        boolean atopado = false;
        for (Curso c : cursos) {
            if (c.getTitulo().toUpperCase().contains(palabra.toUpperCase())){
                atopado = true;
                System.out.println(c.getTitulo());  
            } 
        }   
        return atopado;
    }
}
