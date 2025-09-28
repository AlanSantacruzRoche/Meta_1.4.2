/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Asus TUF
 */
class NotificadorAlertas implements SujetoAlerta {
    private static volatile NotificadorAlertas instancia;
    private List<ObservadorAlerta> observadores;
    private EstrategiaAnalisis estrategia;
    
    private NotificadorAlertas() {
        this.observadores = new ArrayList<>();
        this.estrategia = new EstrategiaAnalisisBasica();
        System.out.println("🔔 Notificador de Alertas inicializado");
    }
    
    public static NotificadorAlertas obtenerInstancia() {
        if (instancia == null) {
            synchronized (NotificadorAlertas.class) {
                if (instancia == null) {
                    instancia = new NotificadorAlertas();
                }
            }
        }
        return instancia;
    }
    
    public void verificarYNotificar(Sensor sensor) {
        Alerta alerta = estrategia.analizar(sensor);
        if (alerta != null) {
            notificarObservadores(alerta);
        }
    }
    
    @Override
    public void registrarObservador(ObservadorAlerta observador) {
        // IMPLEMENTACIÓN PARTE 1: Validación para evitar duplicados
        if (!observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("👀 Observador registrado: " + observador.obtenerTipoObservador());
        } else {
            System.out.println("⚠️ Observador ya existe: " + observador.obtenerTipoObservador());
        }
    }
    
    @Override
    public void eliminarObservador(ObservadorAlerta observador) {
        if (observadores.remove(observador)) {
            System.out.println("👋 Observador eliminado: " + observador.obtenerTipoObservador());
        } else {
            System.out.println("❌ Observador no encontrado: " + observador.obtenerTipoObservador());
        }
    }
    
    @Override
    public void notificarObservadores(Alerta alerta) {
        System.out.println("\n🚨 Notificando " + observadores.size() + " observadores...");
        for (ObservadorAlerta observador : observadores) {
            observador.actualizar(alerta);
        }
    }
    
    public void establecerEstrategiaAnalisis(EstrategiaAnalisis estrategia) {
        this.estrategia = estrategia;
        System.out.println("🔄 Estrategia de análisis cambiada: " + estrategia.getClass().getSimpleName());
    }
    
    // IMPLEMENTACIÓN PARTE 1: Método obtenerObservadores
    public List<ObservadorAlerta> obtenerObservadores() {
        return new ArrayList<>(observadores);
    }
    
    public int obtenerCantidadObservadores() {
        return observadores.size();
    }
}