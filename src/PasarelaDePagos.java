public class PasarelaDePagos {
    public boolean procesarPago(double monto, Tarjeta tarjeta) {
        if (tarjeta == null || monto <= 0) {
            return false;
        }
        System.out.println("[PasarelaDePagos] Autorizando $" + monto + " para " + tarjeta.getTitular()
                + " (Tarjeta: " + tarjeta.getNumero() + ")");
        return true;
    }
}