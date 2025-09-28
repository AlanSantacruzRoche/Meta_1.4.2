/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

/**
 *
 * @author Asus TUF
 */
class NotificadorDashboard implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        System.out.println("📊 ACTUALIZANDO DASHBOARD - " + alerta.getMensaje());
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "NotificadorDashboard";
    }
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof NotificadorDashboard;
    }
}