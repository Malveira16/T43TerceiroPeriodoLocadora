package classes;

public class Main {
	public static void main(String args[]) {
		Cliente joao = new Cliente("João", "12363584706", "Rua 1", "81927846640");
		Cliente evelyn = new Cliente("Evelyn", "93837485026", "Rua 2", "86972946630");
		Cliente igor = new Cliente("Igor", "37920457339", "Rua 3", "81937404836");
		
	    Conta contaJoao = new Conta(joao, 1);
	    Conta contaEvelyn = new Conta(evelyn, 2);
	    Conta contaIgor = new Conta(igor, 3);
	    
	    Filme f1 = new Filme("Gladiador", 2000, "Drama/Ação", 5);
	    Filme f2 = new Filme("Toy Story", 1995, "Infantil/Aventura", 5);
	    Filme f3 = new Filme("Jumanji", 1995, "Aventura", 5);
	    Filme f4 = new Filme("Jurassic Park", 1993, "Aventura/Ação", 5);
	    Filme f5 = new Filme("Star Wars: O império contra-ataca", 1980, "Aventura/Ação", 5);
	    Filme f6 = new Filme("Sociedade dos poetas mortos", 1989, "Drama", 5);
	    Filme f7 = new Filme("Nacho Libre", 2006, "Comédia", 5);
	    Filme f8 = new Filme("Escola de Rock", 2003, "Comédia", 5);
	    Filme f9 = new Filme("Cidade de Deus", 2002, "Drama/Ação", 5);
	    Filme f10 = new Filme("Bastardos Inglórios", 2009, "Guerra/Ação", 5);
	    
	    contaJoao.LocarFilmes(new Filme[] {f1, f2, f3});
	    contaJoao.LocarFilmes(new Filme[] {f4, f5, f6});
	    contaJoao.LocarFilmes(new Filme[] {f5, f8, f10});
	    contaJoao.LocarFilmes(new Filme[] {f1, f2, f3});
	    contaEvelyn.LocarFilmes(new Filme[] {f1, f10, f5});
	    contaEvelyn.LocarFilmes(new Filme[] {f3, f7, f9});
	    contaEvelyn.LocarFilmes(new Filme[] {f8, f4, f5});
	    contaEvelyn.LocarFilmes(new Filme[] {f6, f3, f9});
	    contaIgor.LocarFilmes(new Filme[] {f3, f5, f1});
	    contaIgor.LocarFilmes(new Filme[] {f6, f9, f2});
	    contaIgor.LocarFilmes(new Filme[] {f4, f8, f3});
	    
	    contaJoao.ExtratoHistorico();
	    contaEvelyn.ExtratoHistorico();
	    contaIgor.ExtratoHistorico();
	}

}
