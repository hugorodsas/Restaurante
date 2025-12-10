public class Postre extends Plato{
    public Postre(String nombre, double precio_base) throws PrecioIncorrecto {
        super(nombre, precio_base);
    }


    @Override
    public double calcularPrecio(){
        return precio_base;
    }
    public double calcularPrecio(double descuento) {
        return precio_base*((double) descuento /100);
    }
}
