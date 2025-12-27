package TP_Mediatheque.mediatheque.model;

public class Dvd extends Media implements Empruntable {
    private String realisateur;
    private int dureeMinutes;
    private Utilisateur emprunteur;

    public Dvd(String titre,int annee,String R,int D){
        super(titre, annee);
        this.realisateur = R;
        this.dureeMinutes = D;
        this.emprunteur = null;

    }

    @Override
    public void afficherInfos(){
        System.out.print(this.titre+" ,"+this.annee+" ,"+this.realisateur+" ,"+this.dureeMinutes);
        if(this.estDisponible()){
            System.out.println("=> DIsponible");
        }else{
            System.out.println("=> Indisponible");
        }
    }
    @Override
    public void emprunter(Utilisateur u){
        if(u == null || this.estDisponible() != true){
            throw new IllegalArgumentException("Non valide");
        }
        setDisponible(false);
        this.emprunteur = u;    
        this.estEmprunte();    
    }
    @Override
    public void retourner(){
        if(!this.estEmprunte()){
            throw new IllegalArgumentException("non valide");
        }
        setDisponible(true);
        this.estEmprunte();
        this.emprunteur = null;  
    }
    @Override
    public boolean estEmprunte(){
        return !this.estDisponible();
    }
}
