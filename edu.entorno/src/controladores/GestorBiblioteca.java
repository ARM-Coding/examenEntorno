package controladores;

import java.text.DecimalFormat;

public class GestorBiblioteca {

    private int stockLibros;
    
    /**
     * Un setter para el stock inicial con el que se comienza
     * @param stockInicial
     * @author ARM
     */
    public GestorBiblioteca(int stockInicial) {
        this.stockLibros = stockInicial;
    }

    /**
     * Un getter para obtener el stock de libros actual
     * @return stockLibros
     * @author ARM
     */
    public int getStock() {
        return stockLibros;
    }

    /**
     * Intenta prestar un libro.
     * REGLAS:
     * 1. Solo se presta si hay al menos 1 libro disponible (stock > 0).
     * 2. Reduce el stock en 1 y devuelve true.
     * 3. Si no hay stock, devuelve false y no modifica el stock.
     * @return boolean (true / false)
     * @author ARM
     */
    public boolean prestarLibro() {
        if (stockLibros > 0) { // No puede ser >=, ya que no se puede pestrar con 0 libros. Tiene que ser >
            stockLibros--;
            return true;
        }
        return false;
    }

    /**
     * Gestiona la devolución y cálculo de multas.
     * REGLAS:
     * 1. Incrementa el stock de libros en 1 (el libro vuelve al estante).
     * 2. Calcula la multa base: 0.50 euros por día de retraso.
     * 3. Penalización extra: Si el retraso es mayor a 10 días, suma 5 euros fijos.
     * 4. Descuento Socio: Si esSocio es true, se aplica un 10% de descuento sobre el total calculado.
     * @param diasRetraso
     * @param esSocio
     * @return multa
     * @author ARM
     */
    public double devolverLibro(int diasRetraso, boolean esSocio) {
        double multa = 0.0;

        if (diasRetraso > 0) {
            multa = diasRetraso * 0.50;

            if (diasRetraso > 10) { // Se indica +5€ si los días de retraso son MAYOR a 10, por lo que no se incluye 10
                multa += 5.0;
            }

            if (esSocio) {
                multa = multa * 0.9; // Un descuento del 10% es multiplicar por 0.9, no 1.1
            }
        }
        
        stockLibros = stockLibros + 1; // Independientemente de la multa, el stock de libros siempre tiene que aumentar en 1
        // Haría un stocklibros++, pero como no me acuerdo si eso guardaba el valor automaticamente, y no puedo mirarlo porque alguien no le gusta que se investiguen estas cosas en el examen, pues lo hago asi y me cubro en salud
        
        DecimalFormat df = new DecimalFormat("0.00");
        
        return Double.parseDouble(df.format(multa)); // la multa debe de contar decimales,por lo que se mantiene un formato Double y se redondea para evitar decimales infimos
    }

    /**
     * Gestiona la devolución de un lote de libros a la vez.
     * REGLAS:
     * 1. Procesa cada libro sumando sus multas individuales.
     * 2. Si el array es nulo o está vacío, la multa total es 0.0.
     * 3. Bonificación masiva: Si se devuelven 5 o más libros en el mismo lote, se restan 2.0 euros a la multa total.
     * Se le indica los días de retraso de cada uno en un array
     * @param retrasos
     * @param esSocio
     * @return totalMulta (o 0.0)
     * @author ARM
     */
    public double devolverLote(int[] retrasos, boolean esSocio) {
        if (retrasos == null || retrasos.length == 0) {
            return 0.0;
        }

        double totalMulta = 0.0;
        
        for (int i = 0; i < retrasos.length; i++) { // Para recorrer el array correctamente, es necesario comenzar en la posicion 0, no 1 (podría hacer comentarios con múltiples líneas, pero es gracioso tener comentarios tan largos horizontalmente)
            totalMulta += devolverLibro(retrasos[i], esSocio);
        }

        if (retrasos.length >= 5) { // La bonificación """masiva""" se indica que se otorga con 5 o más libros, por lo que hace falta un >=, no unicamente un >
            totalMulta -= 2.0; // Para reducir la multa es necesario hacer un -=, no un +=
        }

        return totalMulta;
    }
}
