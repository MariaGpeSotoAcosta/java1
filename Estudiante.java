public class Estudiante extends Persona {

    private double nota;

    public Estudiante(String nombre, int edad, double nota){
        super(nombre, edad);
        this.nota = nota;
    }

    public String obtenerEstado(){
        if(nota >= 6){
            return "Aprobado";
        }
        return "Reprobado";
    }

    public void mostrarInfo(){
        System.out.println(getNombre() + " - Nota: " + nota);
    }

    public void mostrarInfo(boolean mostrarEstado){
        if(mostrarEstado){
            System.out.println(getNombre() + " - Nota: " + nota + " - " + obtenerEstado());
        }else{
            mostrarInfo();
        }
    }
}
