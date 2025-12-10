public class Entrada extends Plato{
    public Entrada(String nombre, double precio_base) throws PrecioIncorrecto {
        super(nombre, precio_base);
    }
    @Override
    public double calcularPrecio() {
        return precio_base;
    }
}
