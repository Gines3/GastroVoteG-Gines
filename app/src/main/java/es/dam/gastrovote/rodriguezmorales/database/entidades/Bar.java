package es.dam.gastrovote.rodriguezmorales.database.entidades;
//Ginés Rodríguez Morales 2 DAM
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bares")
public class Bar {

    @PrimaryKey
    private int id;

    private String nombre;
    private String tapa;
    private String descripcion;
    private double precio;
    private String direccion;
    private String telefono;
    private String web;
    private boolean favorito;

    public Bar(int id, String nombre, String tapa, String descripcion,
               double precio, String direccion, String telefono,
               String web, boolean favorito) {
        this.id = id;
        this.nombre = nombre;
        this.tapa = tapa;
        this.descripcion = descripcion;
        this.precio = precio;
        this.direccion = direccion;
        this.telefono = telefono;
        this.web = web;
        this.favorito = favorito;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTapa() { return tapa; }
    public void setTapa(String tapa) { this.tapa = tapa; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getWeb() { return web; }
    public void setWeb(String web) { this.web = web; }

    public boolean isFavorito() { return favorito; }
    public void setFavorito(boolean favorito) { this.favorito = favorito; }
}