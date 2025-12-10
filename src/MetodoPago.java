public abstract class MetodoPago implements Pago{
    // ATRIBUTO CORREGIDO: Usamos 'protected' para que las clases hijas puedan acceder a él.
    protected double saldoDisponible; //

    // CONSTRUCTOR CORREGIDO: Requiere un double y obliga a las Hijas a usar super(double)
    public MetodoPago(double saldoInicial) {
        this.saldoDisponible = saldoInicial;
    }

    // ----------------------------------------------------------------------
    // MÉTODO ABSTRACTO (Obligatorio para las Hijas)
    // ----------------------------------------------------------------------
    @Override
    public abstract void realizarPago(double monto); //

    // ----------------------------------------------------------------------
    // MÉTODO CONCRETO (Lógica Común)
    // ----------------------------------------------------------------------
    @Override
    public void reembolsarPago(double monto) {
        saldoDisponible += monto; // Aumentando el saldo
        System.out.println("Reembolso de $" + String.format("%.2f", monto) + " exitoso. Nuevo saldo: $" + String.format("%.2f", saldoDisponible));
    }

    public double getSaldoDisponible() {
        return saldoDisponible; //
    }
}
