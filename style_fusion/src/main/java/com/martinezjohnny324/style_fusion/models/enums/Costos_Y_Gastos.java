package com.martinezjohnny324.style_fusion.models.enums;

public enum Costos_Y_Gastos {

    COSTO("Costo"),
    GASTO("Gasto");


   private final String Clasificacion;

   Costos_Y_Gastos(String Clasificacion){
    this.Clasificacion = Clasificacion;
   }

   public String getClasificacion() {
    return Clasificacion;
}

   
}