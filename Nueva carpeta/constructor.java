public class constructor {
    private String Nlibro;
    private String Nautor;
    private int precio;
    private int n;
    public constructor(String Nlibro, String Nautor, int precio, int n) {
        this.Nlibro = Nlibro;
        this.Nautor = Nautor;
        this.precio = precio;
        this.n = n;
    }
    public String getNlibro() {
        return Nlibro;
    }
    public void setNlibro(String Nlibro) {
        this.Nlibro = Nlibro;
    }
    public String getNautor() {
        return Nautor;
    }
    public void setNautor(String Nautor) {
        this.Nautor = Nautor;
    }
    public int getPrecio() {
        return precio;
    }public void setPrecio(int precio) {
        this.precio = precio;
    }public int getN() {
        return n;
    }public void setN(int n) {
        this.n = n;
    }
}
