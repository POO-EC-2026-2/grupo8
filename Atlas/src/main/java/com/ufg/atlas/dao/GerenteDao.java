package com.ufg.atlas.dao;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.ufg.atlas.modelos.Garcom;
import com.ufg.atlas.modelos.Gerente;

import java.sql.SQLException;
import java.util.List;

public class GerenteDao {
    
    private final Dao<Gerente, Integer> dao;
    
    public GerenteDao(ConnectionSource conexao) throws SQLException {
        dao = DaoManager.createDao(conexao, Gerente.class);
    }
    public void criar(Gerente gerente) throws SQLException {
        dao.create(gerente);
    }
    
    public List<Gerente> ListarTodos() throws SQLException {
        return dao.queryForAll();
    }

    public Gerente acharUmPeloNome(String nome) throws SQLException {
        return dao.queryBuilder()
                .where()
                .like("nome", "%" + nome + "%")
                .queryForFirst();
    }

    public List<Gerente> acharPeloNome(String nome) throws SQLException {
        return dao.queryBuilder()
                .where()
                .like("nome", "%" + nome + "%")
                .query();
    }
    public void atualizar(Gerente gerente) throws SQLException {
        dao.update(gerente);
    }
    
    public void deletar(int id) throws SQLException {
        dao.deleteById(id);
    }
}
