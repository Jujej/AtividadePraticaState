
package orderstate;

public class NovoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento confirmado. Pedido agora está Pago.");
        order.setState(new PagoState());
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Não é possível enviar um pedido que ainda não foi pago.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Não é possível entregar um pedido que ainda não foi pago.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado.");
        order.setState(new CanceladoState());
    }
}
