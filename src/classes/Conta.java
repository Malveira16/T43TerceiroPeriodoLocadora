package classes;

import java.util.Date;

public class Conta {
	private Cliente cliente;
	private int numero;
	private double saldoDevedor;
	private Locacao[] historicoLocacao;
	
	public Conta(Cliente cliente, int numero) {
		super();
		this.cliente = cliente;
		this.numero = numero;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public int getNumero() {
		return numero;
	}

	public double getSaldoDevedor() {
		return saldoDevedor;
	}

	public Locacao[] getHistoricoLocacao() {
		return historicoLocacao;
	}
	
	public void LocarFilmes(Filme[] filmes) {
		Date now = new Date();
		Locacao locacao = new Locacao(now);
		for(Filme filme : filmes) {
			locacao.addFilme(filme);
		
		}
		
		saldoDevedor += locacao.getValorTotalApagar();
		
		if(historicoLocacao == null) {
			historicoLocacao = new Locacao[20];
		}
		for(int i = 0; i < historicoLocacao.length; i++){
			if(historicoLocacao[i] == null) {
				historicoLocacao[i] = locacao;
				return;
			}
		}
		System.out.println("Não é possível locar maais do que 20 filmes");
		
	}
	
	public void ExtratoHistorico() {
		System.out.println("Histórico de locações de "+ cliente.getNome()+":\n");
		
		if(this.historicoLocacao == null) {
			System.out.println("Nenhuma locação registrada");
			return;
		}
		
		for(int i = 0; i < historicoLocacao.length; i++) {
			Locacao locacao = historicoLocacao[i];
			if(locacao == null) continue;
			
			for(Filme filme : locacao.getListaFilme()) {
				if(filme == null) continue;
				System.out.println(locacao.getData()+ "  "+ filme.getTitulo()+ " R$:"+ filme.getValorLocacao());
			}
			System.out.println("TOTAL: R$ "+locacao.getValorTotalApagar());
			
		}
	}
	
	public void pagarDebito(double valor) {
		if(valor <= 0) {
			System.out.println("O valor tem que ser maior que 0");
			return;
		}
		if(this.saldoDevedor >= valor) {
			this.saldoDevedor -= valor;
			System.out.println("Saldo atual: "+ saldoDevedor);
			return;
		}
		System.out.println("Pagamento maior do que o saldo");
		
		
	}
	
	
	
	

}
