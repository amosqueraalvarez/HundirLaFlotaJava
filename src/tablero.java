public class tablero {
    public static final int AGUA = 0;
    public static final int TOCADO = 1;
    public static final int HUNDIDO = 2;

    private int[][] cuadricula;
    private int tamano;

    public tablero(int tamano) {
        this.tamano = tamano;
        this.cuadricula = new int[tamano][tamano];
    }

    public tablero() {
        this(10);
    }

    public void colocarNave(Nave nave, int x, int y, String orientacion) {
        // TODO
    }

    public int comprobarImpacto(int x, int y) {
        System.out.println("[LOG] estoy en tablero comprobando impacto");
        return AGUA;
    }
}