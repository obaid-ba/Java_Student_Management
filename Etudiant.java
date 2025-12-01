package Atelier08;

public class Etudiant {
	public int cin;
	public String nom;
	public String prenom;
	public String codeGroupe;
	public Etudiant(int cin, String nom,String prenom) {
		this.cin = cin;
		this.nom = nom;
		this.prenom = prenom;
	}
	public Etudiant(int cin, String nom, String prenom, String codeGroupe) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.codeGroupe = codeGroupe;
    }
	@Override
    public String toString() {
        return cin + " | " + nom + " | " + prenom;
    }
}
