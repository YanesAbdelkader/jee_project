package dao;

import java.util.ArrayList;

import Classes.Article;
import Classes.Vendeur;

public interface IntManager {
	public boolean ajouterAr(Article A);
	public void supprimerAr(int id);
	public boolean ajouterVen(Vendeur V);
	public void supprimerVen(int id);
	public void modifierAr(int id,Article A);
	public void modifierVen(int id,Vendeur V);
	public ArrayList<Vendeur> afficherVen();
	public ArrayList<Article> afficherAr();
	public ArrayList<Article> afficherArVent();
	public Article trouverAr(int id);
	public Vendeur trouverVen(int id);
}
