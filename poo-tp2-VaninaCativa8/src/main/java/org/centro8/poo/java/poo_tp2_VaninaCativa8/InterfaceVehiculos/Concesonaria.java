package org.centro8.poo.java.poo_tp2_VaninaCativa8.InterfaceVehiculos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.Auto;
import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria.Moto;
import org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria.Vehiculo;

public class Concesonaria implements IMetodosConcesonaria {
  @Override
  public void buscarMasBarato(List<Vehiculo> listaVehiculos) {
    double precioBarato = listaVehiculos //se guarda precio barato en una variable
        .stream()
        .min(Comparator.comparingDouble(Vehiculo::getPrecio))
        .get()
        .getPrecio();//se obtiene el precio minimo
    listaVehiculos
        .stream()
        .filter(v -> v.getPrecio() == precioBarato)//se utiliza la variable generada y se compara
        .forEach(System.out::println);
  }

  public void buscarMasCaro(List<Vehiculo> listaVehiculos) {
    System.out.println("Vehiculo Más Caro");
    double precioCaro = listaVehiculos
        .stream()
        .max(Comparator.comparingDouble(Vehiculo::getPrecio))
        .get()//se obtiene el valor del objeto opcional ( clase Vehiculo)
        .getPrecio();//se obtiene el precio de Vehiculo que vino del opcional
    listaVehiculos
        .stream()
        .filter(v -> v.getPrecio() == precioCaro)
        .forEach(System.out::println);
  }
//opcional clase contenedora que pudo haber un valor o puede no haberlo




  @Override
  public void buscarVehiculoConY(List<Vehiculo> listaVehiculos) {
    System.out.println("vehiculo que contiene la 'Y' ");
    listaVehiculos
        .stream()
        .filter(l -> ((String) l.getMarca()).toUpperCase().contains("Y"))//filtrara de la lista el string
         //de la listaVehiculos dara la marca que contenga la letra mayuscula Y
        .forEach(System.out::println);//resultado de expresion booleana
  }

  @Override
  public void ordenarMayorMenor(List<Vehiculo> listaVehiculos) {
    System.out.println("Vehiculos ordenados de mayor a menor");
    listaVehiculos.stream()
        .sorted(Comparator.comparingDouble(Vehiculo::getPrecio).reversed())
        //comoaringDouble se utiliza para numeros
        .forEach(System.out::println);
  }

  @Override
  public void ordenarOrdenNatural(List<Vehiculo> listaVehiculos) {
    System.out.println("Vehiculos ordenados por orden natural(marca, modelo, precio)");
     listaVehiculos.stream()
            .sorted(Comparator.comparing(Vehiculo::getMarca)
                              .thenComparing(Vehiculo::getModelo)//se utiliza para definir criterios de ordenamiento adicional
                              .thenComparingDouble(Vehiculo::getPrecio))//thenComparingDouble precio es tipo decimal
            .forEach(System.out::println);
   
}

 
}