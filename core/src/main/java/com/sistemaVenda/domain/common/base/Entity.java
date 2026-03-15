package com.sistemaVenda.domain.common.base;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public abstract class Entity {

    private UUID id;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public Entity() {
        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDateTime.now();
    }

    public Entity(UUID id){
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    protected void setDataAtualizacao(){
        this.dataAtualizacao = LocalDateTime.now();
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + Objects.hashCode(this.id);
        hash = 29 * hash + Objects.hashCode(this.dataCriacao);
        hash = 29 * hash + Objects.hashCode(this.dataAtualizacao);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Entity other = (Entity) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.dataCriacao, other.dataCriacao)) {
            return false;
        }
        return Objects.equals(this.dataAtualizacao, other.dataAtualizacao);
    }

}
