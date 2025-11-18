package com.cea.hexagonal.domain;

public class Computador {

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

    public Computador(Long id, String marca, String categoria, String marcaCpu, double velocidadCpuGhz,
                      String tecnologiaRam, int capacidadRamGb, String tecnologiaDisco, int capacidadDiscoGb,
                      int numPuertosUsb, int numPuertosHdmi, String marcaMonitor, double pulgadasMonitor,
                      double precio) {
        this.id = id;
        this.marca = marca;
        this.categoria = categoria;
        this.marcaCpu = marcaCpu;
        this.velocidadCpuGhz = velocidadCpuGhz;
        this.tecnologiaRam = tecnologiaRam;
        this.capacidadRamGb = capacidadRamGb;
        this.tecnologiaDisco = tecnologiaDisco;
        this.capacidadDiscoGb = capacidadDiscoGb;
        this.numPuertosUsb = numPuertosUsb;
        this.numPuertosHdmi = numPuertosHdmi;
        this.marcaMonitor = marcaMonitor;
        this.pulgadasMonitor = pulgadasMonitor;
        this.precio = precio;
    }

    public Long getId() { return id; }
    public String getMarca() { return marca; }
    public String getCategoria() { return categoria; }
    public String getMarcaCpu() { return marcaCpu; }
    public double getVelocidadCpuGhz() { return velocidadCpuGhz; }
    public String getTecnologiaRam() { return tecnologiaRam; }
    public int getCapacidadRamGb() { return capacidadRamGb; }
    public String getTecnologiaDisco() { return tecnologiaDisco; }
    public int getCapacidadDiscoGb() { return capacidadDiscoGb; }
    public int getNumPuertosUsb() { return numPuertosUsb; }
    public int getNumPuertosHdmi() { return numPuertosHdmi; }
    public String getMarcaMonitor() { return marcaMonitor; }
    public double getPulgadasMonitor() { return pulgadasMonitor; }
    public double getPrecio() { return precio; }
}
