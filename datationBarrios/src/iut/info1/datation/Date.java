/*
 * Date.java						18 mars 2026
 * BUT Informatique, no copyright or copyleft 
 */
package iut.info1.datation;

/**
 * TODO commenter la responsabilité de cette classe (SRP)
 */
public class Date {
    
    /** numéro du jour dans le mois (de 1 à 31) */
    private int jj;
    
    /** numéro de mois dans l'année */
    private int mm;
    
    /** année */
    private int aaaa;
    
    /** 
     * Définit la date jour/mois/an si valide
     * @param jour numéro du jour dans le mois
     * @param mois numéro du mois dans l'année
     * @param an numéro du siècle compris
     */
    public Date(int jour, int mois, int an) {
        // TODO vérifier la validité de la combinaison jour, mois, an
        jj = jour;
        mm = mois;
        aaaa = an;
    }

    /**
     * @return valeur de jj
     */
    public int getJj() {
        return jj;
    }

    /**
     * @return valeur de mm
     */
    public int getMm() {
        return mm;
    }

    /**
     * @return valeur de aaaa
     */
    public int getAaaa() {
        return aaaa;
    }

    /* non javadoc - @see java.lang.Object#toString() */
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }
    
    
}
