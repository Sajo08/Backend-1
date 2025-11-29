public class Moto {

    private String marca;
    private String modelo;
    private int cilindraje;
    private double precio;

    
    public Moto(String marca, String modelo, int cilindraje, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.cilindraje = cilindraje;
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCilindraje() {
        return cilindraaje;
    }

    public double getPrecio() {
        return precio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Cilindraje: " + cilindraje + " cc");
        System.out.println("Precio: $" + precio);
    }
}
