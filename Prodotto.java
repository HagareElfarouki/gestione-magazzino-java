class Prodotto{
	private String codice;
	private String nome;
	private double prezzo;
	private int quantita;
	
	Prodotto(String codice,String nome,double prezzo,int quantita){
		this.codice=codice;
		this.nome = nome;
		this.prezzo=prezzo;
		this.quantita=quantita;
	}
	
	String getCodice(){
		return codice;
	}
	
	String getNome(){
		return nome;
	}
	
	double getPrezzo(){
		return prezzo;
	}
	
	int getQuantita(){
		return quantita;
	}
	
	void setPrezzo(double prezzo){
		this.prezzo=prezzo;
	}
	
	void setQuantita(int quantita){
		this.quantita=quantita;
	}
	
	public String toString(){
		return codice + " " + nome + " " + prezzo + " " + quantita + " ";
	}
}