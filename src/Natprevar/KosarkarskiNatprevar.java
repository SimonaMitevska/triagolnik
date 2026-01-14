package Natprevar;

public class KosarkarskiNatprevar {
	
	public Tim domakjin, gostin;
	public int brojPoeniDomakjin, brojPoeniGostin;
	
	public KosarkarskiNatprevar (Tim d, Tim g) {
		domakjin = d;
		gostin = g;
	}
	
	public void domakjinPoentira (int brojPoeni) {
	brojPoeniDomakjin += brojPoeni;
	}
	
	public void gostininPoentira (int brojPoeni) {
	brojPoeniGostin += brojPoeni;
	}
	
	public void pobednikNaNatprevarot () {
		if (brojPoeniDomakjin > brojPoeniGostin)
			System.out.println ("Pobednik e " + domakjin);
		
		else if (brojPoeniDomakjin < brojPoeniGostin)
			System.out.println ("Pobednik e " + gostin);
		
		else 
		System.out.println ("Nereseno (prodolzetoci)");			
}
}
