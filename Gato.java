public class Gato extends Mascota {

    private boolean esDelInterior;

    public Gato(String nombre,int edad,boolean esDelInterior) {
        super(nombre,edad);
        this.esDelInterior = esDelInterior;
    }
    @Override
    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("Meow!!");
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("EsDelinterior: "+esDelInterior);
    }
}
