public class Utilidades {
    
    public static void limpiarPantalla() {
        try {
            String sistemaOperativo = System.getProperty("os.name");
            
            if (sistemaOperativo.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    public static void pausar() {
        System.out.println("\nPresione Enter para continuar...");
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void limpiarYMostrarTitulo(String titulo) {
        limpiarPantalla();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  " + String.format("%-38s", titulo) + "║");
        System.out.println("╚════════════════════════════════════════╝");
    }
}

