package com.martinezjohnny324.style_fusion.models.dto;

import java.math.BigDecimal;

public class ReporteInfraestructuraDto {

private String nombre;
private Long CantidadServicios;
private Long CantidadCategorias;
private String moneda;
private BigDecimal costoTotal;
private BigDecimal totalProyeccionAnual;

public ReporteInfraestructuraDto(String nombre, Long cantidadServicios,Long CantidadCategorias,String moneda, BigDecimal costoTotal, BigDecimal totalProyeccionAnual) {
    this.nombre = nombre;
    this.CantidadServicios = cantidadServicios;
    this.CantidadCategorias = CantidadCategorias;
    this.moneda = moneda;
    this.costoTotal = costoTotal;
    this.totalProyeccionAnual = totalProyeccionAnual;
}

public ReporteInfraestructuraDto(){

}



public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public Long getCantidadServicios() {
    return CantidadServicios;
}

public void setCantidadServicios(Long cantidadServicios) {
    CantidadServicios = cantidadServicios;
}

public BigDecimal getTotalProyeccionAnual() {
    return totalProyeccionAnual;
}

public void setTotalProyeccionAnual(BigDecimal totalProyeccionAnual) {
    this.totalProyeccionAnual = totalProyeccionAnual;
}

public BigDecimal getCostoTotal() {
    return costoTotal;
}

public void setCostoTotal(BigDecimal costoTotal) {
    this.costoTotal = costoTotal;
}

public Long getCantidadCategorias() {
    return CantidadCategorias;
}

public void setCantidadCategorias(Long cantidadCategorias) {
    CantidadCategorias = cantidadCategorias;
}

public String getMoneda() {
    return moneda;
}

public void setMoneda(String moneda) {
    this.moneda = moneda;
}



}
