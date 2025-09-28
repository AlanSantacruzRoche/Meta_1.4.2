/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

/**
 *
 * @author Asus TUF
 */
class PruebaSistemaIoT {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== INICIO PRUEBA SISTEMA IoT ===\n");
        
        // Configuración inicial
        GestorSensores gestor = GestorSensores.obtenerInstancia();
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();
        
        // Registrar observadores
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        RegistradorLogs logger = new RegistradorLogs();
        notificador.registrarObservador(logger);
        
        // Crear sensores
        Sensor sensorTemperatura = new Sensor("TEMP-001", "temperatura", 25.0, "Sala de Máquinas A");
        Sensor sensorVibracion = new Sensor("VIB-001", "vibracion", 2.0, "Motor Principal");
        Sensor sensorEnergia = new Sensor("ENER-001", "energia", 800.0, "Subestación Eléctrica");
        
        gestor.registrarSensor(sensorTemperatura);
        gestor.registrarSensor(sensorVibracion);
        gestor.registrarSensor(sensorEnergia);
        
        System.out.println("\n=== 🔬 SIMULANDO LECTURAS DE SENSORES ===\n");
        
        // Simular lecturas normales
        System.out.println("--- Lecturas Normales ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());
        gestor.actualizarValorSensor("TEMP-001", 45.0);
        Thread.sleep(1000);
        
        // Temperatura crítica
        System.out.println("\n--- Temperatura Crítica ---");
        gestor.actualizarValorSensor("TEMP-001", 85.0);
        Thread.sleep(1000);
        
        // Vibración peligrosa
        System.out.println("\n--- Vibración Peligrosa ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
        gestor.actualizarValorSensor("VIB-001", 6.5);
        Thread.sleep(1000);
        
        // Cambiar estrategia en tiempo de ejecución
        System.out.println("\n--- Cambio de Estrategia ---");
        gestor.actualizarValorSensor("VIB-001", 3.5);
        
        // Alto consumo energético
        System.out.println("\n--- Alto Consumo Energético ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
        gestor.actualizarValorSensor("ENER-001", 1200.0);
        
        System.out.println("\n=== 📊 ESTADÍSTICAS FINALES ===");
        gestor.obtenerEstadisticas();
        System.out.println("Observadores activos: " + notificador.obtenerCantidadObservadores());
        
        System.out.println("\n📝 LOGS GENERADOS:");
        for (String log : logger.obtenerLogs()) {
            System.out.println(log);
        }
        
        System.out.println("\n=== 🏁 FIN PRUEBA SISTEMA IoT ===");
    }
}