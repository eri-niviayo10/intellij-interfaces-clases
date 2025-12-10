public class PayPal extends MetodoPago{
    public PayPal(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void realizarPago(double monto) {
        System.out.println("\n--- Pago con PayPal ---");

        // Comisión del 2%
        double comision = monto * 0.02;
        double montoTotal = monto + comision;

        if (saldoDisponible >= montoTotal) {
            saldoDisponible -= montoTotal;
            System.out.println("Pago de $" + String.format("%.2f", monto) + " + Comisión (2%) de $" + String.format("%.2f", comision) + " procesado.");
        } else {
            System.out.println("Error: Saldo insuficiente. Se necesita $" + String.format("%.2f", montoTotal) + ".");
        }
        System.out.println("Saldo actual: $" + String.format("%.2f", saldoDisponible));
    }
}
