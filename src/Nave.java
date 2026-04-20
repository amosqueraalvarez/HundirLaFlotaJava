public class Nave {
    private String nombre;
    private int vida;
    private boolean hundido;

    public Nave(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
        this.hundido = false;
    }

    public void recibirDisparo() {
        this.vida--;

        if (this.vida <= 0) {
            this.hundido = true;
            System.out.println("¡El " + this.nombre + " ha sido hundido!");
        } else {
            System.out.println("¡El " + this.nombre + " ha sido tocado! Vida restante: " + this.vida);
        }
    }
}