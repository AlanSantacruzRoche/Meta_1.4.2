/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

/**
 *
 * @author Asus TUF
 */
class SistemaMonitoreoIoT {
    public static void main(String[] args) {
        System.out.println("🏭 === SISTEMA DE MONITOREO IoT - FÁBRICA INTELIGENTE ===\n");
        
        // 1. Obtener instancia del GestorSensores (Singleton)
        GestorSensores gestor = GestorSensores.obtenerInstancia();
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();
        
        // 2. Registrar sensores de diferentes tipos
        System.out.println("🔧 Registrando sensores...");
        gestor.registrarSensor(new Sensor("TEMP-001", "temperatura", 25.0, "Sala de Máquinas A"));
        gestor.registrarSensor(new Sensor("TEMP-002", "temperatura", 30.0, "Sala de Máquinas B"));
        gestor.registrarSensor(new Sensor("VIB-001", "vibracion", 2.0, "Motor Principal"));
        gestor.registrarSensor(new Sensor("ENER-001", "energia", 800.0, "Subestación Eléctrica"));
        gestor.registrarSensor(new Sensor("AIR-001", "calidad_aire", 95.0, "Área de Producción"));
        gestor.registrarSensor(new Sensor("HUM-001", "humedad", 65.0, "Almacén"));
        
        // 3. Configurar observadores
        System.out.println("\n👀 Configurando observadores...");
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());
        
        // Intentar registrar duplicado
        notificador.registrarObservador(new NotificadorEmail());
        
        // 4. Probar diferentes estrategias de análisis
        System.out.println("\n🔬 Probando estrategias de análisis...");
        
        // Temperatura
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());
        gestor.actualizarValorSensor("TEMP-001", 65.0); // Advertencia
        gestor.actualizarValorSensor("TEMP-002", 85.0); // Crítico
        
        // Vibración
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
        gestor.actualizarValorSensor("VIB-001", 3.5); // Advertencia
        gestor.actualizarValorSensor("VIB-001", 6.0); // Crítico
        
        // Energía
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
        gestor.actualizarValorSensor("ENER-001", 1200.0); // Advertencia
        
        // Calidad de aire
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());
        gestor.actualizarValorSensor("AIR-001", 160.0); // Advertencia
        gestor.actualizarValorSensor("AIR-001", 320.0); // Crítico
        
        // Humedad
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());
        gestor.actualizarValorSensor("HUM-001", 90.0); // Crítico
        gestor.actualizarValorSensor("HUM-001", 25.0); // Advertencia
        
        // 5. Mostrar estadísticas y sensores por tipo
        gestor.obtenerEstadisticas();
        
        System.out.println("🔍 Sensores de temperatura:");
        for (Sensor s : gestor.obtenerSensoresPorTipo("temperatura")) {
            System.out.println("  - " + s.getId() + ": " + s.getValor() + "°C en " + s.getUbicacion());
        }
        
        System.out.println("\n👥 Observadores registrados: " + notificador.obtenerCantidadObservadores());
        for (ObservadorAlerta obs : notificador.obtenerObservadores()) {
            System.out.println("  - " + obs.obtenerTipoObservador());
        }
        
        System.out.println("\n🏁 === SISTEMA IoT CONFIGURADO Y FUNCIONANDO ===");
    }
}
