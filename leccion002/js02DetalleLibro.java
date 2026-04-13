public class js02DetalleLibro {
  

  public static void main(String[] args) {
    // Detalle de un libro
    String tituloLibro = "El señor de los anillos";
    int anioPublicacion = 1954;
    boolean libroDisponible = true;
    double precio = 500.50;
    // Imprimir el valor de las variables
    System.out.println("Título: " + tituloLibro);
    System.out.println("Año de publicación: " + anioPublicacion);
    System.out.println("Disponible: " + libroDisponible);
    System.out.println("Precio: " + precio);
    // Modificar el titulo de libro
    tituloLibro = "El señor de anillos";
    System.out.println("Titulo: " + tituloLibro);
  }
}
