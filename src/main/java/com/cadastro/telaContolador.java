package com.cadastro;

import javafx.scene.control.TextField;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class telaContolador {

    private Buscador buscador;
    private List<Cliente> clientes = new ArrayList<>();

    @FXML
    private TextField nome;
    @FXML
    private TextField cep;
    @FXML
    private TextField rua;
    @FXML
    private TextField cidade;
    @FXML
    private TextField numero;
    @FXML
    private TextField estado;
    @FXML
    private TextField telefone;

    @FXML
    private TableView<Cliente> tabelaClientes;
    @FXML
    private TableColumn<Cliente, Integer> colunaCodigo;
    @FXML
    private TableColumn<Cliente, String> colunaNome;
    @FXML
    private TableColumn<Cliente, String> colunaCidade;
    @FXML
    private TableColumn<Cliente, String> colunaEstado;
    @FXML
    private TableColumn<Cliente, String> colunaTelefone;

    @FXML
    private void initialize() {
        buscador = new Buscador();
        clientes = new ArrayList();
        colunaCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaCidade.setCellValueFactory(cid -> {
            return new SimpleStringProperty(cid.getValue().getEndereco().getCidade());
        });
        colunaEstado.setCellValueFactory(cid -> {
            return new SimpleStringProperty(cid.getValue().getEndereco().getEstado());
        });
        colunaTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
    }

    @FXML
    private void cadastrarCliente() {
        Cliente cliente = new Cliente();
        Endereco endereco = new Endereco();
        try {
            cliente.setNome(nome.getText());
            endereco.setRua(rua.getText());
            endereco.setCidade(cidade.getText());
            endereco.setEstado(estado.getText());
            cliente.setEndereco(endereco);
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "só é valido letras");
            alert.show();
        } catch (Exception e) {
            System.out.println("e.getMessage()");
        } finally {
            System.out.println("ex finally");
        }
        cliente.setTelefone(telefone.getText());
        endereco.setCep(cep.getText());
        endereco.setNumero(numero.getText());
        clientes.add(cliente);
        System.out.println("Cliente cadastrado: " + cliente.getNome());
        System.out.println("Total de clientes: " + clientes.size());
        limparCampos();
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "cadastrado com sucesso");
        alert.show();
    }

    @FXML
    private void limparCampos() {
        nome.setText("");
        cep.setText("");
        rua.setText("");
        numero.setText("");
        cidade.setText("");
        estado.setText("");
        telefone.setText("");
        tabelaClientes.setItems(FXCollections.observableArrayList(clientes));
    }

    @FXML
    private void buscarCEP() throws IOException {
        String cepText = cep.getText();
        Buscador buscador = new Buscador();
        try {
            Endereco endereco = buscador.buscar(cepText);
            rua.setText(endereco.getRua());
            cidade.setText(endereco.getCidade());
            estado.setText(endereco.getEstado());
            numero.setText(endereco.getNumero());
        } catch (IllegalArgumentException e) {
            System.out.println("formato cep invalido");
            Alert alert = new Alert(Alert.AlertType.ERROR, "Formato de CEP inválido!");
            alert.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage());
            alert.show();
        } finally {
            System.out.println("ex finally");
        }
    }
}
