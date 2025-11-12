package br.com.fiap.bo;

import br.com.fiap.dao.DepartamentoDAO;
import br.com.fiap.to.DepartamentoTO;

import java.util.ArrayList;

public class DepartamentoBO {
    private DepartamentoDAO departamentoDAO;

    public ArrayList<DepartamentoTO> findAll(){
        departamentoDAO = new DepartamentoDAO();
        return departamentoDAO.findAll();
    }

    public DepartamentoTO findById(Long id_departamento){
        departamentoDAO = new DepartamentoDAO();
        return departamentoDAO.findById(id_departamento);
    }

    public DepartamentoTO save(DepartamentoTO departamento){
        departamentoDAO = new DepartamentoDAO();
        return departamentoDAO.save(departamento);
    }

    public boolean delete(Long id_departamento){
        departamentoDAO = new DepartamentoDAO();
        return departamentoDAO.delete(id_departamento);
    }

    public DepartamentoTO update(DepartamentoTO departamento){
        departamentoDAO = new DepartamentoDAO();
        return departamentoDAO.update(departamento);
    }
}
