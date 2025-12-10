/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import java.util.List;
import model.Jezik;
import model.Prevod;
import model.Srb_rec;

/**
 *
 * @author admin
 */
public class Controller {
    private static Controller instance;
    private DBBroker dbb;

    private Controller() {
        dbb = new DBBroker();
    }
    
    public static Controller getInstance(){
        if(instance==null)
            instance = new Controller();
        return instance;
    }

    public List<Srb_rec> ucitajSrbReci() {
        return dbb.ucitajSrbReci();
    }

    public List<Prevod> prikaziPrevode(Srb_rec selektovanaRec) {
        return dbb.prikaziPrevode(selektovanaRec);
    }

    public List<Jezik> ucitajJezike() {
        return dbb.ucitajJezike();
    }

    public List<Prevod> ucitajPrevodeReciPoJeziku(Srb_rec rec, Jezik jezik) {
        return dbb.ucitajPrevodeReciPoJeziku(rec,jezik);
    }

    public boolean unesiRec(Prevod prevod) {
        return dbb.unesiRec(prevod);
    }

    public boolean unesiReci(Srb_rec srb_rec, String[] straneReci, Jezik odabraniJezik) {
        return dbb.unesiReci(srb_rec,straneReci,odabraniJezik);
    }

   
    
    
    
}
