
//Ginés Rodríguez Morales 2 DAM

package es.dam.gastrovote.rodriguezmorales.database.entidades;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "resenas",
        foreignKeys = @ForeignKey(
                entity = Bar.class,
                parentColumns = "id",
                childColumns = "barId",
                onDelete = ForeignKey.CASCADE
        )
)
public class Resena {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int barId;
    private long fecha;
    private String tamano;
    private double precioFinal;
    private int puntuacion;
    private int calidadPrecio;
    private String etiquetas;
    private boolean meGusta;
    private String comentario;

    public Resena(int barId, long fecha, String tamano,
                  double precioFinal, int puntuacion,
                  int calidadPrecio, String etiquetas,
                  boolean meGusta, String comentario) {
        this.barId = barId;
        this.fecha = fecha;
        this.tamano = tamano;
        this.precioFinal = precioFinal;
        this.puntuacion = puntuacion;
        this.calidadPrecio = calidadPrecio;
        this.etiquetas = etiquetas;
        this.meGusta = meGusta;
        this.comentario = comentario;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBarId() { return barId; }
    public void setBarId(int barId) { this.barId = barId; }

    public long getFecha() { return fecha; }
    public void setFecha(long fecha) { this.fecha = fecha; }

    public String getTamano() { return tamano; }
    public void setTamano(String tamano) { this.tamano = tamano; }

    public double getPrecioFinal() { return precioFinal; }
    public void setPrecioFinal(double precioFinal) { this.precioFinal = precioFinal; }

    public int getPuntuacion() { return puntuacion; }
    public void setPuntuacion(int puntuacion) { this.puntuacion = puntuacion; }

    public int getCalidadPrecio() { return calidadPrecio; }
    public void setCalidadPrecio(int calidadPrecio) { this.calidadPrecio = calidadPrecio; }

    public String getEtiquetas() { return etiquetas; }
    public void setEtiquetas(String etiquetas) { this.etiquetas = etiquetas; }

    public boolean isMeGusta() { return meGusta; }
    public void setMeGusta(boolean meGusta) { this.meGusta = meGusta; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
}
