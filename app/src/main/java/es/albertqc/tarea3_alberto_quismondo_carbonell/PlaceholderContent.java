package es.albertqc.tarea3_alberto_quismondo_carbonell;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ES UNA CLASE DE AYUDA QUE NOS PERMITE VER LA LISTA DE BICICLETAS SIN DATOS NI NADA
 */

/**
 * Helper class for providing sample content for user interfaces created by
 * Android template wizards.
 * <p>
 * TODO: Replace all uses of this class before publishing your app.
 */

/** Esta clase se utiliza para crear una lista de elementos de ejemplo (elementos de marcador de posición).
 * Los elementos se almacenan en una lista estática ( ITEMS) y un mapa estático ( ITEM_MAP),
 * donde cada elemento tiene un ID único.
 *  ARTÍCULOS : Lista de elementos de ejemplo.
 * ITEM_MAP : Mapa de elementos de ejemplo, indexados por su ID.
 * COUNT : Número de elementos a generar.
 *  Se crea un conjunto de elementos con detalles de ejemplo, y se agrega cada uno a la lista
 * y el mapa estático.
  */

public class PlaceholderContent {

    // Lista de elementos placeholder
    public static final List<PlaceholderItem> ITEMS = new ArrayList<PlaceholderItem>();

    /**
     *  Mapa de elementos placeholder por ID
     */
    public static final Map<String, PlaceholderItem> ITEM_MAP = new HashMap<String, PlaceholderItem>();

    // Número de elementos que se van a crear
    private static final int COUNT = 25;

    static {
        // Agrega elementos de ejemplo
        for (int i = 1; i <= COUNT; i++) {
            addItem(createPlaceholderItem(i)); // Crea y agrega un nuevo item
        }
    }

    private static void addItem(PlaceholderItem item) {
        ITEMS.add(item); // Añade el item a la lista
        ITEM_MAP.put(item.id, item);  // Añade el item al mapa
    }

    // Método para crear un item placeholder
    private static PlaceholderItem createPlaceholderItem(int position) {
        return new PlaceholderItem(String.valueOf(position), "Item " + position, makeDetails(position));
    }

    // Método para crear detalles del item
    private static String makeDetails(int position) {
        StringBuilder builder = new StringBuilder();
        builder.append("Details about Item: ").append(position);
        for (int i = 0; i < position; i++) {
            builder.append("\nMore details information here.");
        }
        return builder.toString();
    }

    /**
     * Clase interna para representar un item de ejemplo.
     */
    public static class PlaceholderItem {
        public final String id;
        public final String content;
        public final String details;

        public PlaceholderItem(String id, String content, String details) {
            this.id = id;
            this.content = content;
            this.details = details;
        }

        @Override
        public String toString() {
            return content;
        }
    }
}