package br.edu.projeto1;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

import com.j256.ormlite.table.DatabaseTable;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.field.DataType;

@DatabaseTable(tableName = "student")
public class Student {

    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField
    private String fullName;

    @DatabaseField
    private int registration;

    @DatabaseField(dataType = DataType.DATE)
    private Date birthday;

    // Construtor vazio necessário para o ORMLite
    public Student() {
    }

    public Student(String fullName, int registration, String birthday)
            throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        this.fullName = fullName;
        this.registration = registration;
        this.birthday = sdf.parse(birthday);
    }

    public String printBirthday() {
        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd/MM/yyyy");

        return dateFormat.format(birthday);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nome: " + fullName
                + " | Matrícula: " + registration
                + " | Data de nascimento: " + printBirthday();
    }

    // Getters e Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getRegistration() {
        return registration;
    }

    public void setRegistration(int registration) {
        this.registration = registration;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }
}