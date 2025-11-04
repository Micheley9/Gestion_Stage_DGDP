/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionstagiaires;


import gestionstagiaires.entites.connexionbd.MaConnexionBD;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author HP ELITEBOOK
 */
public class GestionStagiaires {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //---------------------------------------------------------------------------------------DECLARATION DE VARIABLES-------------------------------------------------------------------------------------

        int idSta = Integer.parseInt(JOptionPane.showInputDialog("Entrer le Id : "));
        String nomSta = JOptionPane.showInputDialog("Entrer le Nom : ");
        String genreSta = JOptionPane.showInputDialog("Entrer le Genre  : ");
        //------------------------------------------------------------------------------CREATION ET OUVETURE DE LA CONNEXION ------------------------------------------------------------------------
        MaConnexionBD conx = new MaConnexionBD();
        conx.ouvertureConnexionBD();
        //----------------------------------------------------------------------------------INSERTION DANS LA TABLE STAGIAIRE------------------------------------------------------------------------------
        String requete2 = "INSERT INTO stagiaire (idStagiaire,nomStagiaire,genreStagiaire) VALUES ('" + idSta + "','" + nomSta + "',' " + genreSta + "')";
        int execReq = conx.executerRequeteUpDate(requete2);
        try {
            if (execReq > 0) {
                JOptionPane.showMessageDialog(null, "Insertion reussie!!!");
            } else {
                JOptionPane.showMessageDialog(null, "Insertion a echoué!!!");
            }
        } catch (Exception e) {
        }
        //------------------------------------------------------------------------------AFFICHAGE DE DONNEE DE LA TABLE STAGIAIRE------------------------------------------------------------------
        String requete = "Select * From stagiaire";
        ResultSet executReq = conx.executerRequeteSelect(requete);
        try {
            while (executReq.next()) {
                JOptionPane.showMessageDialog(null, "ID : " + executReq.getString("idStagiaire") + "\n" + "Nom : " + executReq.getString("nomStagiaire") + "\n" + "Genre : " + executReq.getString("genreStagiaire"));
                System.out.println("ID : " + executReq.getString("idStagiaire") + "\n" + "Nom : " + executReq.getString("nomStagiaire") + "\n" + "Genre : " + executReq.getString("genreStagiaire"));
                System.out.println("__________________________");
            }
        } catch (Exception e) {
            System.out.println("Erreur" + e.getMessage());
        }
        //--------------------------------------------------------------------------------------FERMETURE DE LA CONNEXION--------------------------------------------------------------------------------------
        conx.fermetureConnexionBD();
    }

}
