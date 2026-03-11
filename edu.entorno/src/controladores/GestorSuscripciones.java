package controladores;

public class GestorSuscripciones {

	/**
	 * Calcula el costo total de una suscripción.
	 * REGLAS:
	 * 1. Plan "basico": 10 euros al mes. Plan "premium": 15 euros al mes.
	 * 2. Descuento anual: Si se contratan 12 o más meses, se aplica un 10% de descuento al total.
	 * 3. Código promocional: Si tienePromo es true, se restan 20 euros al total final.
	 * 4. El costo final a cobrar NUNCA puede ser negativo (el mínimo es 0.0).
	 * @param plan
	 * @param meses
	 * @param tienePromo
	 * @return total
	 */
    public double calcularCosto(String plan, int meses, boolean tienePromo) {
        double costoMes = 10.0;
        
        if (plan.equals("premium")) { // TODAS LAS COMPARACIONES DE STRING SE TIENEN QUE HACER CON EL .equals, NO CON EL ==
            costoMes = 15.0;
        } else if (plan.equals("basico")) { // Hace falta establecer el plan básico tambien junto con su coste
        	costoMes = 10.0;
        }

        double total = costoMes * meses;

        if (meses >= 12) {
            total = total * 0.90; // Aplicamos el descuento de la manera más simple y correcta
        }

        if (tienePromo) {
            total -= 20.0;
        }
        
        if (total < 0) {
        	total = 0.0; // Si el precio es inferior a 0, se establece el total 0 automáticamente
        }

        return total;
    }

    /**
     * Determina si un usuario tiene acceso a un estreno exclusivo.
     * REGLAS:
     * 1. Los usuarios con plan "premium" siempre pueden ver los estrenos.
     * 2. Los usuarios con plan "basico" solo pueden verlo si llevan 30 o más días suscritos.
     * @param plan
     * @param diasSuscrito
     * @return boolean (true / false)
     */
    public boolean puedeVerEstreno(String plan, int diasSuscrito) {
        if (plan.equals("premium")) {
            return true;
        }

        if (plan.equals("basico") && diasSuscrito >= 30) { // Pueden verlo si llevan 30 dias o mas suscritos, con el día 30 incluido
            return true;
        }

        return false;
    }

    /**
     * Gestiona la solicitud de cambio de plan del usuario.
     * REGLAS:
     * 1. Si el usuario tiene deudas (saldoPendiente > 0), NO puede hacer ningún cambio (retorna false).
     * 2. Se permite mejorar el plan (Upgrade): de "basico" a "premium" (retorna true).
     * 3. NO se permite rebajar el plan (Downgrade): de "premium" a "basico" (retorna false).
     * 4. Si el plan actual y el nuevo son el mismo, no hay cambio (retorna false).
     * @param planActual
     * @param nuevoPlan
     * @param saldoPendiente
     * @return boolean (true / false)
     */
    public boolean cambiarPlan(String planActual, String nuevoPlan, double saldoPendiente) {
        
        if (saldoPendiente > 0) {
            return false; // La comprobación del saldo tiene que hacerse primero para evitar errores, ya que es la condición con la mayor prioridad
        }
    	
        if (planActual.equals("basico") && nuevoPlan.equals("premium")) {
            return true;
        }

        return false;
    }
}
