package TP_Mediatheque.mediatheque.model;

public abstract class Media {
    protected String titre;
    protected int annee;
    protected boolean disponible;

    public Media(String T,int A){
        this.titre = T;
        this.annee = A;
        this.disponible = true;
    }
    public String getTitre(){
        return this.titre;
    }
    public boolean estDisponible(){
        return this.disponible;
    }
    public void setDisponible(boolean D){
        this.disponible = D;
    }
    public abstract void afficherInfos();
}
