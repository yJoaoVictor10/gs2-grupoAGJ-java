package br.com.fiap.dao;

import br.com.fiap.to.RegistroHumorTO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RegistroHumorDAO {

    public ArrayList<RegistroHumorTO> findAll(){
        ArrayList<RegistroHumorTO> registros = new ArrayList<>();
        String sql = "SELECT * FROM registro_humor";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if(rs != null){
                while (rs.next()){
                    RegistroHumorTO registroHumor = new RegistroHumorTO();
                    registroHumor.setId_registro(rs.getLong("id_registro"));
                    registroHumor.setData_registro(rs.getDate("data_registro").toLocalDate());
                    registroHumor.setNivel_humor(rs.getInt("nivel_humor"));
                    registroHumor.setNivel_estresse(rs.getInt("nivel_estresse"));
                    registroHumor.setObservacao(rs.getString("observacao"));
                    registroHumor.setEmpregado_id_empregado(rs.getLong("empregado_id_empregado"));
                    registros.add(registroHumor);
                }
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta: "  + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return registros;
    }

    public RegistroHumorTO findById(Long id_registro){
        RegistroHumorTO registro = new RegistroHumorTO();
        String sql = "SELECT * FROM registro_humor WHERE id_registro = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_registro);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                registro.setId_registro(rs.getLong("id_registro"));
                registro.setData_registro(rs.getDate("data_registro").toLocalDate());
                registro.setNivel_humor(rs.getInt("nivel_humor"));
                registro.setNivel_estresse(rs.getInt("nivel_estresse"));
                registro.setObservacao(rs.getString("observacao"));
                registro.setEmpregado_id_empregado(rs.getLong("empregado_id_empregado"));
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro na consulta por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return registro;
    }

    public RegistroHumorTO save(RegistroHumorTO registro){
        String sql = "INSERT INTO registro_humor (data_registro, nivel_humor, nivel_estresse, observacao, empregado_id_empregado) VALUES (?, ?, ?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(registro.getData_registro()));
            ps.setInt(2, registro.getNivel_humor());
            ps.setInt(3, registro.getNivel_estresse());
            ps.setString(4, registro.getObservacao());
            ps.setLong(5, registro.getEmpregado_id_empregado());
            if(ps.executeUpdate() > 0){
                return registro;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao inserir: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public boolean delete(Long id_registro){
        String sql = "DELETE FROM registro_humor WHERE id_registro = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setLong(1, id_registro);
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Erro ao excluír por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public RegistroHumorTO update(RegistroHumorTO registro){
        String sql = "UPDATE registro_humor SET data_registro = ?, nivel_humor = ?, nivel_estresse = ?, observacao = ?, empregado_id_empregado = ? WHERE id_registro = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(registro.getData_registro()));
            ps.setInt(2, registro.getNivel_humor());
            ps.setInt(3, registro.getNivel_estresse());
            ps.setString(4, registro.getObservacao());
            ps.setLong(5, registro.getEmpregado_id_empregado());
            ps.setLong(6, registro.getId_registro());
            if(ps.executeUpdate() > 0){
                return registro;
            }else{
                return null;
            }
        }catch (SQLException e){
            System.out.println("Erro ao atualizar humor por ID: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }
}
