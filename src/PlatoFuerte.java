public class PlatoFuerte extends Plato {

    public PlatoFuerte(String nombre, double precio_base) throws PrecioIncorrecto {
        super(nombre, precio_base);
    }


    @Override
    public double calcularPrecio() {
        return precio_base *1.20;
    }
}
