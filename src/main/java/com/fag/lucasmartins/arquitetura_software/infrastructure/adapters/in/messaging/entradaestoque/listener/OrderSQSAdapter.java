package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.entradaestoque.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fag.lucasmartins.arquitetura_software.application.services.EstoqueService;
import com.fag.lucasmartins.arquitetura_software.core.domain.commands.AdicionarEstoqueCommand; // <--- Import corrigido com o caminho real!
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.entradaestoque.dto.OrderEventDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.entradaestoque.dto.OrderItemEventDTO;

import io.awspring.cloud.sqs.annotation.SqsListener;

// @Component
public class OrderSQSAdapter {

    private static final Logger log = LoggerFactory.getLogger(OrderSQSAdapter.class);

    private final EstoqueService estoqueService;

    public OrderSQSAdapter(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @SqsListener("T04N_RAFAEL_PEREIRA_SILVA.fifo")
    public void receiveMessage(OrderEventDTO orderEvent) {
        
        log.info("====== Mensagem recebida com sucesso da AWS SQS! ======");
        log.info("Processando pedido do cliente ID: {}", orderEvent.getCustomerId());
        log.info("Origem do Pedido: {}", orderEvent.getOrigin());
        
        // Percorrendo todos os produtos que vieram na mensagem
        for (OrderItemEventDTO item : orderEvent.getOrderItems()) {
            
            // Montando o Command com os dados que vieram do JSON
            AdicionarEstoqueCommand command = new AdicionarEstoqueCommand(
                item.getSku(),     
                item.getAmount()   
            );
            
            // Enviando para a Service salvar no banco (usando o seu método exato)
            this.estoqueService.adicinarEstoque(command);
            
            log.info("Item SKU {} com quantidade {} adicionado ao estoque.", item.getSku(), item.getAmount());
        }
        
        log.info("====== ESTOQUE ATUALIZADO COM SUCESSO ======");
    }
}