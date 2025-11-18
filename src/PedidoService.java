public class PedidoService {
    public double processarPedido(double valor, int tipo, int qtd, double taxa, boolean clienteVip) {
        //calcula valor bruto
        double v = valor * qtd;

        //aplica taxa
        v = v + taxa;

        //aplica desconto se vip
        if (clienteVip == true) {
            v = v - (v * 0.1);
        }
        //tipo 1 recebe desconto especial
        //tipo 2 recebe acréscimo especial
        if (tipo == 1){
            v = v - (v * 0.05);
        } else if (tipo == 2) {
            v = v - (v * 0.05);
        }

        //imprime resultado
        System.out.println("Valor final do pedido: " + v);

        return v;
    }
}
