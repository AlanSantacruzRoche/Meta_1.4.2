/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

/**
 *
 * @author Asus TUF
 */
class NotificadorSMS implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        if (alerta.getNivel() == NivelAlerta.CRITICO) {
            System.out.println("📱 ENVIANDO SMS CRÍTICO - " + alerta.getMensaje());
        }
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "NotificadorSMS";
    }
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof NotificadorSMS;
    }
}
