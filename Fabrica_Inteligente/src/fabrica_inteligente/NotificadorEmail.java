/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

/**
 *
 * @author Asus TUF
 */
class NotificadorEmail implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        String prefijo = "";
        switch (alerta.getNivel()) {
            case CRITICO: prefijo = "🚨 CRÍTICO - "; break;
            case ADVERTENCIA: prefijo = "⚠️ ADVERTENCIA - "; break;
            case INFORMATIVO: prefijo = "ℹ️ INFORMATIVO - "; break;
        }
        System.out.println("📧 ENVIANDO EMAIL - " + prefijo + alerta.getMensaje());
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "NotificadorEmail";
    }
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof NotificadorEmail;
    }
}
