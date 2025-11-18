public class PedidoServiceRefatorado {
        private double descontoVip = 0.10;
        private double desconto = 0.05;
        private double acrescimo = 0.05;

        public double processarPedido(double valor, int tipo, int qtd, double taxa, boolean clienteVip) {

            double valorFinal = valor * qtd;
            valorFinal += taxa;

            if (clienteVip) {
                valorFinal -= valorFinal * descontoVip;
            }

            if (tipo == 1) {
                valorFinal -= valorFinal * desconto;
            } else if (tipo == 2) {
                valorFinal += valorFinal * acrescimo;
            }

            System.out.println("Valor final do pedido: " + valorFinal);

            return valorFinal;
        }
}
