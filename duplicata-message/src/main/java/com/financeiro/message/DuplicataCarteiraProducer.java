package com.financeiro.message;

import com.financeiro.dto.ResumoCarteiraDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DuplicataCarteiraProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${queue.resp.resumo.carteira}")
    private String queueRespResumoCarteira;

    public void enviarResumo(ResumoCarteiraDTO resumo) {
        String mensagem = formatarMensagemPosicional(resumo);
        rabbitTemplate.convertAndSend(queueRespResumoCarteira, mensagem);
    }

    private String formatarMensagemPosicional(ResumoCarteiraDTO resumo) {
        StringBuilder sb = new StringBuilder();
        
        // CPF_CNPJ 14 caracteres
        sb.append(padLeft(resumo.getCpfCnpj(), 14, '0'));
        
        // NOME Cedente 40 caracteres
        sb.append(padRight(resumo.getNomeCedente(), 40, ' '));
        
        // Valor Total Duplicatas 12 digitos (10 inteiros e 2 decimais)
        sb.append(formatBigDecimal(resumo.getValorTotalDuplicatas(), 12));
        
        // Qtde Total Duplicatas 4 digitos
        sb.append(padLeft(String.valueOf(resumo.getQtdTotalDuplicatas()), 4, '0'));
        
        // Valor Total Protestadas 12 digitos
        sb.append(formatBigDecimal(resumo.getValorTotalProtestadas(), 12));
        
        // Valor Total Baixadas 12 digitos
        sb.append(formatBigDecimal(resumo.getValorTotalBaixadas(), 12));
        
        // Valor Total Vencidas 12 digitos
        sb.append(formatBigDecimal(resumo.getValorTotalVencidas(), 12));
        
        // Valor Total Pagas 12 digitos
        sb.append(formatBigDecimal(resumo.getValorTotalPagas(), 12));
        
        return sb.toString();
    }

    private String padLeft(String input, int length, char padChar) {
        if (input == null) input = "";
        if (input.length() >= length) return input.substring(0, length);
        return String.format("%" + length + "s", input).replace(' ', padChar);
    }

    private String padRight(String input, int length, char padChar) {
        if (input == null) input = "";
        if (input.length() >= length) return input.substring(0, length);
        return String.format("%-" + length + "s", input).replace(' ', padChar);
    }

    private String formatBigDecimal(BigDecimal value, int length) {
        if (value == null) value = BigDecimal.ZERO;
        // Multiply by 100 to remove decimal point (assuming 2 decimal places)
        long longValue = value.multiply(new BigDecimal("100")).longValue();
        return padLeft(String.valueOf(longValue), length, '0');
    }
}
