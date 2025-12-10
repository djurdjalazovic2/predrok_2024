/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author admin
 */
public class Jezik {
    private int id;
    private String naziv;
    private String skraceni_naziv;

    public Jezik() {
    }

    public Jezik(int id, String naziv, String skraceni_naziv) {
        this.id = id;
        this.naziv = naziv;
        this.skraceni_naziv = skraceni_naziv;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getSkraceni_naziv() {
        return skraceni_naziv;
    }

    public void setSkraceni_naziv(String skraceni_naziv) {
        this.skraceni_naziv = skraceni_naziv;
    }

    @Override
    public String toString() {
        return naziv;
    }
    
    
    
    
}
