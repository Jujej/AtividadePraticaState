
package orderstate;

public class Main {
    public static void main(String[] args) {
        Order pedido = new Order();

        pedido.pagar();
        pedido.enviar();
        pedido.entregar();

        System.out.println("Tentando cancelar após entrega:");
        pedido.cancelar();
    }
}
