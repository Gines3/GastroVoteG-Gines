package es.dam.gastrovote.rodriguezmorales;
//Ginés Rodríguez Morales 2 DAM

import android.content.Context;
import android.content.SharedPreferences;


public class Preferencias {

    private final SharedPreferences preferencias;

    public Preferencias(Context context) {
        preferencias = context.getSharedPreferences(
                Constantes.PREFS_NOMBRE,
                Context.MODE_PRIVATE
        );
    }

    public void guardarNombre(String nombre) {
        preferencias.edit()
                .putString(Constantes.CLAVE_NOMBRE_USUARIO, nombre)
                .apply();
    }

    public String obtenerNombre() {
        return preferencias.getString(
                Constantes.CLAVE_NOMBRE_USUARIO,
                "Usuario"
        );
    }

    public void guardarNotificaciones(boolean activadas) {
        preferencias.edit()
                .putBoolean(Constantes.CLAVE_NOTIFICACIONES, activadas)
                .apply();
    }

    public boolean obtenerNotificaciones() {
        return preferencias.getBoolean(
                Constantes.CLAVE_NOTIFICACIONES,
                true
        );
    }

    public void guardarBaresResenados(boolean[] bares) {
        preferencias.edit()
                .putString(Constantes.CLAVE_BARES_RESENADOS, convertirArray(bares))
                .apply();
    }

    public boolean[] obtenerBaresResenados(int cantidad) {
        String datos = preferencias.getString(
                Constantes.CLAVE_BARES_RESENADOS,
                ""
        );

        return convertirBooleanArray(datos, cantidad);
    }

    public void guardarFavoritos(boolean[] favoritos) {
        preferencias.edit()
                .putString(Constantes.CLAVE_FAVORITOS, convertirArray(favoritos))
                .apply();
    }

    public boolean[] obtenerFavoritos(int cantidad) {
        String datos = preferencias.getString(
                Constantes.CLAVE_FAVORITOS,
                ""
        );

        return convertirBooleanArray(datos, cantidad);
    }

    private String convertirArray(boolean[] array) {
        StringBuilder resultado = new StringBuilder();

        for (boolean valor : array) {
            resultado.append(valor ? "1" : "0");
        }

        return resultado.toString();
    }

    private boolean[] convertirBooleanArray(String datos, int cantidad) {
        boolean[] resultado = new boolean[cantidad];

        for (int i = 0; i < cantidad && i < datos.length(); i++) {
            resultado[i] = datos.charAt(i) == '1';
        }

        return resultado;
    }

    public void guardarResena(int posicion, String resena) {
        preferencias.edit()
                .putString(Constantes.CLAVE_ULTIMA_RESENA + posicion, resena)
                .apply();
    }

    public String obtenerResena(int posicion) {
        return preferencias.getString(
                Constantes.CLAVE_ULTIMA_RESENA + posicion,
                ""
        );
    }
}
