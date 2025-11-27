package org.uv.tcswpractica04;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 *  @author pedro
 */
public class DAOEmpleado implements IDAOGeneral<Empleados, Long> {

    @Override
    public boolean guardar(Empleados pojo) {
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
    public Empleados eliminar(Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Empleados empleado = null;
        try {
            empleado = session.get(Empleados.class, id);
            if (empleado != null) {
                session.delete(empleado);
            }
            t.commit();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        } finally {
            session.close();
        }
        return empleado;
    }

    @Override
    public Empleados modificar(Empleados pojo, Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Empleados actualizado = null;

        try {

            Empleados original = session.get(Empleados.class, id);
            if (original != null) {
                original.setNombre(pojo.getNombre());
                original.setDireccion(pojo.getDireccion());
                original.setTelefono(pojo.getTelefono());
                original.setDepto(pojo.getDepto());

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
    public Empleados findByID(Long id) {
        Session session = HibernateUtils.getSession();
        try {
            return session.get(Empleados.class, id);
        } catch (Exception e) {

            return null;
        } finally {
            session.close();
        }
    }

    @Override
    public List<Empleados> findAll() {
        Session session = HibernateUtils.getSession();
        try {
            return session.createQuery("FROM Empleados e JOIN FETCH e.depto ORDER BY e.clave ASC", Empleados.class).list();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al obtener empleados: " + e.getMessage());
            return null;
        } finally {
            session.close();
        }
    }
}
