/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fabrica_inteligente;

import java.util.Date;

/**
 *
 * @author Asus TUF
 */
class EstrategiaAnalisisCalidadAire implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"calidad_aire".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor(); // Asumiendo escala 0-500 (AQI)
        if (valor > 300) {
            return new Alerta(sensor.getId(),
                "☠️ CALIDAD DE AIRE PELIGROSA: AQI " + valor + " en " + sensor.getUbicacion(),
                NivelAlerta.CRITICO, new Date());
        } else if (valor > 150) {
            return new Alerta(sensor.getId(),
                "😷 Calidad de aire no saludable: AQI " + valor + " en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        } else if (valor > 100) {
            return new Alerta(sensor.getId(),
                "⚠️ Calidad de aire moderada: AQI " + valor + " en " + sensor.getUbicacion(),
                NivelAlerta.INFORMATIVO, new Date());
        }
        return null;
    }
}
