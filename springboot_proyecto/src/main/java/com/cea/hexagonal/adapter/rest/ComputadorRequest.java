
package com.cea.hexagonal.adapter.rest;

import com.cea.hexagonal.domain.Computador;

/**
 * DTO de entrada usado por la API REST. Contiene un método para mapear a dominio.
 */
public class ComputadorRequest {
    public String marca;
    public String categoria;
    public String marcaCpu;
    public double velocidadCpuGhz;
    public String tecnologiaRam;
    public int capacidadRamGb;
    public String tecnologiaDisco;
    public int capacidadDiscoGb;
    public int numPuertosUsb;
    public int numPuertosHdmi;
    public String marcaMonitor;
    public double pulgadasMonitor;
    public double precio;

    public Computador toDomain() {
        return new Computador(
                null,
                marca,
                categoria,
                marcaCpu,
                velocidadCpuGhz,
                tecnologiaRam,
                capacidadRamGb,
                tecnologiaDisco,
                capacidadDiscoGb,
                numPuertosUsb,
                numPuertosHdmi,
                marcaMonitor,
                pulgadasMonitor,
                precio
        );
    }
}
