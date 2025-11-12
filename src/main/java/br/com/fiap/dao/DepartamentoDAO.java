package br.com.fiap.dao;

import br.com.fiap.to.DepartamentoTO;
import br.com.fiap.to.EmpregadoTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DepartamentoDAO {

    public ArrayList<DepartamentoTO> findAll(){
        ArrayList<DepartamentoTO> departamentos = new ArrayList<>();
        String sql = "SELECT * FROM departamento";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if(rs != null){
                while (rs.next()){
                    DepartamentoTO departamento = new DepartamentoTO();
                    departamento.setId_departamento(rs.getLong("id_departamento"));
                    departamento.setNome_departamento(rs.getString("nome_departamento"));
                    departamento.setDescricao(rs.getString("descricao"));
                    departamento.setQuantidade_colaboradores(rs.getInt("quantidade_colaboradores"));
                    departamentos.add(departamento);
                }
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return departamentos;
    }

    public DepartamentoTO findById(Long id_departamento){
        DepartamentoTO departamento = new DepartamentoTO();
        String sql = "SELECT * FROM departamento WHERE id_departamento = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_departamento);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                departamento.setId_departamento(rs.getLong("id_departamento"));
                departamento.setNome_departamento(rs.getString("nome_departamento"));
                departamento.setDescricao(rs.getString("descricao"));
                departamento.setQuantidade_colaboradores(rs.getInt("quantidade_colaboradores"));
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return departamento;
    }

    public DepartamentoTO save(DepartamentoTO departamento){
        String sql = "INSERT INTO departamento (nome_departamento, descricao, quantidade_colaboradores) VALUES (?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, departamento.getNome_departamento());
            ps.setString(2, departamento.getDescricao());
            ps.setInt(3, departamento.getQuantidade_colaboradores());
            if(ps.executeUpdate() > 0){
                return departamento;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao inserir departamento: " + e.getMessage());
        }
        finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public boolean delete(Long id_departamento){
        String sql = "DELETE FROM departamento WHERE id_departamento = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_departamento);
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Erro ao excluír por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public DepartamentoTO update(DepartamentoTO departamento){
        String sql = "UPDATE departamento SET nome_departamento = ?, descricao = ?, quantidade_colaboradores = ? WHERE id_departamento = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, departamento.getNome_departamento());
            ps.setString(2, departamento.getDescricao());
            ps.setInt(3, departamento.getQuantidade_colaboradores());
            ps.setLong(4, departamento.getId_departamento());
            if(ps.executeUpdate() > 0){
                return departamento;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao atualizar departamento por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

}
