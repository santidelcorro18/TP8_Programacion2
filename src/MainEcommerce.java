/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author santino
 */
public class MainEcommerce {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Ismael");

        Pedido pedido = new Pedido(cliente);

        pedido.agregarProducto(new Producto("Mouse", 8000));
        pedido.agregarProducto(new Producto("Auriculares", 15000));

        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + total);

        TarjetaCredito tarjeta = new TarjetaCredito();
        double totalConDesc = tarjeta.aplicarDescuento(total);
        tarjeta.procesarPago(totalConDesc);

        pedido.cambiarEstado("Pagado");
        pedido.cambiarEstado("Enviado");
    }
}
