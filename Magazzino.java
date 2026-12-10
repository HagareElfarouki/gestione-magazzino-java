
class Magazzino{
	private Prodotto elencoProdotti[];
	private int numeroProdotti;			//Indice logico
	
	Magazzino(int capienzaMassima){
		elencoProdotti=new Prodotto[capienzaMassima];
		numeroProdotti=0;
	}
	
	boolean aggiungiProdotto(Prodotto p){
		if(numeroProdotti <elencoProdotti.length){
			elencoProdotti[numeroProdotti]=p;
			numeroProdotti++;
			return true;
		}
		
		return false;
	}
	
	void stampaInventario(){
		int i=0;
		
		if(numeroProdotti == 0){
			System.out.println("L'elenco e' vuoto");
		}else{
			for(i=0;i<numeroProdotti;i++){
				System.out.println(elencoProdotti[numeroProdotti]);
			}
		}
		
	}
	
	Prodotto cercaPerCodice(String codice){
		int i=0;
		Prodotto p=null;
		
		for(i=0;i<numeroProdotti;i++){
			if(elencoProdotti[i].getCodice().equalsIgnoreCase(codice)){
				p=elencoProdotti[i];
			}
		}
		
		return p;
	}
	
}