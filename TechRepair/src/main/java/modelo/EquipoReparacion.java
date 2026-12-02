/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ediss
 */
public abstract class EquipoReparacion {

    private static int contador = 100;

    private final String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private Estado estado;
    private Urgencia urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;

    public EquipoReparacion(String nombreCliente, String fallaReportada,
            Urgencia urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {

        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezaInterna);

        this.codigoOrden = "ORD-" + (++contador);
        this.estado = Estado.RECIBIDO;
    }

    public abstract double calcularPresupuesto();

    public abstract String getEspecificacionTecnica();

    protected double aplicarServiciosYUrgencia(double subtotal) {

        //primero los servicios opcionales
        if (respaldoDatos) {
            subtotal += 200;
        }
        if (limpiezaInterna) {
            subtotal += 150;
        }

        //después la urgencia
        if (urgencia == Urgencia.GARANTIA) {
            return 0.0;
        }
        if (urgencia == Urgencia.PRIORITARIO) {
            subtotal = subtotal * 1.25; //recargo del 25% sobre lo acumulado
        }

        return subtotal;
    }

    public void avanzarEstado() {
        Estado siguiente = estado.siguiente();

        if (siguiente == null) {
            throw new IllegalStateException("La orden " + codigoOrden + " ya está lista para entrega");
        }
        this.estado = siguiente;
    }

    public String getTipo() {
        return getClass().getSimpleName();
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public String getFallaReportada() {
        return fallaReportada;
    }

    public void setFallaReportada(String fallaReportada) {
        if (fallaReportada == null || fallaReportada.trim().length() < 5) {
            throw new IllegalArgumentException("La falla reportada debe tener al menos 5 caracteres");
        }
        this.fallaReportada = fallaReportada.trim();
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado nuevo) {
        if (nuevo == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }
        if (nuevo.ordinal() < estado.ordinal()) {
            throw new IllegalArgumentException("No se puede regresar a un estado anterior");
        }
        this.estado = nuevo;
    }

    public Urgencia getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(Urgencia urgencia) {
        if (urgencia == null) {
            throw new IllegalArgumentException("Debe seleccionar una urgencia");
        }
        this.urgencia = urgencia;
    }

    public int getHorasManoObra() {
        return horasManoObra;
    }

    public void setHorasManoObra(int horasManoObra) {
        if (horasManoObra < 1 || horasManoObra > 40) {
            throw new IllegalArgumentException("Las horas de mano de obra deben estar entre 1 y 40");
        }
        this.horasManoObra = horasManoObra;
    }

    public boolean isRespaldoDatos() {
        return respaldoDatos;
    }

    public void setRespaldoDatos(boolean respaldoDatos) {
        this.respaldoDatos = respaldoDatos;
    }

    public boolean isLimpiezaInterna() {
        return limpiezaInterna;
    }

    public void setLimpiezaInterna(boolean limpiezaInterna) {
        this.limpiezaInterna = limpiezaInterna;
    }

}
