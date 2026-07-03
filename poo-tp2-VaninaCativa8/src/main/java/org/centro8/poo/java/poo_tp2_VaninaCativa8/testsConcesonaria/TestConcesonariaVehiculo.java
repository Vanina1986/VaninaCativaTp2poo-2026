package org.centro8.poo.java.poo_tp2_VaninaCativa8.testsConcesonaria;

import java.util.ArrayList;
import java.util.List;

import org.centro8.poo.java.poo_tp2_VaninaCativa8.InterfaceVehiculos.Concesonaria;
import org.centro8.poo.java.poo_tp2_VaninaCativa8.InterfaceVehiculos.IMetodosConcesonaria;
import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.Auto;
import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria.Moto;
import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria.Vehiculo;

public class TestConcesonariaVehiculo {
    public static void main(String[] args) {
        List<Vehiculo> listaVehiculos = new ArrayList<>();
        listaVehiculos.add(new Auto("Peugeot", "206", 4, 200000));
        listaVehiculos.add(new Moto("Honda", "Titan", "125c", 60000));
        listaVehiculos.add(new Auto("Peugeot", "208", 5, 250000));
        listaVehiculos.add(new Moto("Yamaha", "YBR,", "160c", 80550.50));
        listaVehiculos.forEach(System.out::println);
        Concesonaria concesonaria = new Concesonaria();
         
        
        System.out.println();
        System.out.println("=====================================");
        System.out.println();
        concesonaria.buscarMasCaro(listaVehiculos);
        concesonaria.buscarMasBarato(listaVehiculos);
        concesonaria.buscarVehiculoConY(listaVehiculos);
        System.out.println();
        System.out.println("======================================");
        System.out.println();
        concesonaria.ordenarMayorMenor(listaVehiculos);
        System.out.println("======================================");
        System.out.println();
        concesonaria.ordenarOrdenNatural(listaVehiculos);
    }
}