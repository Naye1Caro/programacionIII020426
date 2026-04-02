import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Publicacion {

    private String titulo;
    private String mensaje;
    private LocalDateTime fechaPublicacion;
    private int likes;

    public Publicacion(String titulo, String mensaje) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fechaPublicacion = LocalDateTime.now();
        this.likes = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public String getFechaFormato() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaPublicacion.format(formato);
    }

    public int getLikes() {
        return likes;
    }

    public void agregarLike() {
        this.likes++;
    }

    public void quitarLike() {
        if (this.likes > 0) {
            this.likes--;
        }
    }

    public void resetLikes() {
        this.likes = 0;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + 
               "\nMensaje: " + mensaje + 
               "\nFecha: " + getFechaFormato() +
               "\nLikes: " + likes + "\n";
    }
}