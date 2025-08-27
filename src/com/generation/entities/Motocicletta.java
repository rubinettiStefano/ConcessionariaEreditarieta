package com.generation.entities;

public class Motocicletta extends Veicolo
{
	private String tipo;//stradale,naked,enduro,touring,ecc...
	private boolean patentino;

	public String getTipo()
	{
		return tipo;
	}

	public void setTipo(String tipo)
	{
		this.tipo = tipo;
	}

	public boolean isPatentino()
	{
		return patentino;
	}

	public void setPatentino(boolean patentino)
	{
		this.patentino = patentino;
	}

	@Override
	public double spesaAnnua()
	{
		switch (tipo)
		{
			case "stradale" -> {	return 1000;}
			case "naked" -> {	return 1500;}
			default -> 	{	return 100;}

		}
	}
}
