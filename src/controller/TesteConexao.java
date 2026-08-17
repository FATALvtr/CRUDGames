package controller;

import dao.UsuarioDao;
import Model.UsuarioModel;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;


public class TesteConexao {
    public static void main(String[] args)throws SQLException{
        
        Connection connection = new ConnectionMySql().getConnection();
        JOptionPane.showMessageDialog(null, "Conexão Estabelecida!");
        connection.close();
        
        //TESTEEE
        UsuarioModel u1 = new UsuarioModel();
        UsuarioDao ud = new UsuarioDao(connection);
        
        u1.setNomeGame("Poy Poy");
        u1.setPlataforma("PlayStation");
        u1.setPreco(99.90);
        
        
        /* Teste de formatação de dados
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data = LocalDate.parse(txNascimento.getText(), formato);
        u.setNascimento(Date.valueOf(data));
        */
  
            
    }
}