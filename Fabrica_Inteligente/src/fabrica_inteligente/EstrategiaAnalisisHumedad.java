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
class EstrategiaAnalisisHumedad implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"humedad".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor(); // Porcentaje de humedad
        if (valor > 85.0) {
            return new Alerta(sensor.getId(),
                "💧 HUMEDAD CRÍTICA: " + valor + "% en " + sensor.getUbicacion(),
                NivelAlerta.CRITICO, new Date());
        } else if (valor > 70.0 || valor < 30.0) {
            return new Alerta(sensor.getId(),
                "💨 Humedad fuera del rango óptimo: " + valor + "% en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
