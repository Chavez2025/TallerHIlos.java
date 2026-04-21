// Esta clase define qué hará el hilo (Tarea del taller)
class MiPrimerHilo extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            // Imprime el mensaje solicitado y el nombre del hilo 
            System.out.println("El sistema está activo - " + getName());
        }
    }
}

// Esta es la clase principal que ejecuta todo 
public class HolaHilo {
    public static void main(String[] args) {
        // 1. Creamos el objeto del hilo
        MiPrimerHilo hilo1 = new MiPrimerHilo();
        
        // 2. Le asignamos un nombre (opcional para este punto)
        hilo1.setName("Hilo-Principal");
        
        // 3. Lo iniciamos con .start()
        hilo1.start(); 
    }
}