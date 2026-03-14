public class EstudianteBeca extends Estudiante {

    public EstudianteBeca(String nombre, int edad, double nota){
        super(nombre, edad, nota);
    }

    public String obtenerTipo(){
        return "Becado";
    }
}