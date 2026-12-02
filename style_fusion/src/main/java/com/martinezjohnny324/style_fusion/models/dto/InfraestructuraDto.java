package com.martinezjohnny324.style_fusion.models.dto;

import java.math.BigDecimal;

public class InfraestructuraDto {
    private Long id;
    private String nombreServicios;
    private String proveedor;
    private String plan;
    private BigDecimal costoMensual;
    private String moneda;
    private boolean activo;
    private String notas;
    private Long id_categoria;
    private String nombreCategoria;

    public InfraestructuraDto(){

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
    public Long getId_categoria() {
        return id_categoria;
    }
    public void setId_categoria(Long id_categoria) {
        this.id_categoria = id_categoria;
    }



    public String getNombreCategoria() {
        return nombreCategoria;
    }



    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    

}
