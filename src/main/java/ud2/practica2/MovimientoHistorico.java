package ud2.practica2;

import java.time.*;

/** Representa un movimiento guardado en movimientos_historicos. */
public class MovimientoHistorico {

    // Identificador del movimiento histórico.
    private int idMovimiento;
    // Identificador del libro.
    private int idLibro;
    // Tipo de acción registrada en el histórico.
    private String tipoMovimiento;
    // Fecha y hora en la que ocurrió el movimiento.
    private LocalDateTime fechaHora;

    public MovimientoHistorico(int idMovimiento, int idLibro,
                               String tipoMovimiento, LocalDateTime fechaHora) {
        this.idMovimiento = idMovimiento;
        this.idLibro = idLibro;
        this.tipoMovimiento = tipoMovimiento;
        this.fechaHora = fechaHora;
    }

    // Devuelve el valor del atributo indicado.
    public int getIdMovimiento() { return idMovimiento; }
    // Permite modificar el valor del atributo indicado.
    public void setIdMovimiento(int idMovimiento) { this.idMovimiento = idMovimiento; }
    // Devuelve el valor del atributo indicado.
    public int getIdLibro() { return idLibro; }
    // Permite modificar el valor del atributo indicado.
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
    // Devuelve el valor del atributo indicado.
    public String getTipoMovimiento() { return tipoMovimiento; }
    // Permite modificar el valor del atributo indicado.
    public void setTipoMovimiento(String tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }
    // Devuelve el valor del atributo indicado.
    public LocalDateTime getFechaHora() { return fechaHora; }
    // Permite modificar el valor del atributo indicado.
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
}