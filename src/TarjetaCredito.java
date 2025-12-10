public class TarjetaCredito extends MetodoPago {
    // Constructor: Obligatorio llamar a super() para inicializar el saldo
    public TarjetaCredito(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void realizarPago(double monto) {
        System.out.println("\n--- Pago con Tarjeta de Crédito ---");

        // Verifica si hay suficiente saldo
        if (saldoDisponible >= monto) {
            saldoDisponible -= monto; // Resta el monto
            System.out.println("Pago de $" + String.format("%.2f", monto) + " procesado.");
        } else {
            // Imprime error si no hay saldo
            System.out.println("Error: Saldo insuficiente para pagar $" + String.format("%.2f", monto) + ".");
        }
        System.out.println("Saldo actual: $" + String.format("%.2f", saldoDisponible));
    }
}
