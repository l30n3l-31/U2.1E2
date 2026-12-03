import java.util.ArrayList;
import java.util.List;

public class CarritoDeCompras {
    private List<Double> preciosProductos;
    private PasarelaDePagos pasarela;

    public CarritoDeCompras(PasarelaDePagos pasarela) {
        this.preciosProductos = new ArrayList<>();
        this.pasarela = pasarela;
    }

    public void agregarProducto(double precio) {
        if (precio > 0) {
            preciosProductos.add(precio);
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (double precio : preciosProductos) {
            total += precio;
        }
        return total;
    }

    public boolean realizarCompra(Tarjeta tarjeta) {
        double total = calcularTotal();
        System.out.println("[CarritoDeCompras] Solicitando cobro por $" + total);
        boolean aprobado = pasarela.procesarPago(total, tarjeta);
        if (aprobado) {
            System.out.println("[CarritoDeCompras] Compra confirmada.");
        } else {
            System.out.println("[CarritoDeCompras] Pago rechazado.");
        }
        return aprobado;
    }
}