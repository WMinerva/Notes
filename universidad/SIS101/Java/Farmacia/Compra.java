package Farmacia;

public class Compra {
    private double totalCompra;

    public Compra(double compra) {
        this.totalCompra = compra;

    }

    public void realizarCompra(Producto prod, int cantidad) {
        if (cantidad > 0 && cantidad <= prod.getExistencia()) {

        }

    }
}
