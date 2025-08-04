
import java.util.List;
import java.util.ArrayList;

abstract class Persona {
    protected String nombre;
    protected int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract void mostrarInformacion();
}

class Empleado extends Persona {
    private String puesto;

    public Empleado(String nombre, int edad, String puesto) {
        super(nombre, edad);
        this.puesto = puesto;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Empleado: " + nombre + " | Edad: " + edad + " | Puesto: " + puesto);
    }
}

class Docente extends Persona {
    private List<String> cursos;

    public Docente(String nombre, int edad) {
        super(nombre, edad);
        this.cursos = new ArrayList<>();
    }

    public void asignarCurso(String curso) {
        cursos.add(curso);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Docente: " + nombre + " | Cursos: " + cursos);
    }
}

class Alumno extends Persona {
    private String cui;
    private List<Nota> notas = new ArrayList<>();

    public Alumno(String nombre, int edad, String cui) {
        super(nombre, edad);
        this.cui = cui;
    }

    public void agregarNota(Nota nota) {
        notas.add(nota);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Alumno: " + nombre + " | CUI: " + cui);
        for (Nota n : notas) {
            n.mostrarNotas();
        }
    }
}

class Nota {
    private double primerTrimestre, segundoTrimestre, tercerTrimestre;

    public Nota(double p1, double p2, double p3) {
        this.primerTrimestre = p1;
        this.segundoTrimestre = p2;
        this.tercerTrimestre = p3;
    }

    public double notaFinal() {
        return (primerTrimestre + segundoTrimestre + tercerTrimestre) / 3;
    }

    public void mostrarNotas() {
        System.out.println("Notas: " + primerTrimestre + ", " + segundoTrimestre + ", " + tercerTrimestre
                + " | Final: " + notaFinal());
    }
}

class DireccionAdministrativa {
    private String director;

    public DireccionAdministrativa(String director) {
        this.director = director;
    }

    public void mostrar() {
        System.out.println("Dirección Administrativa - Director: " + director);
    }
}

class EstablecimientoEducativo {
    private String nombre;
    private String ubicacion;
    private DireccionAdministrativa direccion;
    private List<Empleado> empleados = new ArrayList<>();

    public EstablecimientoEducativo(String nombre, String ubicacion, DireccionAdministrativa direccion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.direccion = direccion;
    }

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }

    public void mostrarInfo() {
        System.out.println("Establecimiento: " + nombre + " | Ubicación: " + ubicacion);
        direccion.mostrar();
        System.out.println("Empleados:");
        for (Empleado e : empleados) {
            e.mostrarInformacion();
        }
    }
}

class Curso {
    private String nombre;
    private List<Alumno> alumnos = new ArrayList<>();
    private Laboratorio laboratorio;

    public Curso(String nombre) {
        this.nombre = nombre;
    }

    public void asignarLaboratorio(Laboratorio lab) {
        this.laboratorio = lab;
    }

    public void matricularAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }

    public void mostrarCurso() {
        System.out.println("Curso: " + nombre);
        if (laboratorio != null) {
            laboratorio.mostrarInfo();
        }
        System.out.println("Estudiantes matriculados:");
        for (Alumno a : alumnos) {
            a.mostrarInformacion();
        }
    }
}

class Laboratorio {
    private String clases;
    private String horario;

    public Laboratorio(String clases, String horario) {
        this.clases = clases;
        this.horario = horario;
    }

    public void mostrarInfo() {
        System.out.println("Laboratorio: " + clases + " | Horario: " + horario);
    }
}

public class Main {
    public static void main(String[] args) {
        DireccionAdministrativa dir = new DireccionAdministrativa("Ing. Pérez");
        EstablecimientoEducativo colegio = new EstablecimientoEducativo("MANUEL GALICH", "Boca del Monte", dir);

        Empleado emp1 = new Empleado("María López", 45, "Secretaria");
        colegio.agregarEmpleado(emp1);

        Docente profe = new Docente("Carlos Díaz", 40);
        profe.asignarCurso("Matemáticas");

        Alumno alumno1 = new Alumno("Juan Pérez", 16, "CUI1234");
        alumno1.agregarNota(new Nota(85, 90, 88));

        Curso cursoMat = new Curso("Matemáticas");
        cursoMat.matricularAlumno(alumno1);
        cursoMat.asignarLaboratorio(new Laboratorio("Computación", "Lunes 10am"));

        colegio.mostrarInfo();
        profe.mostrarInformacion();
        cursoMat.mostrarCurso();
    }
}
