/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author admin
 */
public class Prevod {
    private int id;
    private Srb_rec srb_rec;
    private Jezik jezik;
    private String prevedenaRec;

    public Prevod() {
    }

    public Prevod(int id, Srb_rec srb_rec, Jezik jezik, String prevedenaRec) {
        this.id = id;
        this.srb_rec = srb_rec;
        this.jezik = jezik;
        this.prevedenaRec = prevedenaRec;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Srb_rec getSrb_rec() {
        return srb_rec;
    }

    public void setSrb_rec(Srb_rec srb_rec) {
        this.srb_rec = srb_rec;
    }

    public Jezik getJezik() {
        return jezik;
    }

    public void setJezik(Jezik jezik) {
        this.jezik = jezik;
    }

    public String getPrevedenaRec() {
        return prevedenaRec;
    }

    public void setPrevedenaRec(String prevedenaRec) {
        this.prevedenaRec = prevedenaRec;
    }

   
    
    
}
