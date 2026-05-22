/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import controller.KaryawanController;
import MOdel.Karyawan;
import javax.swing.*;
import javax.swing.table.DafaultTableModel;
import java.awt.event.*;
immport java.util.List;
public class KaryawanView extends  JFrame {
    jTextField tfJudul =
            new JtEXTField();
     jTextFielAlur =
            new JtEXTField();
     jTabel Tabel;
     DefaultTabelModel Model;
     MovieController controller;
     new Moive Controller();
     int selectedld = -1;
     public KaryawanView;

    @Override
    public void setTitle(String title) {
        super.setTitle(title); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
     
     
    
}

public class controller {
    movelmpl dao = 
            new Karyawan();
    public void delete (Karyawan m){
        dao.update(m);
    }
    public void delete(int id){
        dao.delete(id);
        
    }
    public list<karyawan>GetData>(){
        return .dao.getAll;
}
}
