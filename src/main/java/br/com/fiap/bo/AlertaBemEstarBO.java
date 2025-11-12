package br.com.fiap.bo;

import br.com.fiap.dao.AlertaBemEstarDAO;
import br.com.fiap.to.AlertaBemEstarTO;

import java.util.ArrayList;

public class AlertaBemEstarBO {
    private AlertaBemEstarDAO alertaBemEstarDAO;

    public ArrayList<AlertaBemEstarTO> findAll(){
        alertaBemEstarDAO = new AlertaBemEstarDAO();
        return alertaBemEstarDAO.findAll();
    }

    public AlertaBemEstarTO findById(Long id_alerta){
        alertaBemEstarDAO = new AlertaBemEstarDAO();
        return alertaBemEstarDAO.findById(id_alerta);
    }

    public AlertaBemEstarTO save(AlertaBemEstarTO alerta){
        alertaBemEstarDAO = new AlertaBemEstarDAO();
        return alertaBemEstarDAO.save(alerta);
    }

    public boolean delete(Long id_alerta){
        alertaBemEstarDAO = new AlertaBemEstarDAO();
        return alertaBemEstarDAO.delete(id_alerta);
    }

    public AlertaBemEstarTO update(AlertaBemEstarTO alerta){
        alertaBemEstarDAO = new AlertaBemEstarDAO();
        return alertaBemEstarDAO.update(alerta);
    }
}
