package classes;

import java.util.Date;

public class Locacao {
	private Date data;
	private double valorTotalApagar;
	private Filme[] listaFilme;
	
	public Locacao(Date data) {
		super();
		this.data = data;
	}

	public Date getData() {
		return data;
	}

	public double getValorTotalApagar() {
		return valorTotalApagar;
	}

	public Filme[] getListaFilme() {
		return listaFilme;
	}
	
	public void addFilme(Filme filme) {
		if(listaFilme == null) {
			listaFilme = new Filme[10];
		}
		for(int i = 0; i < listaFilme.length; i++){
			if(listaFilme[i] == null) {
				listaFilme[i] = filme;
				valorTotalApagar += filme.getValorLocacao();
				return;
			}
		}
		
		System.out.println("Não é possível adicionar mais filmes. Lista cheia!");
		
		
	}
	

}
