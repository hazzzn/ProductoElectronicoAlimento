import java.time.LocalDate;

public class TestProducto {
    public static void main(String[] args) {
        // 1. Crear un producto electrónico válido
        Electronico portatil = new Electronico("Portátil Gaming", 1200.50, 3, 24);
        portatil.mostrarInformacion();

        System.out.println("--------------------------------------------------");

        // 2. Crear un alimento válido usando LocalDate.of()
        Alimento leche = new Alimento("Leche Entera", 1.15, 10, LocalDate.of(2026, 12, 31));
        leche.mostrarInformacion();

        System.out.println("--------------------------------------------------");

        // 3. Comprobar que un precio negativo se rechaza
        try {
            Producto productoInvalido = new Producto("Teclado roto", -25.0, 5);
            productoInvalido.mostrarInformacion();
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada correctamente: " + e.getMessage());
        }
    }
}
