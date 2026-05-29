package com.financeiro.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${queue.req.resumo.carteira}")
    private String queueReqResumoCarteira;

    @Value("${queue.resp.resumo.carteira}")
    private String queueRespResumoCarteira;

    @Value("${queue.req.consulta.titulos}")
    private String queueReqConsultaTitulos;

    @Value("${queue.resp.consulta.titulos}")
    private String queueRespConsultaTitulos;

    @Bean
    public Queue reqResumoCarteiraQueue() {
        return new Queue(queueReqResumoCarteira, true);
    }

    @Bean
    public Queue respResumoCarteiraQueue() {
        return new Queue(queueRespResumoCarteira, true);
    }

    @Bean
    public Queue reqConsultaTitulosQueue() {
        return new Queue(queueReqConsultaTitulos, true);
    }

    @Bean
    public Queue respConsultaTitulosQueue() {
        return new Queue(queueRespConsultaTitulos, true);
    }
}
