public class Main {
    public static void main(String[] args) {

        Perro perro;
        Gato gato;

        Mascota n1 = new Mascota("Perro",10);
        n1.mostrarInfo();
        n1.hacerSonido();

        Mascota n2 = new Mascota("Gato",5);
        n2.mostrarInfo();
        n2.hacerSonido();

        perro = new Perro(n1.nombre,n2.edad,"Labrador");
        perro.mostrarInfo();
        perro.hacerSonido();

        gato =  new Gato(n2.nombre, n2.edad,false);
        gato.mostrarInfo();
        gato.hacerSonido();


    }
}