package com.generation;

import com.generation.entities.Automobile;
import com.generation.entities.Motocicletta;
import com.generation.entities.Veicolo;
import com.generation.library.BaseEntity;

import java.util.ArrayList;

public class Executable
{
	public static void main(String[] args)
	{
		Automobile a = new Automobile();
		a.setId(1L);
		a.setLitriBagagliaio(200);
		a.setNumeroPorte(5);
		a.setTarga("AAAAA");
		a.setVelMax(130);
		a.setKmPerLitro(2);

		Motocicletta m = new Motocicletta();
		m.setId(2L);
		m.setPatentino(true);
		m.setTipo("vespa");
		m.setTarga("BBBBB");
		m.setVelMax(80);
		m.setKmPerLitro(22);


		ArrayList<Veicolo> veicoli = new ArrayList<>();
		veicoli.add(a);
		veicoli.add(m);


		for(Veicolo v : veicoli)
			if(v instanceof Automobile)
			{
				Automobile aut = (Automobile) v;
				System.out.println(aut.getNumeroPorte());
			}
			else if(v instanceof Motocicletta)
				System.out.println(((Motocicletta)v).getTipo());

//		Veicolo v = m;
//
//		Motocicletta m1 = (Motocicletta)v;
//
//		//              ((Motocicletta)v) -> variabile senza nome Motocicletta innominata = (Motocicletta)v;
//		System.out.println(((Motocicletta)v).getTipo());
//
//
//		double d = 2.3;
//		int i = (int)d;
	}
}
