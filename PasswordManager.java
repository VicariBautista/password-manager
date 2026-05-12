import java.util.List;
import java.util.ArrayList;

/**
 * PasswordManager es una clase que representa un manejador de credenciales de acceso
 * a sitios web. Permite registrar un sitio, un usuario y su clave asociada,
 * consultar la clave almacenada para un usuario en un sitio determinado, actualizar una
 * clave existente y verificar si una clave cumple condiciones básicas de
 * fortaleza.
 * Este es un ejemplo de uso de colecciones y arreglos, así como de uso de diversas
 * formas de iteración.
 *
 * @author Introducción a los Algoritmos UNRC, clase 2026.
 * @version 0.1
 */
public class PasswordManager {

    /**
     * Lista de credenciales de sitios web.
     * Cada credencial se almacena en una arreglo de 3 strings, respectivamente
     * en orden: sitio, usuario, clave.
     * (no es una representación óptima, pero nos sirve como práctica de uso de
     * arreglos).
     */
    private List<String[]> credenciales;

    /**
     * Constructor de PasswordManager, inicializa la lista de credenciales vacía.
     */
    public PasswordManager() {
        credenciales = new ArrayList<String[]>();
    }

    /**
     * Agrega un nuevo registro de credenciales a la lista.
     * @param sitio el sitio web al cual corresponde el registro de usuario y clave
     * @param usuario el nombre de usuario para el sitio dado
     * @param clave la clave de acceso para el usuario en el sitio dado
     * pre: sitio, usuario y clave no son null.
     */
    public void agregarCredenciales(String sitio, String usuario, String clave) {
        assert sitio != null;
        assert usuario != null;
        assert clave != null;
        //TODO: Deberíamos chequear que no están el mismo sitio y usuario ya registrados?
        // Por ahora lo dejamos así.
        String[] registro = new String[3];
        registro[0] = sitio;
        registro[1] = usuario;
        registro[2] = clave;
        credenciales.add(registro);
    }

    /**
     * Retorna la clave del usuario en el sitio dado.
     * Si no existe registro de ese usuario en ese sitio, retorna null.
     * @param sitio el sitio web al cual corresponde la búsqueda de clave.
     * @param usuario el nombre de usuario para el sitio dado, al cual corresponde la
     *               clave buscada.
     * @return la clave del usuario en el sitio dado, o null si no existe registro de ese usuario en ese sitio.
     * pre: sitio y usuario no son null.
     */
    public String obtenerClave(String sitio, String usuario) {
        assert sitio != null;
        assert usuario != null;
        for (String[] registro: credenciales) {
            if (sitio.equals(registro[0]) && usuario.equals(registro[1])) {
                return registro[2];
            }
        }
        // no encontramos sitio y usuario en la lista de credenciales, retornamos null.
        return null;
    }

    /**
     * Actualiza la clave del usuario en el sitio dado.
     * Si no existe registro de ese usuario en ese sitio, no hace nada.
     * @param sitio el sitio web al cual corresponde la actualización de clave.
     * @param usuario el nombre de usuario para el sitio dado, al cual corresponde la
     *               clave a actualizar.
     * @param nuevaClave la nueva clave del usuario en el sitio dado.
      * pre: sitio, usuario y nuevaClave no son null.
     */
    public void actualizarClave(String sitio, String usuario, String nuevaClave) {
        assert sitio != null;
        assert usuario != null;
        assert nuevaClave != null;
        int i = 0;
        boolean actualizado = false;
        while (i < credenciales.size() && !actualizado) {
            String[] registro = credenciales.get(i);
            if (sitio.equals(registro[0]) && usuario.equals(registro[1])) {
                registro[2] = nuevaClave;
                actualizado = true;
            }
            i++;
        }
    }

    /**
     * Chequea si la clave dada cumple con condiciones básicas de fortaleza, que son:
     * - tener al menos 8 caracteres de longitud
     * - contener al menos un dígito
     * - contener al menos una letra
     * @param clave la clave a verificar
     * @return true si la clave cumple con las condiciones de fortaleza, false en caso contrario.
     * pre: clave no es null.
     *
     */
    public boolean esClaveFuerte(String clave) {
        assert clave != null;
        boolean tieneLongitudValida = clave.length() >= 8;
        boolean tieneDigitos = false;
        int i = 0;
        while (i < clave.length() && !tieneDigitos) {
            if (Character.isDigit(clave.charAt(i))) {
                tieneDigitos = true;
            }
            i++;
        }
        boolean tieneLetras = false;
        //TODO: Completar con el chequeo de que clave contiene al menos
        // una letra.
        return tieneLongitudValida && tieneDigitos && tieneLetras;
    }
    
    public boolean tiene(String clave){
        assert clave!= null;
        
        return true;
    }

}
