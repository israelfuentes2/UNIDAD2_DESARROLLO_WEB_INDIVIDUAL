
package com.cea.hexagonal.adapter.database;

import jakarta.persistence.*;

/**
 * Entidad JPA que representa la tabla 'computadores' en la base de datos.
 * Esta clase pertenece a la capa de infraestructura (adaptador de salida).
 */
@Entity
@Table(name = "computadores")
public class ComputadorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;
    private String categoria;
    private String marcaCpu;
    private double velocidadCpuGhz;
    private String tecnologiaRam;
    private int capacidadRamGb;
    private String tecnologiaDisco;
    private int capacidadDiscoGb;
    private int numPuertosUsb;
    private int numPuertosHdmi;
    private String marcaMonitor;
    private double pulgadasMonitor;
    private double precio;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getMarcaCpu() { return marcaCpu; }
    public void setMarcaCpu(String marcaCpu) { this.marcaCpu = marcaCpu; }
    public double getVelocidadCpuGhz() { return velocidadCpuGhz; }
    public void setVelocidadCpuGhz(double velocidadCpuGhz) { this.velocidadCpuGhz = velocidadCpuGhz; }
    public String getTecnologiaRam() { return tecnologiaRam; }
    public void setTecnologiaRam(String tecnologiaRam) { this.tecnologiaRam = tecnologiaRam; }
    public int getCapacidadRamGb() { return capacidadRamGb; }
    public void setCapacidadRamGb(int capacidadRamGb) { this.capacidadRamGb = capacidadRamGb; }
    public String getTecnologiaDisco() { return tecnologiaDisco; }
    public void setTecnologiaDisco(String tecnologiaDisco) { this.tecnologiaDisco = tecnologiaDisco; }
    public int getCapacidadDiscoGb() { return capacidadDiscoGb; }
    public void setCapacidadDiscoGb(int capacidadDiscoGb) { this.capacidadDiscoGb = capacidadDiscoGb; }
    public int getNumPuertosUsb() { return numPuertosUsb; }
    public void setNumPuertosUsb(int numPuertosUsb) { this.numPuertosUsb = numPuertosUsb; }
    public int getNumPuertosHdmi() { return numPuertosHdmi; }
    public void setNumPuertosHdmi(int numPuertosHdmi) { this.numPuertosHdmi = numPuertosHdmi; }
    public String getMarcaMonitor() { return marcaMonitor; }
    public void setMarcaMonitor(String marcaMonitor) { this.marcaMonitor = marcaMonitor; }
    public double getPulgadasMonitor() { return pulgadasMonitor; }
    public void setPulgadasMonitor(double pulgadasMonitor) { this.pulgadasMonitor = pulgadasMonitor; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}
