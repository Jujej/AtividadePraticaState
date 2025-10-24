
package orderstate;

public class EntregueState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Pedido já foi pago e entregue.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Pedido já foi entregue.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Pedido já foi entregue.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Não é possível cancelar um pedido já entregue.");
    }
}
