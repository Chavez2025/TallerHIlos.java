class HiloGenerador extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(">>> [Generador] Nuevo turno creado: T-" + i);
            try {
                Thread.sleep(800); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class HiloAtencion extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("--- [Caja] Atendiendo turno: T-" + i);
            try {
                Thread.sleep(1200); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class SistemaTurnos {
    public static void main(String[] args) {
        HiloGenerador generador = new HiloGenerador();
        HiloAtencion caja = new HiloAtencion();

        generador.start();
        caja.start();
    }
}