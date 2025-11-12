package br.com.fiap.dao;

import br.com.fiap.to.AlertaBemEstarTO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AlertaBemEstarDAO {

    public ArrayList<AlertaBemEstarTO> findAll(){
        ArrayList<AlertaBemEstarTO> alertas = new ArrayList<>();
        String sql = "SELECT * FROM alerta_bem_estar";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if(rs != null){
                while (rs.next()){
                    AlertaBemEstarTO alerta = new AlertaBemEstarTO();
                    alerta.setId_alerta(rs.getLong("id_alerta"));
                    alerta.setTipo_alerta(rs.getString("tipo_alerta"));
                    alerta.setDescricao_alerta(rs.getString("descricao_alerta"));
                    alerta.setNivel_risco(rs.getString("nivel_risco"));
                    alerta.setData_geracao(rs.getDate("data_geracao").toLocalDate());
                    alerta.setEmpregado_id_empregado(rs.getLong("empregado_id_empregado"));
                    alertas.add(alerta);
                }
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return alertas;
    }

    public AlertaBemEstarTO findById(Long id_alerta){
        AlertaBemEstarTO alerta = new AlertaBemEstarTO();
        String sql = "SELECT * FROM alerta_bem_estar WHERE id_alerta = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_alerta);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                alerta.setId_alerta(rs.getLong("id_alerta"));
                alerta.setTipo_alerta(rs.getString("tipo_alerta"));
                alerta.setDescricao_alerta(rs.getString("descricao_alerta"));
                alerta.setNivel_risco(rs.getString("nivel_risco"));
                alerta.setData_geracao(rs.getDate("data_geracao").toLocalDate());
                alerta.setEmpregado_id_empregado(rs.getLong("empregado_id_empregado"));
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return alerta;
    }

    public AlertaBemEstarTO save(AlertaBemEstarTO alerta){
        String sql = "INSERT INTO alerta_bem_estar (tipo_alerta, descricao_alerta, nivel_risco, data_geracao, empregado_id_empregado) VALUES (?, ?, ?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, alerta.getTipo_alerta());
            ps.setString(2, alerta.getDescricao_alerta());
            ps.setString(3, alerta.getNivel_risco());
            ps.setDate(4, Date.valueOf(alerta.getData_geracao()));
            ps.setLong(5, alerta.getEmpregado_id_empregado());
            if(ps.executeUpdate() > 0){
                return alerta;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao inserir alerta: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public boolean delete(Long id_alerta){
        String sql = "DELETE FROM alerta_bem_estar WHERE id_alerta = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_alerta);
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Erro ao excluír por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public AlertaBemEstarTO update(AlertaBemEstarTO alerta){
        String sql = "UPDATE alerta_bem_estar SET tipo_alerta = ?, descricao_alerta = ?, nivel_risco = ?, data_geracao = ?, empregado_id_empregado = ? WHERE id_alerta = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, alerta.getTipo_alerta());
            ps.setString(2, alerta.getDescricao_alerta());
            ps.setString(3, alerta.getNivel_risco());
            ps.setDate(4, Date.valueOf(alerta.getData_geracao()));
            ps.setLong(5, alerta.getEmpregado_id_empregado());
            ps.setLong(6, alerta.getId_alerta());
            if(ps.executeUpdate() > 0){
                return alerta;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao atualizar por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }
}
