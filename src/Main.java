public class Main {
    public static void main(String[] args) {
        // 1. Crear instancias con diferentes saldos
        TarjetaCredito tarjeta = new TarjetaCredito(500.0);
        PayPal paypal = new PayPal(100.0);
        TransferenciaBancaria transferencia = new TransferenciaBancaria(250.0);

        // Uso de Polimorfismo: Array de tipo Clase Abstracta (MetodoPago)
        MetodoPago[] metodos = {tarjeta, paypal, transferencia};

        System.out.println("=================================================");
        System.out.println("         DEMOSTRACIÓN DE PAGOS");
        System.out.println("=================================================");

        // 2. Realizar pagos (Polimorfismo y Sobreescritura)
        for (MetodoPago mp : metodos) {

            double montoAPagar = 40.0;

            // Llama a realizarPago(). Java ejecuta la versión sobrescrita específica:
            // Tarjeta usa su verificación, PayPal usa su 2%, Transferencia usa $5.
            mp.realizarPago(montoAPagar);

            // Muestra el saldo después de cada operación
            // Ya incluido en los métodos realizarPago()
        }

        System.out.println("\n=================================================");
        System.out.println("        PRUEBA DE REEMBOLSO   ");
        System.out.println("=================================================");

        // 3. Reembolso (Lógica heredada e implementada en la Clase Abstracta)
        tarjeta.reembolsarPago(10.0);
        transferencia.reembolsarPago(50.0);

        System.out.println("Saldo de Tarjeta después de reembolso: $" + String.format("%.2f", tarjeta.getSaldoDisponible()));
        System.out.println("Saldo de Transferencia después de reembolso: $" + String.format("%.2f", transferencia.getSaldoDisponible()));

    }
    }
