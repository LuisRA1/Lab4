public class Mascota {
    protected String nombre;
    protected int edad;

    public Mascota(String nombra, int edad) {
        this.nombre = nombra;
        this.edad = edad;
    }
    public void hacerSonido(){
        System.out.println("Hacer sonido: ... ");
    }
    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre + "\nEdad: " + edad);
    }
}
