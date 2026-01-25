package com.labflow.api.service;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.labflow.api.model.Atendimento;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class RelatorioService {

    public byte[] gerarProtocoloAtendimento(Atendimento atendimento) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Título e Estilo
            document.add(new Paragraph("FLOWLAB - GESTÃO LABORATORIAL").setBold().setFontSize(20));
            document.add(new Paragraph("PROTOCOLO DE RETIRADA DE EXAMES").setFontSize(14));
            document.add(new Paragraph("------------------------------------------------------------------"));

            // Dados do Paciente
            document.add(new Paragraph("ATENDIMENTO: #" + atendimento.getId()));
            document.add(new Paragraph("PACIENTE: " + atendimento.getPaciente().getNome()));
            document.add(new Paragraph("DATA DE ABERTURA: " + atendimento.getDataHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));
            document.add(new Paragraph("\n"));

            // Tabela de Exames
            document.add(new Paragraph("EXAMES SOLICITADOS:").setBold());
            Table table = new Table(1); // 1 coluna larga
            table.setWidth(500);

            atendimento.getItens().forEach(item -> {
                table.addCell(item.getExame().getMnemonico() + " - " + item.getExame().getNome());
            });
            document.add(table);

            String dataPrevista = atendimento.getDataHora().plusDays(3).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            document.add(new Paragraph("\n"));
            document.add(new Paragraph("DATA PREVISTA DE ENTREGA: " + dataPrevista).setBold().setFontSize(14));
            document.add(new Paragraph("\nPara consultar seu resultado, acesse nosso portal com o número do atendimento."));

            document.add(new Paragraph("\n\n\n__________________________________________"));
            document.add(new Paragraph("Assinatura do Paciente"));

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Falha ao gerar o documento PDF", e);
        }

        return out.toByteArray();
    }
}