public class Juego {

    private tablero tablero;

    public Juego() {
        this.tablero = new tablero();
        this.lanzarAtaque(3, 2);
    }

    public void inicializarNaves() {
        // TODO
    }

    public void mostrarResultado(int resultado) {
        if (resultado == tablero.AGUA) {
            System.out.println("Agua");
        } else if (resultado == tablero.TOCADO) {
            System.out.println("Tocado");
        } else if (resultado == tablero.HUNDIDO) {
            System.out.println("Hundido");
        }
    }

    public void lanzarAtaque(int x, int y) {
        System.out.println("Atacando a " + x + ", " + y);

        int resultado = tablero.comprobarImpacto(x, y);
        mostrarResultado(resultado);
    }
}