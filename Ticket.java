public class Ticket {
    private Producto [] productos;
    private double total;
    private double pago;
    private double cambio;

    public Ticket(Producto [] productos,double pago) {
        this.productos = productos;
        this.pago = pago;
        calcularTotal();
    }

    private void calcularTotal(){
        total = 0;
        for (int i = 0; i < productos.length; i++){
            total += productos[i].getPrecio();
        }
        cambio = pago - total;
    }

    public Producto[] getProductos() {
        return productos;
    }

    public double getTotal() {
        return total;
    }

    public double getPago() {
        return pago;
    }

    public double getCambio() {
        return cambio;
    }

    public void setProductos(Producto [] productos) {
        this.productos = productos;
        calcularTotal();
    }

    public void setDineroRecibido(double pago) {
        this.pago = pago;
        calcularTotal();
    }


    @Override 
    public String toString() {
        String detalleProductos = "";
        if (productos != null) {
            for (int i = 0; i < productos.length; i++) {
                if (productos[i] != null) {
                    detalleProductos += productos[i].toString() + "\n";
                }
            }
        }
        return "Datos del ticket: " + "\n" + detalleProductos + 
                "Total: " + total + "\n" +
                "Pago: " + pago + "\n" +
                "Cambio: " + cambio;
    }
}

    

