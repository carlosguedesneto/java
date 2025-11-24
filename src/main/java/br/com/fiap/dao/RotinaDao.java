package br.com.fiap.dao;

import br.com.fiap.model.Rotina;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class RotinaDao {

    @Inject
    DataSource dataSource;

    public List<Rotina> listar() {
        List<Rotina> list = new ArrayList<>();
        try(Connection c = dataSource.getConnection();
            PreparedStatement ps = c.prepareStatement("SELECT * FROM ROTINA");
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                Rotina r = new Rotina();
                r.setId(rs.getLong("id_rotina"));
                r.setDia(rs.getString("dia"));
                r.setHorario(rs.getString("horario"));
                r.setAtividade(rs.getString("atividade"));
                r.setUsuarioId(rs.getLong("id_usuario"));
                list.add(r);
            }
        }catch(Exception e){}
        return list;
    }
}
