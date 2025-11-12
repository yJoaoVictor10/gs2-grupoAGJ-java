package br.com.fiap.bo;

import br.com.fiap.dao.RegistroHumorDAO;
import br.com.fiap.to.RegistroHumorTO;

import java.util.ArrayList;

public class RegistroHumorBO {
    private RegistroHumorDAO registroHumorDAO;

    public ArrayList<RegistroHumorTO> findAll(){
        registroHumorDAO = new RegistroHumorDAO();
        return registroHumorDAO.findAll();
    }

    public RegistroHumorTO findById(Long id_registro){
        registroHumorDAO = new RegistroHumorDAO();
        return registroHumorDAO.findById(id_registro);
    }

    public RegistroHumorTO save(RegistroHumorTO registro){
        registroHumorDAO = new RegistroHumorDAO();
        return registroHumorDAO.save(registro);
    }

    public boolean delete(Long id_registro){
        registroHumorDAO = new RegistroHumorDAO();
        return registroHumorDAO.delete(id_registro);
    }

    public RegistroHumorTO update(RegistroHumorTO registro){
        registroHumorDAO = new RegistroHumorDAO();
        return registroHumorDAO.update(registro);
    }
}
