package TP_Mediatheque.mediatheque.service;
import TP_Mediatheque.mediatheque.model.*;

public class Mediatheque {
    private Media[] medias ;
    private int nbMedias;

    public Mediatheque(int capacite){
        medias = new Media[capacite];
        this.nbMedias = 0;
    }
    public void ajouterMedia(Media m){
        if(medias.length <= nbMedias){
            System.out.println("Impossibel d'ajouter une Media");
        }else{
            medias[nbMedias] = m;
            nbMedias++;
        }
    }
    public void afficherCatalogue(){
        for(Media m: medias){
            if(m != null){
                m.afficherInfos();
            }
        }
    }
    public Media cherchrParTitre(String titre){
        for(Media m:medias){
            if(m.getTitre().equals(titre)){
                return m;
            }
        }
        return null;
    }


}
