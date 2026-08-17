package br.edu.projeto1;

import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class FuncionarioRepository {

    private static Database database;
    private static Dao<Funcionario, Integer> dao;

    private List<Funcionario> loadedFuncionarios;
    private Funcionario loadedFuncionario;

    public FuncionarioRepository(Database database) {
        FuncionarioRepository.setDatabase(database);
        loadedFuncionarios = new ArrayList<Funcionario>();
    }

    public static void setDatabase(Database database) {
        FuncionarioRepository.database = database;

        try {
            dao = DaoManager.createDao(
                    database.getConnection(),
                    Funcionario.class
            );

            TableUtils.createTableIfNotExists(
                    database.getConnection(),
                    Funcionario.class
            );

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // CREATE
    public Funcionario create(Funcionario funcionario) {

        try {
            int nrows = dao.create(funcionario);

            if (nrows == 0) {
                throw new SQLException("Erro: funcionário não salvo");
            }

            this.loadedFuncionario = funcionario;
            this.loadedFuncionarios.add(funcionario);

        } catch (SQLException e) {
            System.out.println(e);
        }

        return funcionario;
    }

    // UPDATE
    public void update(Funcionario funcionario) {

        try {
            dao.update(funcionario);

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // DELETE
    public void delete(Funcionario funcionario) {

        try {
            dao.delete(funcionario);

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // RETRIEVE por ID
    public Funcionario loadFromId(int id) {

        try {
            this.loadedFuncionario = dao.queryForId(id);

        } catch (SQLException e) {
            System.out.println(e);
        }

        return this.loadedFuncionario;
    }

    // RETRIEVE de todos
    public List<Funcionario> loadAll() {

        try {
            this.loadedFuncionarios = dao.queryForAll();

            if (!this.loadedFuncionarios.isEmpty()) {
                this.loadedFuncionario =
                        this.loadedFuncionarios.get(0);
            }

        } catch (SQLException e) {
            System.out.println(e);
        }

        return this.loadedFuncionarios;
    }
}