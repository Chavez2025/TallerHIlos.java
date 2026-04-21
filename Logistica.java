// Hilo para el registro de paquetes
class HiloPaquete extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Registrando paquete #" + i);
        }
    }
}

// Hilo para el cálculo de costos
class HiloCosto extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Calculando costo #" + i);
        }
    }
}

public class Logistica {
    public static void main(String[] args) {
        // 1. Creamos las instancias de los hilos
        HiloPaquete registro = new HiloPaquete();
        HiloCosto calculo = new HiloCosto();

        // 2. Los iniciamos simultáneamente con .start()
        registro.start();
        calculo.start();
    } // Esta llave cierra el método main
} // Esta llave cierra la clase Logistica (ESTA ES LA QUE TE FALTA)