package org.centro8.poo.java.poo_tp2_VaninaCativa8.entidadesConcesonaria.collectionConcesonaria;

/*
 * import java.text.DecimalFormat;
 * import java.util.Comparator;
 * 
 * import lombok.AllArgsConstructor;
 * import lombok.EqualsAndHashCode;
 * import lombok.Getter;
 * import lombok.Setter;
 * 
 * @Getter
 * 
 * @Setter
 * 
 * @AllArgsConstructor
 * 
 * @EqualsAndHashCode
 * public abstract class Vehiculo implements Comparable<Vehiculo> {
 * private String marca;
 * private String modelo;
 * private double precio;
 * 
 
 * 
 * 
 * 
 * @Override
 * public String toString() {
 * DecimalFormat df = new DecimalFormat("#,##0.00");
 * return "marca" + marca+"precio"+df;
 * }
 * 
 * 
 * }
 */import java.text.DecimalFormat;
import java.util.Comparator;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public abstract class Vehiculo implements Comparable<Vehiculo> {
    // clase padre Vehiculo implementa la interfaz Comparable que se utilza para
    // establecer un orden natural entre objetos
    // al declaracer implement Comparable obliga a la clase Vehiculo a definir el
    // metodo compareTo()

    private final String marca;
    private final String modelo;
    private double precio;

    @Override
    public int compareTo(Vehiculo o) {
        //se utiliza el metodo compareTo de la clase String para comparar ambas representaciones
        return Comparator.comparing(Vehiculo::getMarca)
                .thenComparing(Vehiculo::getModelo)
                .thenComparing(Vehiculo::getPrecio)
                .compare(this, o);
    }
    
    //sobre escritura del metodo toString en cual se indicara el formato que debera verse al imprimir por consola

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("$#,##0.00");
        //decimal formal plantilla buscada en IA de google 
        //decimal formaal clase de java que permite dan formato a los numeros decimales
        return String.format("Vehiculo [Marca: %s, Modelo: %s, Precio:$ %s]",
                marca, modelo, df.format(precio));
    }
}