package br.com.fiap.bo;

import br.com.fiap.dao.EmpregadoDAO;
import br.com.fiap.to.EmpregadoTO;

import java.util.ArrayList;

public class EmpregadoBO {
    private EmpregadoDAO empregadoDAO;

    public ArrayList<EmpregadoTO> findAll(){
        empregadoDAO = new EmpregadoDAO();
        return empregadoDAO.findAll();
    }

    public EmpregadoTO findById(Long id_empregado){
        empregadoDAO = new EmpregadoDAO();
        return empregadoDAO.findById(id_empregado);
    }

    public EmpregadoTO save(EmpregadoTO empregado){
        empregadoDAO = new EmpregadoDAO();
        return empregadoDAO.save(empregado);
    }

    public boolean delete(Long id_empregado){
        empregadoDAO = new EmpregadoDAO();
        return empregadoDAO.delete(id_empregado);
    }

    public EmpregadoTO update(EmpregadoTO empregado){
        empregadoDAO = new EmpregadoDAO();
        return empregadoDAO.update(empregado);
    }
}
