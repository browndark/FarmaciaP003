package com.brunodc.medsfx.controller;
import com.brunodc.medsfx.model.Medicamento;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MedicamentoController {
    private final ObservableList<Medicamento> itens = FXCollections.observableArrayList();

    public MedicamentoController() {
        // seed mínimo para aparecer algo na tabela
        var m1 = new Medicamento("ABC1234", "Paracetamol 750mg");
        var m2 = new Medicamento("XYZ9876", "Amoxicilina 500mg");
        itens.addAll(m1, m2);
    }

    public ObservableList<Medicamento> getItens() {
        return itens;
    }

    // v0: operações básicas na memória (CSV virá no branch 2)
    public void adicionar(Medicamento m) {
        itens.add(m);
    }

    public boolean removerPorCodigo(String codigo) {
        return itens.removeIf(m -> m.getCodigo() != null && m.getCodigo().equalsIgnoreCase(codigo));
    }

    public Medicamento buscarPorCodigo(String codigo) {
        return itens.stream()
                .filter(m -> m.getCodigo() != null && m.getCodigo().equalsIgnoreCase(codigo))
                .findFirst().orElse(null);
    }
}
