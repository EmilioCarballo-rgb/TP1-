import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Estudiante estudianteUno;
        Estudiante estudianteDos;
        Estudiante estudianteTres;
        Estudiante estudianteCuatro;
        Estudiante estudianteCinco;
        Estudiante estudianteSeis;
        //Estudiante[] listaEstudiantes = new Estudiante[6];

        estudianteUno = new Estudiante();
        estudianteDos = new Estudiante();
        estudianteTres = new Estudiante();
        estudianteCuatro = new Estudiante();
        estudianteCinco = new Estudiante();
        estudianteSeis = new Estudiante();

        estudianteCuatro.setNombre("Tomas");
        estudianteCuatro.setApellido("Baigorria");
        estudianteCuatro.setEdad(24);
        estudianteCuatro.setCarrera("Programacion");
        estudianteCuatro.setPromedio(8.5F);
        estudianteCuatro.setDocumento("43580690");

        estudianteCinco.setNombre("Bruno");
        estudianteCinco.setApellido("Alva");
        estudianteCinco.setEdad(20);
        estudianteCinco.setCarrera("Programacion");
        estudianteCinco.setPromedio(8.5F);
        estudianteCinco.setDocumento("46576432");

        estudianteSeis.setNombre("Lauti");
        estudianteSeis.setApellido("Kesler");
        estudianteSeis.setEdad(22);
        estudianteSeis.setCarrera("Programacion");
        estudianteSeis.setPromedio(8.5F);
        estudianteSeis.setDocumento("45782983");

        /*estudianteUno = new Estudiante("Franco", "Sibona", 24, "Programacion", 9.98F);
        estudianteDos = new Estudiante("Emilio", "Carballo", 24, "Programacion", 10);
        estudianteTres = new Estudiante("Pablin", "Sanabria", 30, "Ing Sistemas", 8.60F);*/

        /*listaEstudiantes = new Estudiante[6];
        listaEstudiantes[0] = estudianteUno;
        listaEstudiantes[1] = estudianteDos;
        listaEstudiantes[2] = estudianteTres;
        listaEstudiantes[3] = estudianteCuatro;
        listaEstudiantes[4] = estudianteCinco;
        listaEstudiantes[5] = estudianteSeis;*/

        Materia materiaUno;
        Materia materiaDos;
        Materia materiaTres;

        materiaUno = new Materia();
        materiaDos = new Materia();
        materiaTres = new Materia();

        Materia[] listaMaterias = new Materia[3];
        listaMaterias[0] = materiaUno;
        listaMaterias[1] = materiaDos;
        listaMaterias[2] = materiaTres;

        materiaUno.setNombre("Algebra");
        materiaUno.setCodigo(100);
        materiaUno.setCreditos(50);
        materiaUno.setCalificacion(8.5F);

        materiaDos.setNombre("Programacion");
        materiaDos.setCodigo(101);
        materiaDos.setCreditos(50);
        materiaDos.setCalificacion(9.5f);

        materiaTres.setNombre("Base de datos");
        materiaTres.setCodigo(102);
        materiaTres.setCreditos(50);
        materiaTres.setCalificacion(7.5f);

        estudianteCuatro.agregarMateria(materiaUno);
        estudianteCinco.agregarMateria(materiaDos);
        estudianteSeis.agregarMateria(materiaTres);
        estudianteUno.agregarMateria(materiaUno);
        estudianteDos.agregarMateria(materiaDos);
        estudianteTres.agregarMateria(materiaTres);

        Carrera carreraUno;
        Carrera carreraDos;
        Carrera carreraTres;

        carreraUno = new Carrera();
        carreraDos = new Carrera();
        carreraTres = new Carrera();

        Carrera[] listaCarrera = new Carrera[3];
        listaCarrera[0] = carreraUno;
        listaCarrera[1] = carreraDos;
        listaCarrera[2] = carreraTres;

        carreraUno.setNombre("Programador Universitario");
        carreraUno.setCodigoCarrera(69);

        carreraDos.setNombre("Ingenieria en Sistemas");
        carreraDos.setCodigoCarrera(65);

        carreraTres.setNombre("Diseño y comunicacion");
        carreraTres.setCodigoCarrera(4);

        Profesor profesorUno;
        Profesor profesorDos;

        profesorUno = new Profesor();
        profesorDos = new Profesor();

        profesorUno.setNombre("Walter");
        profesorUno.setApellido("Dominguez");
        profesorUno.setEdad(36);
        profesorUno.setEspecialidad("Programación");
        profesorUno.setAñosExperiencia(15);
        profesorUno.setDocumento("34567123");

        profesorDos.setNombre("Rodrigo");
        profesorDos.setApellido("Silva");
        profesorDos.setEdad(32);
        profesorDos.setEspecialidad("Programación");
        profesorDos.setAñosExperiencia(10);
        profesorDos.setDocumento("36784522");


        Personal personalUno;
        Personal personalDos;

        personalUno = new Personal();
        personalDos = new Personal();

        personalUno.setNombre("Ana");
        personalUno.setApellido("Gonzalez");
        personalUno.setEdad(28);
        personalUno.setDepartamento("Administración");
        personalUno.setPuesto("Secretaria");
        personalUno.setFechaIngreso("01/01/2020");
        personalUno.setDocumento("35827132");

        personalDos.setNombre("Luis");
        personalDos.setApellido("Martinez");
        personalDos.setEdad(30);
        personalDos.setDepartamento("Mantenimiento");
        personalDos.setPuesto("Técnico");
        personalDos.setFechaIngreso("15/03/2019");
        personalDos.setDocumento("35683921");

        

        Universidad universidad = new Universidad("Unvime", "Garcia Lorca 901");

        universidad.agregarMiembro(estudianteUno);
        universidad.agregarMiembro(estudianteDos);
        universidad.agregarMiembro(estudianteTres);
        universidad.agregarMiembro(estudianteCuatro);
        universidad.agregarMiembro(estudianteCinco);
        universidad.agregarMiembro(estudianteSeis);
        universidad.agregarMiembro(profesorUno);
        universidad.agregarMiembro(profesorDos);
        universidad.agregarMiembro(personalUno);
        universidad.agregarMiembro(personalDos);

        universidad.listarTodosLosMiembros();

        universidad.buscarPorRol("Profesor");


        

        /*for (int i = 0; i < 6; i++) {
            System.out.println(
                    "Nombre:" + listaEstudiantes[i].getNombre() + " Promedio: " + listaEstudiantes[i].getPromedio());
            System.out.println("Materias: ");
            for (Materia materia : listaEstudiantes[i].getMaterias()) {
                System.out.println(" -" + materia.getNombre());
            }
        }
        for (int i = 0; i < 6; i++) {
            if (listaEstudiantes[i].getCarrera().equals("Ing Sistemas")) {
                System.out.println("Ingenieria en Sistemas: " + listaEstudiantes[i].getNombre());
            } else if (listaEstudiantes[i].getCarrera().equals("Programacion")) {
                System.out.println("Programador Universitario: " + listaEstudiantes[i].getNombre());
            } else if (listaEstudiantes[i].getCarrera().equals("Diseño y Comunicacion")) {
                System.out.println("Diseño y Comunicación: " + listaEstudiantes[i].getNombre());
            } else
                System.out.println("No inscripto en ninguna carrera.");
        }
        System.out.println("Ingrese el nombre del alumno que desea encontrar: ");
        Scanner entrada = new Scanner(System.in);
        String userInput = entrada.nextLine();

        Estudiante encontrado = null;
        for (int i = 0; i < listaEstudiantes.length; i++) {
            if (listaEstudiantes[i].getNombre().compareToIgnoreCase(userInput) == 0) {
                encontrado = listaEstudiantes[i];
            }
        }
        if (encontrado != null) {
            System.out
                    .println("Los datos del estudiante son:" + encontrado.getNombre() + " " + encontrado.getApellido());
            System.out.println("Carrera: " + encontrado.getCarrera());
            System.out.println("Edad: " + encontrado.getEdad());
            System.out.println("Promedio: " + encontrado.getPromedio());
            
            for (int i = 0; i < encontrado.getMaterias().size(); i++) {
                Materia eMateria = encontrado.getMaterias().get(i);
                System.out.println(eMateria.getNombre());
            }
        } else {
            System.out.println("El estudiante no fue encontrado.");
        }*/
        
    }

}
