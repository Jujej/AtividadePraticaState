
package orderstate;

public class EnviadoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Pedido já foi pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Pedido já foi enviado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Pedido entregue ao cliente.");
        order.setState(new EntregueState());
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Não é possível cancelar um pedido que já foi enviado.");
    }
}
