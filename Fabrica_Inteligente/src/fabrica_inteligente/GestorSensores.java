/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author Asus TUF
 */
class GestorSensores {
    private static volatile GestorSensores instancia;
    private Map<String, Sensor> sensores;
    
    private GestorSensores() {
        this.sensores = new ConcurrentHashMap<>();
        System.out.println("🔧 Gestor de Sensores inicializado");
    }
    
    public static GestorSensores obtenerInstancia() {
        if (instancia == null) {
            synchronized (GestorSensores.class) {
                if (instancia == null) {
                    instancia = new GestorSensores();
                }
            }
        }
        return instancia;
    }
    
    public void registrarSensor(Sensor sensor) {
        sensores.put(sensor.getId(), sensor);
        System.out.println("✅ Sensor registrado: " + sensor.getId() + " en " + sensor.getUbicacion());
    }
    
    public void actualizarValorSensor(String idSensor, double nuevoValor) {
        Sensor sensor = sensores.get(idSensor);
        if (sensor != null) {
            sensor.setValor(nuevoValor);
            sensor.setUltimaActualizacion(new Date());
            System.out.println("📊 Sensor " + idSensor + " actualizado: " + nuevoValor);
            
            // Notificar a los observadores
            NotificadorAlertas.obtenerInstancia().verificarYNotificar(sensor);
        } else {
            System.out.println("❌ Sensor no encontrado: " + idSensor);
        }
    }
    
    public Sensor obtenerSensor(String idSensor) {
        return sensores.get(idSensor);
    }
    
    public void eliminarSensor(String idSensor) {
        sensores.remove(idSensor);
        System.out.println("🗑️ Sensor eliminado: " + idSensor);
    }
    
    public List<Sensor> obtenerTodosSensores() {
        return new ArrayList<>(sensores.values());
    }
    
    // IMPLEMENTACIÓN PARTE 1: Método obtenerSensoresPorTipo
    public List<Sensor> obtenerSensoresPorTipo(String tipo) {
        List<Sensor> sensoresTipo = new ArrayList<>();
        for (Sensor sensor : sensores.values()) {
            if (sensor.getTipo().equals(tipo)) {
                sensoresTipo.add(sensor);
            }
        }
        return sensoresTipo;
    }
    
    // IMPLEMENTACIÓN PARTE 1: Método obtenerEstadisticas
    public void obtenerEstadisticas() {
        System.out.println("\n📈 === ESTADÍSTICAS DEL SISTEMA ===");
        System.out.println("Total de sensores: " + sensores.size());
        
        Map<String, Integer> conteoTipos = new HashMap<>();
        double sumaValores = 0;
        Date fechaMasReciente = new Date(0);
        
        for (Sensor sensor : sensores.values()) {
            // Contar por tipo
            conteoTipos.put(sensor.getTipo(), 
                conteoTipos.getOrDefault(sensor.getTipo(), 0) + 1);
            
            // Suma de valores
            sumaValores += sensor.getValor();
            
            // Fecha más reciente
            if (sensor.getUltimaActualizacion().after(fechaMasReciente)) {
                fechaMasReciente = sensor.getUltimaActualizacion();
            }
        }
        
        System.out.println("Sensores por tipo:");
        for (Map.Entry<String, Integer> entry : conteoTipos.entrySet()) {
            System.out.println("  - " + entry.getKey() + ": " + entry.getValue());
        }
        
        if (sensores.size() > 0) {
            System.out.println("Valor promedio: " + String.format("%.2f", sumaValores / sensores.size()));
            System.out.println("Última actualización: " + 
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(fechaMasReciente));
        }
        System.out.println("=====================================\n");
    }
    
    public int obtenerCantidadSensores() {
        return sensores.size();
    }
}
