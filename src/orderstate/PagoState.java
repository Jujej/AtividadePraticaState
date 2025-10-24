
package orderstate;

public class PagoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Pedido já foi pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Pedido enviado.");
        order.setState(new EnviadoState());
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Não é possível entregar um pedido que ainda não foi enviado.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado e reembolso iniciado.");
        order.setState(new CanceladoState());
    }
}
