
import java.util.ArrayList;

public class Pedido {
    private static int contadorPedido = 1;
    private int idPedido;
    private ArrayList<LineaPedido> lineas;
    private double total;

    public Pedido() {
        this.idPedido = contadorPedido++;
        this.lineas = new ArrayList<>();
        this.total = 0;
    }

    public void agregarProducto(Producto p, int cant) {
        lineas.add(new LineaPedido(p, cant));
        total += p.getPrecio() * cant;
    }

    public void mostrarPedido() {
        System.out.println("Pedido #" + idPedido + " - Total: $" + total);
        for (LineaPedido lp : lineas) {
            System.out.println("  -> " + lp.producto.getNombre() + " x" + lp.cantidad);
        }
    }
}
