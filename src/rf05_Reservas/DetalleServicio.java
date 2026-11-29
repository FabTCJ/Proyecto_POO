/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rf05_Reservas;

import RF04_ServiciosYPaquetes.Cobrable;

/**
 *
 * @author Giannis
 */
public class DetalleServicio 
{
    private Cobrable item;
    private int cantidad;

    public DetalleServicio(Cobrable item, int cantidad) {
        // registra el servicio y/o paquete, y su cantidad
        this.item = item;
        this.cantidad = cantidad;
    }
    
    public float getSubtotal()
    {
        return item.getPrecioU() * cantidad;
    }

    public Cobrable getItem() {
        return item;
    }

    public int getCantidad() {
        return cantidad;
    }
    
}
