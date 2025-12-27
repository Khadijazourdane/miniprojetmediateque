package TP_Mediatheque.mediatheque.ui;
import java.util.*;
import TP_Mediatheque.mediatheque.model.*;
import TP_Mediatheque.mediatheque.service.*;

public class TestMediatheque {
    public static void main(String[] args) {
        Mediatheque mediatheque = new Mediatheque(10);
        Livre L1 = new Livre("JAVA", 2025, "Bout", 24);
        Livre L2 = new Livre("WEB", 2023, "Mustapha", 36);
        Livre L3 = new Livre("PHP", 2015, "ALi", 91);
        Livre L4 = new Livre("C++", 2023, "safa", 18);

        Dvd D1 = new Dvd("DVD1", 2020, "Realisateur1", 200);
        Dvd D2 = new Dvd("DVD2", 2023, "Realisateur2", 80);
        Dvd D3 = new Dvd("DVD3", 2027, "Realisateur3", 18);
        Dvd D4 = new Dvd("DVD4", 2019, "Realisateur4", 47);

        Utilisateur U1 = new Utilisateur("boutaramt", "mustapha", 20);
        Utilisateur U2 = new Utilisateur("chikhi", "mohammed", 20);
        Utilisateur U3 = new Utilisateur("foudal", "ali", 20);

        int choix ;
        Scanner sc = new Scanner(System.in);

        mediatheque.ajouterMedia(L1);
        mediatheque.ajouterMedia(L2);
        mediatheque.ajouterMedia(L3);
        mediatheque.ajouterMedia(L4);
        mediatheque.ajouterMedia(D1);
        mediatheque.ajouterMedia(D2);
        mediatheque.ajouterMedia(D3);
        mediatheque.ajouterMedia(D4);

        
        do{
            System.out.println("Entrer un nombre de 1 a 4");
            System.out.println("1 -Afficher le catalogue");
            System.out.println("2 -Emprunter un media");
            System.out.println("3 -Cherche par titre");
            System.out.println("0 -Quitter");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("----------------Catalogue----------------");
                    mediatheque.afficherCatalogue();                    
                    break;
                case 2:
                    System.out.println("----------------Pour utilisateur 1 avant emprunte de Livre----------------");
                    System.out.println(L1.estDisponible()? "Disponible":"Indisponible");
                    System.out.println(L1.estEmprunte()? "Emprunte":"Non emprunte");

                    System.out.println("----------------Pour utilisateur 1 apres emprunte de Livre----------------");
                    L1.emprunter(U1);
                    System.out.println(L1.estDisponible()? "Disponible":"Indisponible");
                    System.out.println(L1.estEmprunte()? "Emprunte":"Non emprunte");                    
                    break;
                case 3:
                    System.out.println("----------------Cherche par titre (JAVA)----------------");
                    System.out.println("Entrer titre ce Media");
                    String titre = sc.nextLine();
                    if(mediatheque.cherchrParTitre(titre) != null){
                        mediatheque.cherchrParTitre(titre).afficherInfos();
                    }else{
                        System.out.println("Not found");
                    }
                case 4:                    
                    break;
            
                default:
                    break;
            }
        }while(choix != 0);

        // System.out.println("----------------Catalogue----------------");
        // mediatheque.afficherCatalogue();


        // System.out.println("----------------Pour utilisateur 1 avant emprunte de Livre----------------");
        // System.out.println(L1.estDisponible()? "Disponible":"Indisponible");
        // System.out.println(L1.estEmprunte()? "Emprunte":"Non emprunte");

        // System.out.println("----------------Pour utilisateur 1 apres emprunte de Livre----------------");
        // L1.emprunter(U1);
        // System.out.println(L1.estDisponible()? "Disponible":"Indisponible");
        // System.out.println(L1.estEmprunte()? "Emprunte":"Non emprunte");

        // System.out.println("----------------Pour utilisateur 2 avant emprunte de Dvd----------------");
        // System.out.println(D1.estDisponible()? "Disponible":"Indisponible");
        // System.out.println(D1.estEmprunte()? "Emprunte":"Non emprunte");

        // System.out.println("----------------Pour utilisateur 2 apres emprunte de Dvd----------------");
        // D1.emprunter(U2);
        // System.out.println(D1.estDisponible()? "Disponible":"Indisponible");
        // System.out.println(D1.estEmprunte()? "Emprunte":"Non emprunte");

        // System.out.println("----------------Cherche par titre (JAVA)----------------");
        // if(mediatheque.cherchrParTitre("JAVA") != null){
        //     mediatheque.cherchrParTitre("JAVA").afficherInfos();
        // }else{
        //     System.out.println("Not found");
        // }

        
    }
}
