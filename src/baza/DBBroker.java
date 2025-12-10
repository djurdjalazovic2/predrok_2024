/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.util.List;
import model.Srb_rec;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Jezik;
import model.Prevod;

/**
 *
 * @author admin
 */
public class DBBroker {

    public List<Srb_rec> ucitajSrbReci() {
        List<Srb_rec> srb_reci = new ArrayList<>();
        String upit ="select* from srb_rec";
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("id");
                String naziv = rs.getString("naziv");
                Srb_rec rec = new Srb_rec(id, naziv);
                srb_reci.add(rec);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return srb_reci;
    }

    public List<Prevod> prikaziPrevode(Srb_rec selektovanaRec) {
        List<Prevod> prevodi = new ArrayList<>();
        
        String upit = "SELECT * FROM prevod JOIN jezik ON prevod.id_jezik = jezik.id " +
        "WHERE id_srb_rec="+selektovanaRec.getId();
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("prevod.id");
                int id_jezik = rs.getInt("id_jezik");
                String naziv_jezika = rs.getString("jezik.naziv");
                String skraceni_naziv = rs.getString("skraceni_naziv");
                Jezik jezik = new Jezik(id_jezik, naziv_jezika, skraceni_naziv);
                
                String prevedenaRec = rs.getString("prevedena_rec");
                
                Prevod prevod = new Prevod(id, selektovanaRec, jezik,prevedenaRec);
                prevodi.add(prevod);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return prevodi;
    }

    public List<Jezik> ucitajJezike() {
        List<Jezik> jezici = new ArrayList<>();
        String upit = "select* from jezik";
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("id");
                String naziv = rs.getString("naziv");
                String skraceni_naziv = rs.getString("skraceni_naziv");
                Jezik j = new Jezik(id, naziv, skraceni_naziv);
                jezici.add(j);
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return jezici;
    }

    public List<Prevod> ucitajPrevodeReciPoJeziku(Srb_rec rec, Jezik jezik) {
        List<Prevod> prevodi = new ArrayList<>();
        String upit= "SELECT* FROM prevod " +
        "WHERE id_srb_rec="+ rec.getId()+ " AND id_jezik="+jezik.getId();
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("id");
                String prevodRec = rs.getString("prevedena_rec");
                Prevod p = new Prevod(id, rec, jezik, prevodRec);
                prevodi.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return prevodi;
    }

    public boolean unesiRec(Prevod prevod) {
        
        String upit1 = "INSERT INTO srb_rec(naziv) VALUES (?)";
        try {
            PreparedStatement ps1 = Konekcija.getInstance().getConnection().prepareStatement(upit1, PreparedStatement.RETURN_GENERATED_KEYS);
            ps1.setString(1, prevod.getSrb_rec().getNaziv());
            int rez1 = ps1.executeUpdate();
            if(rez1==0)
                return false;
            else{
                ResultSet rs = ps1.getGeneratedKeys();
                if(rs.next()){
                    int id_nove_reci = rs.getInt(1);
                    prevod.getSrb_rec().setId(id_nove_reci);
                    
                    String upit = "INSERT INTO PREVOD(id_srb_rec,id_jezik,prevedena_rec) VALUES(?,?,?)";
                    PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
                    ps.setInt(1,prevod.getSrb_rec().getId());
                    ps.setInt(2, prevod.getJezik().getId());
                    ps.setString(3, prevod.getPrevedenaRec());
                    int rez = ps.executeUpdate();
                    if(rez==0)
                        return false;
                    Konekcija.getInstance().getConnection().commit();
                    return true;
                    
                    
                }
            }
            Konekcija.getInstance().getConnection().commit();
            
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
   }

    public boolean unesiReci(Srb_rec srb_rec, String[] straneReci, Jezik odabraniJezik) {
        String upit1 = "INSERT INTO SRB_REC(NAZIV) VALUES(?)";
        String upit = "INSERT INTO PREVOD (id_srb_rec, id_jezik, prevedena_rec) VALUES(?,?,?)";
        try {
            PreparedStatement ps1 = Konekcija.getInstance().getConnection().prepareStatement(upit1,PreparedStatement.RETURN_GENERATED_KEYS);
            ps1.setString(1, srb_rec.getNaziv());
            int rez1 = ps1.executeUpdate();
            if(rez1==0)
                return false;
           ResultSet rs = ps1.getGeneratedKeys();
           if(rs.next()){
               int id_nove_reci = rs.getInt(1);
               srb_rec.setId(id_nove_reci);
               for (String strRec : straneReci) {
                   Prevod prevod = new Prevod(id_nove_reci, srb_rec, odabraniJezik, strRec);
                   PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
                   ps.setInt(1, prevod.getSrb_rec().getId());
                   ps.setInt(2,prevod.getJezik().getId());
                   ps.setString(3, prevod.getPrevedenaRec());
                   int rez = ps.executeUpdate();
                   if(rez==0)
                       return false;
               }
               Konekcija.getInstance().getConnection().commit();
               return true;
           }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
       return false; 
    }


}
