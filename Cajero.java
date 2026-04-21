class HiloCajero extends Thread {
    private int cantidad;

    // Este es el constructor que recibe el parámetro N
    public HiloCajero(int n) {
        this.cantidad = n;
    }

    @Override
    public void run() {
        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Cajero procesando transacción #" + i);
            try {
                Thread.sleep(500); // Pausa de medio segundo para que sea realista
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Cajero {
    public static void main(String[] args) {
        // Aquí creas dos instancias diferentes de la misma clase HiloCajero
        // El número entre paréntesis es el parámetro 'N' que recibe cada hilo
        HiloCajero cajeroRapido = new HiloCajero(3); // Solo hará 3 transacciones
        HiloCajero cajeroLargo = new HiloCajero(6); // Hará 6 transacciones

        // Con .start() ambos hilos inician su ejecución simultáneamente
        cajeroRapido.start();
        cajeroLargo.start();
    }
}
    

