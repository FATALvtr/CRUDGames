package dao;

import Model.UsuarioModel;
import controller.ConnectionMySql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioDao {
    
    private Connection connection;

    public UsuarioDao(Connection connection) {
        this.connection = new ConnectionMySql().getConnection();
    }

    public void adicionar(UsuarioModel usuario) {
        String sql = "INSERT INTO jogo(nomeGame,plataforma,preco)VALUES(?,?,?)";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, usuario.getNomeGame());
            ps.setString(2, usuario.getPlataforma());
            ps.setDouble(3, usuario.getPreco());
            
            ps.execute();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar! ERRO DAO "
                    + "Classe UsuarioDAO");
            throw new RuntimeException(e);
        }
    }

    public List<UsuarioModel> leitura(){
        connection = new ConnectionMySql().getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        List<UsuarioModel> usuarioArray = new ArrayList<>();
        
        try {
            ps = connection.prepareStatement("SELECT * FROM jogo");
            
            rs = ps.executeQuery();
            
            while (rs.next()) {
                UsuarioModel u = new UsuarioModel();
                u.setIdJogo     (rs.getInt      ("idJogo"));
                u.setNomeGame   (rs.getString   ("nomeGame"));
                u.setPlataforma (rs.getString   ("plataforma"));
                u.setPreco      (rs.getDouble   ("preco"));
            
                usuarioArray.add(u);
            }
            
            JOptionPane.showMessageDialog(null, "Lista DAO funcionou");    
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Erro Listar DAO");
            throw new RuntimeException(e);
        }
        return usuarioArray;
    }
    
    public void deletar(UsuarioModel usuario){
                String sql = "DELETE FROM jogo WHERE idJogo = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, usuario.getIdJogo());
            ps.execute();
            JOptionPane.showMessageDialog(null, "Excluir DAO Deu BOM");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao Excluir - CLASSE DAO");
            throw new RuntimeException(e);
        }
    }
    
    public void editar(UsuarioModel usuario){
        String sql = "UPDATE jogo SET nomeGame = ?, plataforma = ?, preco = ? WHERE idJogo = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString    (1, usuario.getNomeGame());
            ps.setString    (2, usuario.getPlataforma());
            ps.setDouble    (3, usuario.getPreco());
            ps.setInt       (4, usuario.getIdJogo());
            
            ps.execute();
            ps.close();
            
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar! ERRO DAO "
                    + "Classe UsuarioDAO");
            throw new RuntimeException(e);
        }
    }
}


