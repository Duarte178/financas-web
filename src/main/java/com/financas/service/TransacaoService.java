package com.financas.service;

import com.financas.model.Transacao;
import com.financas.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@Service
public class TransacaoService {

    private final TransacaoRepository repo;

    public TransacaoService(TransacaoRepository repo) {
        this.repo = repo;
    }

    public List<Transacao> listarTodas() {
        return repo.findAllByOrderByDataDesc();
    }

    public Transacao buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Não encontrada"));
    }

    public void salvar(Transacao t) {
        repo.save(t);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }

    public BigDecimal totalReceitas() {
        return repo.totalReceitas();
    }

    public BigDecimal totalDespesas() {
        return repo.totalDespesas();
    }

    public BigDecimal saldo() {
        return totalReceitas().subtract(totalDespesas());
    }

    public BigDecimal taxaPoupanca() {
        BigDecimal receitas = totalReceitas();
        if (receitas.compareTo(BigDecimal.ZERO) == 0) return BigDecimal.ZERO;
        return saldo().divide(receitas, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(1, RoundingMode.HALF_UP);
    }

    public Map<String, BigDecimal> gastosPorCategoria() {
        Map<String, BigDecimal> mapa = new LinkedHashMap<>();
        repo.findByTipo(Transacao.Tipo.DESPESA).forEach(t -> {
            String cat = t.getCategoria() != null ? t.getCategoria().name() : "OUTRO";
            mapa.merge(cat, t.getValor(), BigDecimal::add);
        });
        return mapa;
    }
}
