package co.edu.udistrital.model;

/**
 * Tipos de boletín que puede emitir el noticiero.
 * Es el "dato" que viaja del Sujeto a los Observadores.
 */
public enum TipoNoticia {
    SE_ACABO_DUFF("¡Se acabó la cerveza Duff en todo Springfield!"),
    NUEVO_IMPUESTO("Urgente: el alcalde anuncia un nuevo impuesto a las bebidas alcohólicas"),
    DONAS_GRATIS("Última hora: reparten donas gratis en el centro de Springfield"),
    APAGON_PLANTA("Alerta: apagón en Springfield por una falla en la planta nuclear");

    private final String titular;

    TipoNoticia(String titular) {
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    /** Así se ve cada opción dentro del JComboBox de la interfaz. */
    @Override
    public String toString() {
        return titular;
    }
}
