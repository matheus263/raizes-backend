package com.raizes.backend.dto;

import java.time.LocalDateTime;

public class MensagemErroDTO {
    private String erro;
    private String mensagem;
    private Integer status;
    private String path;
    private LocalDateTime timestamp;

    public MensagemErroDTO(String erro, String mensagem, Integer status, String path, LocalDateTime timestamp) {
        this.erro = erro;
        this.mensagem = mensagem;
        this.status = status;
        this.path = path;
        this.timestamp = timestamp;
    }
    // getters
    public String getErro() { return erro; }
    public String getMensagem() { return mensagem; }
    public Integer getStatus() { return status; }
    public String getPath() { return path; }
    public LocalDateTime getTimestamp() { return timestamp; }
}