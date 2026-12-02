/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ediss
 */
public class Laptop extends EquipoReparacion {

    private boolean esGamer;
    private boolean requiereRepuestoImportado;

    public Laptop(String nombreCliente, String fallaReportada, Urgencia urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna,
            boolean esGamer, boolean requiereRepuestoImportado) {

        super(nombreCliente, fallaReportada, urgencia, horasManoObra,
                respaldoDatos, limpiezaInterna);
        setEsGamer(esGamer);
        setRequiereRepuestoImportado(requiereRepuestoImportado);
    }

    @Override
    public double calcularPresupuesto() {
        //la tarifa por hora cambia si es gamer
        double tarifa = esGamer ? 500.00 : 350.00;
        double subtotal = getHorasManoObra() * tarifa;

        if (requiereRepuestoImportado) {
            subtotal += 1200.00;
        }

        return aplicarServiciosYUrgencia(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        String texto = esGamer ? "Gamer" : "Estándar";

        if (requiereRepuestoImportado) {
            texto += ", repuesto importado";
        }
        return texto;
    }

    public boolean isEsGamer() {
        return esGamer;
    }

    public void setEsGamer(boolean esGamer) {
        this.esGamer = esGamer;
    }

    public boolean isRequiereRepuestoImportado() {
        return requiereRepuestoImportado;
    }

    public void setRequiereRepuestoImportado(boolean requiereRepuestoImportado) {
        this.requiereRepuestoImportado = requiereRepuestoImportado;
    }

}
