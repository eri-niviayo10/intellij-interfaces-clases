public class TransferenciaBancaria extends MetodoPago{
    // Comisión fija
    private static final double COMISION_FIJA = 5.0;

    public TransferenciaBancaria(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void realizarPago(double monto) {
        System.out.println("\n--- Pago por Transferencia Bancaria ---");

        double montoTotal = monto + COMISION_FIJA;

        if (saldoDisponible >= montoTotal) {
            saldoDisponible -= montoTotal;
            System.out.println("Pago de $" + String.format("%.2f", monto) + " + Comisión fija de $" + COMISION_FIJA + " procesado.");
        } else {
            System.out.println("Error: Saldo insuficiente. Se necesita $" + String.format("%.2f", montoTotal) + ".");
        }
        System.out.println("Saldo actual: $" + String.format("%.2f", saldoDisponible));
    }
}
