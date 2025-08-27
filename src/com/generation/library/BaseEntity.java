package com.generation.library;

//CLASSE ASTRATTA
//Classe di cui non è possibile creare oggetti
//classe che non può essere istanziata
public abstract class BaseEntity
{
	protected Long id;

	public Long getId()
	{
		return id;
	}

	public void setId(Long id)
	{
		this.id = id;
	}
}
