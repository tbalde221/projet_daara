package sn.l2gl;

import org.hibernate.Session;

import sn.l2gl.tbalde.daara.model.dao.IDao;
import sn.l2gl.tbalde.daara.model.dao.MaitreDao;
import sn.l2gl.tbalde.daara.model.models.Maitre;
import sn.l2gl.tbalde.daara.util.HibernateUtil;
import sn.l2gl.tbalde.daara.view.AppDaara;

public class App {
    public static void main(String[] args) {
        // test test
        // try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        // IDao dao = new MaitreDao(session);
        // Maitre maitre = new Maitre("M10#", "Thierno BALDE", "771867959");
        // dao.inserer(maitre);
        // } catch (Exception e) {
        // e.printStackTrace();
        // }
        AppDaara appDaara = new AppDaara();
        appDaara.setVisible(true);
    }

}
