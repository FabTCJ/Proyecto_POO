/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package RF04_ServiciosYPaquetes;

/**
 *
 * @author Giannis
 */
public interface Cobrable 
{
    String getNombre();
    float getPrecioU();
    
    boolean stockDispo(int cantidad);
    void descontarStock(int cantidad);
}
