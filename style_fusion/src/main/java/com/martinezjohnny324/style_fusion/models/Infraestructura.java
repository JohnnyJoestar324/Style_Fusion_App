package com.martinezjohnny324.style_fusion.models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
public class Infraestructura {
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column (nullable = false)
private String nombreServicios;
@Column (nullable = false)
private String proveedor;
@Column(nullable = false)
private String plan;
@Column(nullable = false)
private BigDecimal costoMensual;
@Column(nullable = false)
private String moneda;
@Column(nullable = false)
private boolean activo;
@Column(nullable = false)
private String notas;
@ManyToOne 
@JoinColumn (name = "id_categoria", nullable = false)
private Categoria categoria;



public Infraestructura() {
}


public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public String getNombreServicios() {
    return nombreServicios;
}
public void setNombreServicios(String nombreServicios) {
    this.nombreServicios = nombreServicios;
}
public String getProveedor() {
    return proveedor;
}
public void setProveedor(String proveedor) {
    this.proveedor = proveedor;
}
public String getPlan() {
    return plan;
}
public void setPlan(String plan) {
    this.plan = plan;
}
public BigDecimal getCostoMensual() {
    return costoMensual;
}
public void setCostoMensual(BigDecimal costoMensual) {
    this.costoMensual = costoMensual;
}
public String getMoneda() {
    return moneda;
}
public void setMoneda(String moneda) {
    this.moneda = moneda;
}
public boolean isActivo() {
    return activo;
}
public void setActivo(boolean activo) {
    this.activo = activo;
}
public String getNotas() {
    return notas;
}
public void setNotas(String notas) {
    this.notas = notas;
}
public Categoria getCategoria() {
    return categoria;
}
public void setCategoria(Categoria categoria) {
    this.categoria = categoria;
}



}
