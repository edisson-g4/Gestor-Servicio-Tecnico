/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;
import modelo.EquipoReparacion;
import modelo.Estado;

/**
 *
 * @author ediss
 */
public class GestorTaller {

    private ArrayList<EquipoReparacion> ordenes = new ArrayList<>();

    public void registrar(EquipoReparacion equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("La orden no puede ser nula");
        }
        ordenes.add(equipo);
    }

    public ArrayList<EquipoReparacion> getOrdenes() {
        return ordenes;
    }

    public ArrayList<EquipoReparacion> filtrarPorEstado(Estado estado) {

        if (estado == null) {
            return new ArrayList<>(ordenes);
        }

        ArrayList<EquipoReparacion> filtradas = new ArrayList<>();

        for (EquipoReparacion e : ordenes) {
            if (e.getEstado() == estado) {
                filtradas.add(e);
            }
        }

        return filtradas;
    }

    public EquipoReparacion buscarPorCodigo(String codigo) {
        for (EquipoReparacion e : ordenes) {
            if (e.getCodigoOrden().equals(codigo)) {
                return e;
            }
        }
        return null;
    }

    public void avanzarEstado(String codigo) {
        EquipoReparacion equipo = buscarPorCodigo(codigo);

        if (equipo == null) {
            throw new IllegalArgumentException("No existe la orden " + codigo);
        }

        equipo.avanzarEstado();
    }

    public double getRecaudacionTotal() {
        double total = 0;

        for (EquipoReparacion e : ordenes) {
            total += e.calcularPresupuesto();
        }

        return total;
    }
}
