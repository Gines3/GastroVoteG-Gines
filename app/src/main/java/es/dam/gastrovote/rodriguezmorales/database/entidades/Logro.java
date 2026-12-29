
//Ginés Rodríguez Morales 2 DAM

package es.dam.gastrovote.rodriguezmorales.database.entidades;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "logros")
public class Logro {

    @PrimaryKey
    private int id;

    private String nombre;
    private String descripcion;
    private boolean conseguido;
    private long fecha;

    public Logro(int id, String nombre, String descripcion,
                 boolean conseguido, long fecha) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.conseguido = conseguido;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isConseguido() { return conseguido; }
    public void setConseguido(boolean conseguido) { this.conseguido = conseguido; }

    public long getFecha() { return fecha; }
    public void setFecha(long fecha) { this.fecha = fecha; }
}
