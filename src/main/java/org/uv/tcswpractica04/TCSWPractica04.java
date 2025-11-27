package org.uv.tcswpractica04;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author pedro
 */
public class TCSWPractica04 {

    public static void main(String[] args) {
        Departamentos dep = new Departamentos();
        dep.setNombre("Sistemas");
        dep.setClave(2L);

        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        
        session.save(dep);
        
        t.commit();
        System.out.println("Se guardo");
    }
}
