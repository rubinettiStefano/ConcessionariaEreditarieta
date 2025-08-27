package com.generation.entities;

import com.generation.library.BaseEntity;

public abstract class Veicolo extends BaseEntity
{
	protected String targa;
	protected double kmPerLitro;
	protected int velMax;

	public String getTarga()
	{
		return targa;
	}

	@Override
	public String toString()
	{
		return super.toString();
	}

	public void setTarga(String targa)
	{
		this.targa = targa;
	}

	public double getKmPerLitro()
	{
		return kmPerLitro;
	}

	public void setKmPerLitro(double kmPerLitro)
	{
		this.kmPerLitro = kmPerLitro;
	}

	public int getVelMax()
	{
		return velMax;
	}

	public void setVelMax(int velMax)
	{
		this.velMax = velMax;
	}

	//METODO ASTRATTO, metodo senza corpo
	public abstract double spesaAnnua();
}
