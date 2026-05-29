package com.financeiro.message;

import com.financeiro.dto.ResumoCarteiraDTO;
import com.financeiro.service.DuplicataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DuplicataCarteiraConsumer {

    public static final String RESUMO_CARTEIRA = "RESUMO_CARTEIRA";
    private final DuplicataService duplicataService;
    private final DuplicataCarteiraProducer duplicataCarteiraProducer;

    @RabbitListener(queues = "${queue.req.resumo.carteira}")
    public void receberSolicitacaoResumo(String mensagem) {
        log.info("Mensagem recebida: [{}] Tamanho:[{}]", mensagem, mensagem.length());
        
        try {
            // Limpeza de caracteres especiais (aspas e colchetes) que podem vir de ferramentas de teste ou JSON
            String tmpMensagem = limparMensagem(mensagem);

            if (tmpMensagem.length() < 29) {
                log.error("Mensagem inválida: {}", mensagem);
                throw new IllegalArgumentException("Mensagem de Resumo Carteira inválida.");
            }

            //00071369860106RESUMO_CARTEIRA
            String cpfCnpj = tmpMensagem.substring(0, 14).trim();
            String tipoConsulta =  tmpMensagem.substring(14, 29).trim();

            log.info("Processando consulta de resumo para CPF/CNPJ: [{}] TipoConsulta: [{}]", cpfCnpj, tipoConsulta);

            if (RESUMO_CARTEIRA.equals(tipoConsulta)) {
                ResumoCarteiraDTO resumo = duplicataService.obterResumoCarteira(cpfCnpj);
                duplicataCarteiraProducer.enviarResumo(resumo);
                log.info("Resumo enviado para CPF/CNPJ: {}", cpfCnpj);
            } else {
                log.warn("Tipo de consulta desconhecido: {}", tipoConsulta);
            }
            
        } catch (Exception e) {
            log.error("Erro ao processar mensagem: [{}]. Detalhes: ", mensagem, e);
        }
    }

    private String limparMensagem(String mensagem) {
        String retorno = mensagem.trim();
        if (retorno.startsWith("[") && retorno.endsWith("]")) {
            retorno = retorno.substring(1, retorno.length() - 1).trim();
        }
        if (retorno.startsWith("\"") && retorno.endsWith("\"")) {
            retorno = retorno.substring(1, retorno.length() - 1).trim();
        }
        return retorno;
    }
}
