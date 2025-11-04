/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionstagiaires.entites.connexionbd;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author HP ELITEBOOK
 */
public class MaConnexionBD {

    /* 
    les attributs de la connexion à la base de données 
     */
    private final String url = "jdbc:mysql://localhost:3306/bd_gestion_stagiaires_dgdp";
    private final String user = "root";
    private final String pwd = "";
    /*
    Declaration de la variables du type connexion
     */
    private Connection konxi = null;

    //Constructeur par defaut de la classe MaConnxionBD
    public MaConnexionBD() {
    }

    /*
    ici nous allons commencer à creer les méthodes pour les diffentes
    opérations pour l'ouverture, fermeture, l'affichage ainsi la mise à jour
     */
    // METHODE L'OUVERTURE DE LA CONNEXION
    public void ouvertureConnexionBD() {
        try {
            this.konxi = DriverManager.getConnection(this.url, this.user, this.pwd);
            System.out.println("La Connexion reussie");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERREUR LORS DE LA CONNNEXION A LA BASE DE DONNE" + e.getMessage());
        }

    }
    // METHODE LA FERMETURE DE LA CONNEXION

    public void fermetureConnexionBD() {
        try {
            this.konxi.close();
            System.out.println("Connexion fermee");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERREUR LORS DE LA FERMETURE " + e.getMessage());
        }

    }

}
