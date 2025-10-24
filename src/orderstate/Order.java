
package orderstate;

public class Order {
    private OrderState state;

    public Order() {
        this.state = new NovoState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void pagar() { state.pagar(this); }
    public void enviar() { state.enviar(this); }
    public void entregar() { state.entregar(this); }
    public void cancelar() { state.cancelar(this); }

    public OrderState getState() {
        return state;
    }
}
