public abstract class Plato {
    protected String nombre;
    protected double precio_base;

    public Plato(String nombre, double precio_base) throws PrecioIncorrecto {
        if (precio_base <= 0) {
            throw new PrecioIncorrecto("El precio de base debe ser mayor que 0!");
        }
        this.nombre = nombre;
        this.precio_base = precio_base;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio_base() {
        return precio_base;
    }

    public void setPrecio_base(double precio_base) throws PrecioIncorrecto {
        if (precio_base <= 0) {
            throw new PrecioIncorrecto("Precio incorrecto");
        }else  {
            this.precio_base = precio_base;
        }
    }

    abstract public double calcularPrecio();
}
