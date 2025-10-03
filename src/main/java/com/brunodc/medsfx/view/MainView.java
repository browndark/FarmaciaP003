package com.brunodc.medsfx.view;
import com.brunodc.medsfx.controller.MedicamentoController;
import com.brunodc.medsfx.model.Medicamento;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class MainView {
    private final BorderPane root = new BorderPane();
    private final MedicamentoController controller = new MedicamentoController();

    public MainView() {
        root.setTop(buildMenu());
        root.setCenter(buildTable());
        root.setBottom(buildForm());
        BorderPane.setMargin(root.getCenter(), new Insets(8));
    }

    public BorderPane getRoot() {
        return root;
    }

    private MenuBar buildMenu() {
        var menuArquivo = new Menu("Arquivo");
        var miSair = new MenuItem("Sair");
        miSair.setOnAction(e -> System.exit(0));
        menuArquivo.getItems().add(miSair);

        var menuAjuda = new Menu("Ajuda");
        var miSobre = new MenuItem("Sobre");
        miSobre.setOnAction(e -> new Alert(Alert.AlertType.INFORMATION,
                "MedsFX v0 • MVC • JavaFX").showAndWait());
        menuAjuda.getItems().add(miSobre);

        return new MenuBar(menuArquivo, menuAjuda);
    }

    private TableView<Medicamento> buildTable() {
        var table = new TableView<Medicamento>(controller.getItens());
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        var colCodigo = new TableColumn<Medicamento, String>("Código");
        colCodigo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getCodigo()));

        var colNome = new TableColumn<Medicamento, String>("Nome");
        colNome.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNome()));

        table.getColumns().addAll(colCodigo, colNome);
        return table;
    }

    private GridPane buildForm() {
        var grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(8));

        var tfCodigo = new TextField();
        var tfNome = new TextField();

        var btnAdd = new Button("Cadastrar");
        var btnDel = new Button("Excluir");

        btnAdd.setOnAction(e -> {
            var codigo = tfCodigo.getText().trim();
            var nome = tfNome.getText().trim();
            if (codigo.isEmpty() || nome.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Informe Código e Nome.").showAndWait();
                return;
            }
            var novo = new Medicamento(codigo, nome);
            controller.adicionar(novo);
            tfCodigo.clear();
            tfNome.clear();
        });

        btnDel.setOnAction(e -> {
            var codigo = tfCodigo.getText().trim();
            if (codigo.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Informe o Código para excluir.").showAndWait();
                return;
            }
            var ok = controller.removerPorCodigo(codigo);
            if (!ok) new Alert(Alert.AlertType.INFORMATION, "Código não encontrado.").showAndWait();
        });

        int r = 0;
        grid.addRow(r++, new Label("Código:"), tfCodigo);
        grid.addRow(r++, new Label("Nome:"),   tfNome);
        grid.add(new HBox(8, btnAdd, btnDel), 1, r);

        return grid;
    }
}
