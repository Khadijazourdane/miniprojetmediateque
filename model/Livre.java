package TP_Mediatheque.mediatheque.model;

public class Livre extends Media implements Empruntable {
    private String auteur;
    private int nombreDePage;
    private Utilisateur emprunteur;

    public Livre(String titre,int annee,String A,int N){
        super(titre, annee);
        this.auteur = A;
        this.nombreDePage = N;
        this.emprunteur = null;

    }

    @Override 
    public void afficherInfos(){
        System.out.print(this.titre+", "+this.annee+", "+this.auteur+", "+this.nombreDePage);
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
