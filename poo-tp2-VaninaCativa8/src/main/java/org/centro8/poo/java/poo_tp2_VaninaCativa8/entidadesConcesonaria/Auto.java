package org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria;

import java.text.DecimalFormat;

import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria.Vehiculo;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Setter
@ToString(callSuper = true)
@Getter
@EqualsAndHashCode(callSuper = true)


public class Auto extends Vehiculo {
    private int puerta;

    public Auto(String marca, String modelo, int puerta,double precio) {
        super(marca, modelo, precio);
        this.puerta = puerta;
    }

   

}
