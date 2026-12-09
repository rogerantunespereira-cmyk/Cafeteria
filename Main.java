public class Main { 
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("João", "Joao@gmail.com", "Rua das Flores 123");
        Cliente cliente2 = new Cliente("Maria", "Maria@gmail.com", "Avenida Brasil 456");
        Cliente cliente3 = new Cliente("Pedro", "Pedro@gmail.com", "Travessa das Rosas 789");
        Cliente cliente4 = new Cliente("Ana", "Ana@gmail.com", "Praça da Sé 10");
        Cliente cliente5 = new Cliente("Lucas", "Lucas@gmail.com", "Alameda dos Anjos 11");
        Cliente cliente6 = new Cliente("Carla", "Carla@gmail.com", "Largo da Paz 13");


        Produtos produto1 = new Produtos("Pastel", 9.99, "10");
        Produtos produto2 = new Produtos("Coxinha", 4.99, "20");
        Produtos produto3 = new Produtos("Croissant", 12.99, "10");
        Produtos produto4 = new Produtos("Pão de Queijo", 6.99, "15");
        Produtos produto5 = new Produtos("Empada", 7.99, "25");
        Produtos produto6 = new Produtos("Torta", 19.99, "5");
        Produtos produto8 = new Produtos("Bolo", 29.99, "3");
        Produtos produto9 = new Produtos("Quiche", 14.99, "8");
        Produtos produto10 = new Produtos("Pão Francês", 0.99, "50");
        Produtos produto11 = new Produtos("Pão Integral", 1.99, "30");
        Produtos produto12 = new Produtos("Pão de Forma", 2.99, "20");
        Produtos produto13 = new Produtos("Sonho", 3.99, "15");

        Mesas mesa1 = new Mesas(1, true);
        Mesas mesa2 = new Mesas(2, false);
        Mesas mesa3 = new Mesas(3, true);
        Mesas mesa4 = new Mesas(4, false);
        Mesas mesa5 = new Mesas(5, true);
        Mesas mesa6 = new Mesas(6, true);

        Mesas[] mesas = { mesa1, mesa2, mesa3, mesa4, mesa5, mesa6 };

        try {
            Mesas mesaReservada1 = Mesas.reservarMesa(mesas);
            Mesas mesaReservada2 = Mesas.reservarMesa(mesas);
            Mesas mesaReservada3 = Mesas.reservarMesa(mesas);
            Mesas mesaReservada4 = Mesas.reservarMesa(mesas);

            System.out.println("Mesas reservadas: "
                + mesaReservada1.getNumero() + ", "
                + mesaReservada2.getNumero() + ", "
                + mesaReservada3.getNumero() + ", "
                + mesaReservada4.getNumero());

            Mesas.reservarMesa(mesas);
        } catch (MesasOcupadasException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }

        Reserva reserva1 = new Reserva(mesa2, cliente1, 1);
        Reserva reserva2 = new Reserva(mesa4, cliente2, 2);

        Estoque estoque1 = new Estoque(produto1, 10, "Fornecedor 001");
        Estoque estoque2 = new Estoque(produto2, 20, "Fornecedor 002");
        Estoque estoque3 = new Estoque(produto3, 10, "Fornecedor 003");
        Estoque estoque4 = new Estoque(produto4, 15, "Fornecedor 004");
        Estoque estoque5 = new Estoque(produto5, 25, "Fornecedor 005");
        Estoque estoque6 = new Estoque(produto6, 5, "Fornecedor 006");
        Estoque estoque8 = new Estoque(produto8, 3, "Fornecedor 007");
        Estoque estoque9 = new Estoque(produto9, 8, "Fornecedor 008");
        Estoque estoque10 = new Estoque(produto10, 50, "Fornecedor 009");
        Estoque estoque11 = new Estoque(produto11, 30, "Fornecedor 010");
        Estoque estoque12 = new Estoque(produto12, 20, "Fornecedor 011");
        Estoque estoque13 = new Estoque(produto13, 15, "Fornecedor 012");

        Pedidos pedido1 = new Pedidos(cliente1, produto8);
        Pedidos pedido2 = new Pedidos(cliente2, produto12);
        Pedidos pedido3 = new Pedidos(cliente3, produto10);
        Pedidos pedido4 = new Pedidos(cliente4, produto11);
        Pedidos pedido5 = new Pedidos(cliente5, produto3);
        Pedidos pedido6 = new Pedidos(cliente6, produto13);


        Motoboy motoboy1 = new Motoboy("Carlos", "123456789", 01);
        Motoboy motoboy2 = new Motoboy("Fernanda", "987654321", 02);
        Motoboy motoboy3 = new Motoboy("Rafael", "456789123", 03);

        Entregas entrega1 = null;
        Entregas entrega2 = null;
        Entregas entrega3 = null;

        try {
            entrega1 = new Entregas(cliente1, produto8, pedido1, motoboy1);
            entrega2 = new Entregas(cliente2, produto12, pedido2, motoboy2);
            entrega3 = new Entregas(cliente3, produto10, pedido3, motoboy3);
        } catch (MotoboyOcupadoException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }

        Entregas entregaOcupada = null;

        try {
            entregaOcupada = new Entregas(cliente4, produto11, pedido4, motoboy1);
            entregaOcupada.exibirEntrega();
        } catch (MotoboyOcupadoException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }


        System.out.println("======== CLIENTES ========" + "\n");
        cliente1.exibirCliente();
        cliente2.exibirCliente();
        cliente3.exibirCliente();
        cliente4.exibirCliente();
        cliente5.exibirCliente();
        cliente6.exibirCliente();

        System.out.println("======== MESAS ========" + "\n");
        mesa1.exibirMesa();
        mesa2.exibirMesa();
        mesa3.exibirMesa();
        mesa4.exibirMesa();
        mesa5.exibirMesa();
        mesa6.exibirMesa();

        System.out.println("======== RESERVAS ========" + "\n");
        reserva1.exibirReservas();
        reserva2.exibirReservas();

        System.out.println("======== PRODUTOS ========" + "\n");
        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();
        produto4.exibirProduto();
        produto5.exibirProduto();
        produto6.exibirProduto();
        produto8.exibirProduto();
        produto9.exibirProduto();
        produto10.exibirProduto();
        produto11.exibirProduto();
        produto12.exibirProduto();
        produto13.exibirProduto();

        System.out.println("======== ESTOQUE ========" + "\n");
        estoque1.exibirEstoque();
        estoque2.exibirEstoque();
        estoque3.exibirEstoque();
        estoque4.exibirEstoque();
        estoque5.exibirEstoque();
        estoque6.exibirEstoque();
        estoque8.exibirEstoque();
        estoque9.exibirEstoque();
        estoque10.exibirEstoque();
        estoque11.exibirEstoque();
        estoque12.exibirEstoque();
        estoque13.exibirEstoque();

        System.out.println("======== PEDIDOS ========" + "\n");
        pedido1.exibirPedido();
        pedido2.exibirPedido();
        pedido3.exibirPedido();
        pedido4.exibirPedido();
        pedido5.exibirPedido();
        pedido6.exibirPedido();

        System.out.println("======== ENTREGAS ========" + "\n");
        entrega1.exibirEntrega();
        entrega2.exibirEntrega();
        entrega3.exibirEntrega();


        System.out.println("======== MOTOBOYS ========" + "\n");
        motoboy1.exibirMotoboy();
        motoboy2.exibirMotoboy();
        motoboy3.exibirMotoboy();


    }
}
