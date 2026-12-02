/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package modelo;

/**
 *
 * @author ediss
 */
public enum Estado {
    
    RECIBIDO, EN_DIAGNOSTICO, LISTO_ENTREGA;
    
    public Estado siguiente() {
        switch (this) {
            case RECIBIDO:
                return EN_DIAGNOSTICO;
            case EN_DIAGNOSTICO:
                return LISTO_ENTREGA;
            default:
                return null;
    }
}

    
}
