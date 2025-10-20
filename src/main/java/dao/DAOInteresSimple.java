package dao;

import entities.InteresSimple;
import jakarta.persistence.EntityManager;

import java.util.List;

public class DAOInteresSimple {
    private InteresSimple interesSimple;
    private final EntityManager em;
    public  DAOInteresSimple(InteresSimple interesSimple, EntityManager em) {
        this.interesSimple = interesSimple;
        this.em = em;
    }

    public float calcularInteres() {
        float interes = (interesSimple.getCapital() * interesSimple.getTasa() * interesSimple.getTiempo()) / 100;
        interesSimple.setInteres(interes);
        return interes;
    }
    public float calcularMonto() {
        float monto = interesSimple.getCapital() + interesSimple.getInteres();
        interesSimple.setMonto(monto);
        return monto;
    }
    public float calcularTasa() {
        float tasa = (interesSimple.getInteres() * 100) / (interesSimple.getCapital() * interesSimple.getTiempo());
        interesSimple.setTasa(tasa);
        return tasa;
    }

    public float calcularTiempo() {
        float tiempo = (interesSimple.getInteres() * 100) / (interesSimple.getCapital() * interesSimple.getTasa());
        interesSimple.setTiempo(tiempo);
        return tiempo;
    }

    public float calcularCapital() {
        float capital = (interesSimple.getInteres() * 100) / (interesSimple.getTasa() * interesSimple.getTiempo());
        interesSimple.setCapital(capital);
        return capital;
    }

    public boolean guardarDatos() {
        // Lógica para guardar los datos en la base de datos
        if(interesSimple != null){
            em.getTransaction().begin();
            em.persist(interesSimple);
            em.getTransaction().commit();
            return true;
        }
        return false;
    }

    public static InteresSimple getInteresSimple(int id, EntityManager em) {
        return em.find(InteresSimple.class, id);
    }

    public static List<InteresSimple> getInteresSimple(EntityManager em) {
        List<InteresSimple> lista = em.createQuery("from InteresSimple", InteresSimple.class).getResultList();
        return lista;
    }
}
