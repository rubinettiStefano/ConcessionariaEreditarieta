package com.generation.entities;

public class Automobile extends Veicolo
{
	private int litriBagagliaio;
	private int numeroPorte;

	public int getLitriBagagliaio()
	{
		return litriBagagliaio;
	}

	public void setLitriBagagliaio(int litriBagagliaio)
	{
		this.litriBagagliaio = litriBagagliaio;
	}

	public int getNumeroPorte()
	{
		return numeroPorte;
	}

	public void setNumeroPorte(int numeroPorte)
	{
		this.numeroPorte = numeroPorte;
	}

	@Override
	public double spesaAnnua()
	{
		return 1000 + numeroPorte*100;
	}
}
