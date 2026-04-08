package clases;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Lugar {

    private String nombre;

    private String direccion;

    private GeoPunto posicion;

    private int foto;

    private int telefono;

    private String url;

    private String comentarios;

    private String fecha;

    private int valoracion;

    private TipoLugar tipoLugar;

    public Lugar(String nombre,
                 String direccion, GeoPunto posicion, int foto, String telefono, String url,
                 String comentarios, int fecha, TipoLugar valoracion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.posicion = posicion;
        this.foto = foto;
        this.telefono = telefono;
        this.url = url;
        this.comentarios = comentarios;
        this.fecha = obtenerFechaActual();
        this.valoracion = valoracion;
        this.tipoLugar = tipoLugar;
    }

    public Lugar() {
        fecha = obtenerFechaActual();
        posicion = new GeoPunto(0, 0);
        tipoLugar = TipoLugar.OTROS;
    }

    private String obtenerFechaActual() {
        DateFormat dateFormat =
                new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Date date = new Date();
        return dateFormat.format(date);
    }

    @Override
    public String toString() {
        return "lugar{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", posicion=" + posicion +
                ", foto=" + foto +
                ", telefono=" + telefono +
                ", url='" + url + '\'' +
                ", comentarios='" + comentarios + '\'' +
                ", fecha='" + fecha + '\'' +
                ", valoracion=" + valoracion +
                ", tipoLugar=" + tipoLugar +
                '}';
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoLugar getTipoLugar() {
        return tipoLugar;
    }

    public void setTipoLugar(TipoLugar tipoLugar) {
        this.tipoLugar = tipoLugar;
    }

    public int getValoracion() {
        return valoracion;
    }

    public void setValoracion(int valoracion) {
        this.valoracion = valoracion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public int getFoto() {
        return foto;
    }

    public void setFoto(int foto) {
        this.foto = foto;
    }

    public GeoPunto getPosicion() {
        return posicion;
    }

    public void setPosicion(GeoPunto posicion) {
        this.posicion = posicion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
