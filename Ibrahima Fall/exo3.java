class CompteBancaire {

    // Attributs privés
    private String numeroCompte;
    private String nomTitulaire;
    private double solde;

    // Constructeur
    public CompteBancaire(String numeroCompte, String nomTitulaire, double solde) {
        this.numeroCompte = numeroCompte;
        this.nomTitulaire = nomTitulaire;
        setSolde(solde); // utilise le setter pour vérifier
    }

    // Getters
    public String getNumeroCompte() {
        return numeroCompte;
    }

    public String getNomTitulaire() {
        return nomTitulaire;
    }

    public double getSolde() {
        return solde;
    }

    // Setters
    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public void setNomTitulaire(String nomTitulaire) {
        this.nomTitulaire = nomTitulaire;
    }

    public void setSolde(double solde) {
        if (solde >= 0) {
            this.solde = solde;
        } else {
            System.out.println("Erreur : le solde ne peut pas être négatif !");
        }
    }

    // Méthode déposer
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " effectué.");
        } else {
            System.out.println("Montant invalide !");
        }
    }

    // Méthode retirer
    public void retirer(double montant) {
        if (montant > solde) {
            System.out.println("Erreur : solde insuffisant !");
        } else if (montant <= 0) {
            System.out.println("Montant invalide !");
        } else {
            solde -= montant;
            System.out.println("Retrait de " + montant + " effectué.");
        }
    }

    // Méthode afficher
    public void afficherCompte() {
        System.out.println("Numéro de compte : " + numeroCompte);
        System.out.println("Titulaire : " + nomTitulaire);
        System.out.println("Solde : " + solde + " FCFA");
    }
}


// Classe principale
public class exo3 {
    public static void main(String[] args) {

        // Création de l'objet
        CompteBancaire compte = new CompteBancaire("SN12345", "Ibrahima Fall", 100000);

        // Dépôt
        compte.deposer(50000);

        // Retrait
        compte.retirer(30000);

        // Affichage
        compte.afficherCompte();
    }
}