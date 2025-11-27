package org.uv.tcswpractica04;


import org.hibernate.Session;
import org.hibernate.Transaction;

import javax.swing.JOptionPane;
import java.util.List;

/**
 *
 *  @author pedro
 */
public class DAODepartamentos implements IDAOGeneral<Departamentos, Long> {

    @Override
    public boolean guardar(Departamentos pojo) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        try {
            session.save(pojo);
            t.commit();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Departamentos eliminar(Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Departamentos depto = null;
        try {
            depto = session.get(Departamentos.class, id);
            if (depto != null) {
                session.delete(depto);
            }
            t.commit();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        } finally {
            session.close();
        }
        return depto;
    }

    @Override
    public Departamentos modificar(Departamentos pojo, Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Departamentos actualizado = null;

        try {
            Departamentos original = session.get(Departamentos.class, id);
            if (original != null) {
                original.setNombre(pojo.getNombre());
                original.setLstEmpleados(pojo.getLstEmpleados());

                session.update(original);
                actualizado = original;
            }
            t.commit();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            session.close();
        }
        return actualizado;
    }

    @Override
    public Departamentos findByID(Long id) {
        Session session = HibernateUtils.getSession();
        try {
            return session.get(Departamentos.class, id);
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }
    }

    @Override
    public List<Departamentos> findAll() {
        Session session = HibernateUtils.getSession();
        try {
            return session.createQuery("FROM Departamentos ORDER BY clave ASC", Departamentos.class).list();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        } finally {
            session.close();
        }
    }
}

