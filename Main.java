import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> estudiantes = new ArrayList<>();
        ArrayList<Integer> edades = new ArrayList<>();
        ArrayList<Double> calificaciones = new ArrayList<>();

        HashMap<String, Double> mapaNotas = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        int num = 0;

        while (num != 5) {

            System.out.println("\n╔══════════════════════════════════╗");
            System.out.println("║     SISTEMA ESTUDIANTIL v1.0     ║");
            System.out.println("╠══════════════════════════════════╣");
            System.out.println("║  1. Registrar estudiantes        ║");
            System.out.println("║  2. Ver calificaciones           ║");
            System.out.println("║  3. Ver estadísticas             ║");
            System.out.println("║  4. Buscar estudiante            ║");
            System.out.println("║  5. Salir                        ║");
            System.out.println("╚══════════════════════════════════╝");

            num = scanner.nextInt();
            scanner.nextLine();

            switch (num) {

                case 1:
                    registrarEstudiante(estudiantes, edades, calificaciones, mapaNotas, scanner);
                    break;

                case 2:
                    verCalificaciones(estudiantes, edades, calificaciones);
                    break;

                case 3:
                    verEstadisticas(calificaciones);
                    break;

                case 4:
                    buscarEstudiante(mapaNotas, scanner);
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public static void registrarEstudiante(ArrayList<String> estudiantes, ArrayList<Integer> edades,ArrayList<Double> calificaciones,HashMap<String, Double> mapaNotas,Scanner scanner) {

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Edad: ");
        int edad = scanner.nextInt();


        System.out.print("Ingresa la nota del estudiante: ");
        double nota = scanner.nextDouble();

        if (nota >= 0.0 && nota <= 10.0) {
            calificaciones.add(nota);
            System.out.println("Calificación registrada.");
        } else {
            System.out.println("Error: la nota debe estar entre 0.0 y 10.0");
            return;
       }

        estudiantes.add(nombre);
        edades.add(edad);
        calificaciones.add(nota);

        mapaNotas.put(nombre, nota);

        EstudianteRegular est = new EstudianteRegular(nombre, edad, nota);
        System.out.println("Usando clase:");
        est.mostrarInfo(true);
    }

    public static void verCalificaciones(ArrayList<String> estudiantes, ArrayList<Integer> edades, ArrayList<Double> calificaciones){

        System.out.println("\nLista de estudiantes:");

        for(int i = 0; i < estudiantes.size(); i++){
            System.out.println(estudiantes.get(i) + " - Edad: " + edades.get(i) + " - Nota: " + calificaciones.get(i));
        }
    }

    public static void verEstadisticas(ArrayList<Double> calificaciones){

        double[] notas = new double[calificaciones.size()];

        for(int i=0;i<calificaciones.size();i++){
            notas[i] = calificaciones.get(i);
        }

        System.out.println("Promedio: " + calcularPromedio(notas));
        System.out.println("Nota más alta: " + notaMasAlta(notas));
        System.out.println("Nota más baja: " + notaMasBaja(notas));
        System.out.println("Aprobados: " + contarAprobados(notas));
    }

    public static void buscarEstudiante(HashMap<String, Double> mapaNotas, Scanner scanner){

        System.out.print("Nombre a buscar: ");
        String nombre = scanner.nextLine();

        if(mapaNotas.containsKey(nombre)){

            double nota = mapaNotas.get(nombre);

            System.out.println("Nota: " + nota);
            System.out.println("Estado: " + obtenerEstado(nota));

        }else{
            System.out.println("Estudiante no encontrado");
        }
    }


    public static double calcularPromedio(double[] notas){
        return sumarNotas(notas,0) / notas.length;
    }

    public static String obtenerEstado(double nota){
        if(nota >= 6){
            return "Aprobado";
        }
        return "Reprobado";
    }

    public static double notaMasAlta(double[] notas){

        double max = notas[0];

        for(double n : notas){
            if(n > max){
                max = n;
            }
        }

        return max;
    }

    public static double notaMasBaja(double[] notas){

        double min = notas[0];

        for(double n : notas){
            if(n < min){
                min = n;
            }
        }

        return min;
    }

    public static int contarAprobados(double[] notas){

        int cont = 0;

        for(double n : notas){
            if(n >= 6){
                cont++;
            }
        }

        return cont;
    }

    public static double sumarNotas(double[] notas, int i){

        if(i == notas.length){
            return 0;
        }

        return notas[i] + sumarNotas(notas, i+1);
    }
}