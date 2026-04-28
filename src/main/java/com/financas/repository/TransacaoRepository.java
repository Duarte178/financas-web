package com.financas.repository;

import com.financas.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findAllByOrderByDataDesc();

    List<Transacao> findByTipo(Transacao.Tipo tipo);

    @Query("SELECT COALESCE(SUM(t.valor),0) FROM Transacao t WHERE t.tipo = 'RECEITA'")
    BigDecimal totalReceitas();

    @Query("SELECT COALESCE(SUM(t.valor),0) FROM Transacao t WHERE t.tipo = 'DESPESA'")
    BigDecimal totalDespesas();
}
