package org.example.Ej301.Repositorios;

import org.example.Ej301.Entidades.Dpto;
import org.hibernate.Session;
import org.hibernate.Transaction;



public class DptoRepositorio implements Repositorio<Dpto>{

    private Session session;

    public DptoRepositorio(Session session) {
        super();
        this.session = session;
    }

    @Override
    public void guardar(Dpto t) {
        Transaction trx = this.session.beginTransaction();
        session.persist(t);
        trx.commit();
    }
}
