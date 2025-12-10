/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Prevod;

/**
 *
 * @author admin
 */
public class ModelTabelePrevodi extends AbstractTableModel {
    
    private final String[] kolone ={"ID", "SRPSKA REC","JEZIK","PREVEDENA REC"};
    List<Prevod> prevodi = new ArrayList<>();
    
    public ModelTabelePrevodi(){
        
    }
    public ModelTabelePrevodi(List<Prevod> prevodi){
        this.prevodi = prevodi;
    }

    public List<Prevod> getPrevodi() {
        return prevodi;
    }
    
    @Override
    public int getRowCount() {
        return prevodi.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }
    

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Prevod p = prevodi.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> p.getId();
            case 1 -> p.getSrb_rec();
            case 2 -> p.getJezik();
            case 3 -> p.getPrevedenaRec();
            default -> "N/A";
        };
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column]; 
    }
    
    
    
    
}
