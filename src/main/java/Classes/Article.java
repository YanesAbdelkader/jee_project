package Classes;

public class Article {
	private int id;
	private String nom;
	private String taille;
	private int quantite;
	private float prix;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getTaille() {
		return taille;
	}
	public void setTaille(String taille) {
		this.taille = taille;
	}
	
	public int getQuantite() {
		return quantite;
	}
	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}
	public float getPrix() {
		return prix;
	}
	public void setPrix(float prix) {
		this.prix = prix;
	}
	public Article(int id, String nom, String taille, int quantite, float prix) {
		this.id = id;
		this.nom = nom;
		this.taille = taille;
		this.quantite = quantite;
		this.prix = prix;
	}
	public Article(String nom, String taille, int quantite, float prix) {
		this.nom = nom;
		this.taille = taille;
		this.quantite = quantite;
		this.prix = prix;
	}
	public Article() {};
}
