package org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
@ToString(callSuper = true)
//llama a todos los constructores de la clase padre 
//vehiculos gracias a callSuper
@Getter

@EqualsAndHashCode(callSuper = true)
//
public class Moto extends Vehiculo {
    //extends =extiende de la clase Vehiculo
    private String cilindrada;

    public Moto(String marca, String modelo, String cilindrada,double precio) {
        super(marca, modelo, precio);
        this.cilindrada = cilindrada;
    }

}
