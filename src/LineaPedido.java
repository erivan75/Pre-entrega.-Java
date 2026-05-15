public class LineaPedido {
    public Producto producto;
    public int cantidad;      
    public LineaPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }
}