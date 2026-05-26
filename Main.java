import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        List<Pelicula> catalogo = new ArrayList<>();
        Set<Pelicula> peliculasRegistradas = new HashSet<>();
        Set<Pelicula> peliculasPorNombre = new TreeSet<>();
        Map<String, List<Pelicula>> catalogoGenero = new HashMap<>();

        System.out.println("===== REGISTRO DE PELÍCULAS =====");

        System.out.print("Nombre: ");
        String titulo = teclado.nextLine();

        System.out.print("Director: ");
        String director = teclado.nextLine();

        System.out.print("Género: ");
        String genero = teclado.nextLine();

        System.out.print("Duración: ");
        int duracionMin = teclado.nextInt();

        System.out.print("Año: ");
        int anio = teclado.nextInt();

        System.out.print("Rating: ");
        double rating = teclado.nextDouble();
        teclado.nextLine();

        Pelicula ingreso = new Pelicula(
                titulo,
                director,
                genero,
                duracionMin,
                anio,
                rating
        );

        Pelicula ejemplo1 = new Pelicula(
                "Interstellar",
                "Christopher Nolan",
                "Ciencia Ficcion",
                169,
                2014,
                4.9
        );

        Pelicula ejemplo2 = new Pelicula(
                "Coco",
                "Lee Unkrich",
                "Animacion",
                105,
                2017,
                4.8
        );

        Pelicula ejemplo3 = new Pelicula(
                "Parasite",
                "Bong Joon-ho",
                "Suspenso",
                132,
                2019,
                4.7
        );

        catalogo.add(ingreso);
        catalogo.add(ejemplo1);
        catalogo.add(ejemplo2);
        catalogo.add(ejemplo3);

        peliculasRegistradas.addAll(catalogo);
        peliculasPorNombre.addAll(catalogo);

        for (Pelicula peli : peliculasRegistradas) {
            catalogoGenero.putIfAbsent(
                    peli.getGenero(),
                    new ArrayList<>()
            );

            catalogoGenero.get(
                    peli.getGenero()
            ).add(peli);
        }

        System.out.println("\n--- LISTA COMPLETA ---");
        for (Pelicula peli : catalogo) {
            System.out.println(peli);
        }

        System.out.println("\n--- HASHSET ---");
    }
}
