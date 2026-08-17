package br.edu.projeto1;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

import com.j256.ormlite.table.DatabaseTable;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.field.DataType;

@DatabaseTable(tableName = "funcionario")
public class Funcionario {

    @DatabaseField(generatedId = true)
    private int id;

    // Tipo 1: String
    @DatabaseField
    private String nome;

    // Tipo 2: Data
    @DatabaseField(dataType = DataType.DATE)
    private Date dataAdmissao;

    // Tipo 3: Decimal
    @DatabaseField
    private double salario;

    // Construtor vazio necessário para o ORMLite
    public Funcionario() {
    }

    public Funcionario(String nome, String dataAdmissao, double salario)
            throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        this.nome = nome;
        this.dataAdmissao = sdf.parse(dataAdmissao);
        this.salario = salario;
    }

    public String printDataAdmissao() {
        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd/MM/yyyy");

        return dateFormat.format(dataAdmissao);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nome: " + nome
                + " | Data de admissão: " + printDataAdmissao()
                + " | Salário: R$ " + String.format("%.2f", salario);
    }

    // Getters e Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(Date dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    // Facilita a atualização pela App.java
    public void setDataAdmissao(String dataAdmissao)
            throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        this.dataAdmissao = sdf.parse(dataAdmissao);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}