package dao;

import entities.InteresCompuesto;
import jakarta.persistence.EntityManager;

public class DAOInteresCompuesto {
    private final EntityManager em;
    private InteresCompuesto interesCompuesto;
    public DAOInteresCompuesto(EntityManager em, InteresCompuesto interesCompuesto) {
        this.em = em;
        this.interesCompuesto = interesCompuesto;
    }

    public float calcularMontoFinal() {
        if (interesCompuesto != null) {
            float C = interesCompuesto.getCapital();
            float i = interesCompuesto.getTasa() / 100;
            float t = interesCompuesto.getTiempo();
            return (float) (C * Math.pow((1 + i),t));
        }
        return 0;
    }

    public float calcularInteres() {
        if (interesCompuesto != null) {
            float montoFinal = calcularMontoFinal();
            return montoFinal - interesCompuesto.getCapital();
        }
        return 0;
    }

    public float calcularTasa(){
        float M = interesCompuesto.getMonto();
        float C = interesCompuesto.getCapital();
        float t = interesCompuesto.getTiempo();
        return (float) (C * Math.pow((M/C),1/t) - 1) * 100;
    }

    public  float calcularTiempo(){
        float M = interesCompuesto.getMonto();
        float C = interesCompuesto.getCapital();
        float i = interesCompuesto.getTasa() / 100;
        return (float) (Math.log(M/C) / Math.log(1 + i));
    }

    public boolean guardarDatos() {
        if(interesCompuesto != null){
            em.getTransaction().begin();
            em.persist(interesCompuesto);
            em.getTransaction().commit();
            return true;
        }
        return false;
    }

    public static InteresCompuesto getInteresCompuesto(int id, EntityManager em) {
        return em.find(InteresCompuesto.class, id);
    }

    public static java.util.List<InteresCompuesto> getInteresCompuesto(EntityManager em) {
        java.util.List<InteresCompuesto> lista = em.createQuery("from InteresCompuesto", InteresCompuesto.class).getResultList();
        return lista;
    }
}
