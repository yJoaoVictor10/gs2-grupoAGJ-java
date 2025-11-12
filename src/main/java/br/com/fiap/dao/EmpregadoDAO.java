package br.com.fiap.dao;

import br.com.fiap.to.EmpregadoTO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmpregadoDAO {

    public ArrayList<EmpregadoTO> findAll(){
        ArrayList<EmpregadoTO> empregados = new ArrayList<>();
        String sql = "SELECT * FROM empregado";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if(rs != null){
                while (rs.next()){
                    EmpregadoTO empregado = new EmpregadoTO();
                    empregado.setId_empregado(rs.getLong("id_empregado"));
                    empregado.setNome(rs.getString("nome"));
                    empregado.setCpf(rs.getString("cpf"));
                    empregado.setEmail(rs.getString("email"));
                    empregado.setSenha(rs.getString("senha"));
                    empregado.setTipo_colaborador(rs.getString("tipo_colaborador"));
                    empregado.setId_departamento(rs.getLong("departamento_id_departamento"));
                    empregados.add(empregado);
                }
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return empregados;
    }

    public EmpregadoTO findById(Long id_empregado){
        EmpregadoTO empregado = new EmpregadoTO();
        String sql = "SELECT * FROM empregado WHERE id_empregado = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_empregado);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                empregado.setId_empregado(rs.getLong("id_empregado"));
                empregado.setNome(rs.getString("nome"));
                empregado.setCpf(rs.getString("cpf"));
                empregado.setEmail(rs.getString("email"));
                empregado.setSenha(rs.getString("senha"));
                empregado.setTipo_colaborador(rs.getString("tipo_colaborador"));
                empregado.setId_departamento(rs.getLong("departamento_id_departamento"));
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return empregado;
    }

    public EmpregadoTO save(EmpregadoTO empregado){
        String sql = "INSERT INTO empregado (nome, cpf, email, senha, tipo_colaborador, departamento_id_departamento) VALUES (?, ?, ?, ?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, empregado.getNome());
            ps.setString(2, empregado.getCpf());
            ps.setString(3, empregado.getEmail());
            ps.setString(4, empregado.getSenha());
            ps.setString(5, empregado.getTipo_colaborador());
            ps.setLong(6, empregado.getId_departamento());
            if(ps.executeUpdate() > 0){
                return empregado;
            }else{
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public boolean delete(Long id_empregado){
        String sql = "DELETE FROM empregado WHERE id_empregado = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_empregado);
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Erro ao excluír empregado por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public EmpregadoTO update(EmpregadoTO empregado){
        String sql = "UPDATE empregado SET nome = ?, cpf = ?, email = ?, senha = ?, tipo_colaborador = ?, departamento_id_departamento = ? WHERE id_empregado = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, empregado.getNome());
            ps.setString(2, empregado.getCpf());
            ps.setString(3, empregado.getEmail());
            ps.setString(4, empregado.getSenha());
            ps.setString(5, empregado.getTipo_colaborador());
            ps.setLong(6, empregado.getId_departamento());
            ps.setLong(7, empregado.getId_empregado());
            if(ps.executeUpdate() > 0){
                return empregado;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao atualizar empregado por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

}
