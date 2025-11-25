package application;

import java.io.Serializable;

public class Task implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String descrip;
	private String date;
	private double rating;
	private double weith;
	private boolean status;
	private char cutoff;
	Task next;
	Task prev;

	public Task(String name, String descrip, String date, double rating, double weith, boolean status, char cutoff) {
		this.name = name;
		this.descrip = descrip;
		this.date = date;
		this.status = status;
		this.rating = rating;
		this.weith = weith;
		this.cutoff = cutoff;
		this.next = null;
		this.prev = null;
	}

	public String getName() {
		return name;
	}
	public String getDescrip() {
		return descrip;
	}
	public String getDate() {
		return date;
	}
	public boolean isStatus() {
		return status;
	}
	public double getRating() {
		return rating;
	}
	public double getWeith() {
		return weith;
	}
	public char getCutoff() {
		return cutoff;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDescrip(String description) {
		this.descrip = description;
	}
	public void setFecha(String date) {
		this.date = date;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public void setWeith(double weith) {
		this.weith = weith;
	}
	public void setCutoff(char cutoff) {
		this.cutoff = cutoff;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
}