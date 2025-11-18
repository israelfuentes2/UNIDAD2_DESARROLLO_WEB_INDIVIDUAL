
package com.cea.hexagonal.adapter.rest;

import com.cea.hexagonal.domain.Computador;

/**
 * DTO de salida para la API REST. Facilita la serialización JSON hacia el cliente.
 */
public class ComputadorResponse {
    public Long id;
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

    public static ComputadorResponse fromDomain(Computador c) {
        ComputadorResponse r = new ComputadorResponse();
        r.id = c.getId();
        r.marca = c.getMarca();
        r.categoria = c.getCategoria();
        r.marcaCpu = c.getMarcaCpu();
        r.velocidadCpuGhz = c.getVelocidadCpuGhz();
        r.tecnologiaRam = c.getTecnologiaRam();
        r.capacidadRamGb = c.getCapacidadRamGb();
        r.tecnologiaDisco = c.getTecnologiaDisco();
        r.capacidadDiscoGb = c.getCapacidadDiscoGb();
        r.numPuertosUsb = c.getNumPuertosUsb();
        r.numPuertosHdmi = c.getNumPuertosHdmi();
        r.marcaMonitor = c.getMarcaMonitor();
        r.pulgadasMonitor = c.getPulgadasMonitor();
        r.precio = c.getPrecio();
        return r;
    }
}
