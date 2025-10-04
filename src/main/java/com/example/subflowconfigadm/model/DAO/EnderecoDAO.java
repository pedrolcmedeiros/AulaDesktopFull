package com.example.subflowconfigadm.model.DAO;

import com.example.subflowconfigadm.model.Endereco;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;

public class EnderecoDAO {

    private EntityManager entityManager;

    public EnderecoDAO(EntityManager entityManager){

        this.entityManager = entityManager;
    }
    //entityManager vai startar a conexao
    public void salvar (Endereco e){
        entityManager.getTransaction().begin();

        //metodo de persistencia
        entityManager.persist(e);

        //salvar no banco
        entityManager.getTransaction().commit();
    }

}
