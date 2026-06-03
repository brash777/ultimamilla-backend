package com.ultimamilla.dto;

public class RutaOptimizadaDTO {
    private String origen;
    private String destino;
    private String distanciaTexto;
    private long distanciaMetros;
    private String duracionTexto;
    private long duracionSegundos;
    private String estado;

    public RutaOptimizadaDTO() {}
    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public String getDistanciaTexto() { return distanciaTexto; }
    public void setDistanciaTexto(String distanciaTexto) { this.distanciaTexto = distanciaTexto; }
    public long getDistanciaMetros() { return distanciaMetros; }
    public void setDistanciaMetros(long distanciaMetros) { this.distanciaMetros = distanciaMetros; }
    public String getDuracionTexto() { return duracionTexto; }
    public void setDuracionTexto(String duracionTexto) { this.duracionTexto = duracionTexto; }
    public long getDuracionSegundos() { return duracionSegundos; }
    public void setDuracionSegundos(long duracionSegundos) { this.duracionSegundos = duracionSegundos; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
