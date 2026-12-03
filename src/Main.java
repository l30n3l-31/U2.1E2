public class Main {
    public static void main(String[] args) {
        PasarelaDePagos pasarela = new PasarelaDePagos();
        CarritoDeCompras carrito = new CarritoDeCompras(pasarela);
        Tarjeta tarjeta = new Tarjeta("4509-8812-3301-9004", "Leonel Arce");

        carrito.agregarProducto(45500.0);
        carrito.agregarProducto(18900.0);
        carrito.realizarCompra(tarjeta);
    }
}