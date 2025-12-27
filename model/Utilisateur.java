package TP_Mediatheque.mediatheque.model;

public class Utilisateur {
    private String nom;
    private String prenom;
    private int age;

    public Utilisateur(String N,String P,int A){
        this.nom=N;
        this.prenom=P;
        this.age=A;
    }
    public String getNom(){
        return this.nom;
    }
    public String getPrenom(){
        return this.prenom;
    }
    public int getAge(){
        return this.age;
    }
    public void setNom(String N){
        this.nom = N;
    }
    public void setPrenom(String P){
        this.prenom = P;
    }
    public void setAge(int A){
        this.age=A;
    }
    public String getIdentite(){
        return this.prenom+" "+this.nom;
    }
    public void afficheInfo(){
        System.out.println(getIdentite()+" ,"+this.age);
    }
}
