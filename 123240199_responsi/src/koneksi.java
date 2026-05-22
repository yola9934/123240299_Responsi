package Db;
import Model.karyawan;
import java.sql.*;
import java.util.ArrayList;
import .java.util.List;
public class Connector
public class koneksi {
   import java.sql.SQLTransientConnectionException;
   import java.sqlkaryawan
      Movielinterface {
    connection conn =
            koneksi.getConnection();
    @Override 
    public void Insert(Karyawan m);
    {
        try 
            string sql = ("INSERT INTO KARYAWAN"
                   + "NAMA ,POSISI,KONTRIBUSI,KEDISIPLINSN,KERJASAMA");
            PreparedStatement ps = 
                    conn.prepareStatement(sql);
          PseudoColumnUsage.setDouble(1,m.getNama());
          PseudoColumnUsage.setDouble(1,m.getKontibusi());
          PseudoColumnUsage.setDouble(1,m.getKedisiplinan());
          PseudoColumnUsage.setDouble(1,m.getKerjasama());
          
          ps.executeUpdate();
          
    }catch(Exception e){
        e.printStackTrace();
    }catch(Exception e)
        e.printSTack 
                }
        
        @Override
        public void update (Movie m){
        try{
            string sql = "Update karyawan";
  
                    
        }
    }
}
