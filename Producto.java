public class Producto {
    private String nombre;
    private String departamento;
    private double precio;

    public Producto(String nombre, Departamento departamento, int indiceDepartamento, double precio) {
        setNombre(nombre);
        setDepartamento(departamento, indiceDepartamento);
        setPrecio(precio);
    }     
    
    public String validarNombre(String nombre) {
        if (nombre == null || nombre.equals("") || nombre == (" ")) {
            return "Producto desconocido";
        }
        return nombre;
    }

    public double validarPrecio(double precio) {
        if (precio <= 0) {
            return 100;
        }
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarNombre(nombre);
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento, int indiceDepartamento) {
        if (departamento == null) {
            this.departamento = "Departamento desconocido";
        } else {
            this.departamento = departamento.obtenerDepartamento(indiceDepartamento);
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = validarPrecio(precio);
    }
    
    @Override 
    public String toString() {
        String cadena = "Producto: " + "\n"
                        + "Nombre: " + this.nombre + "\n"
                        + "Departamento: " + this.departamento + "\n"
                        + "Precio: " + this.precio;
        return cadena;
    }
}
