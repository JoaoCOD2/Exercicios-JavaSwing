package DAO;

import DTO.UsuarioDTO;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    public void salvarUsuario(UsuarioDTO usuarioDTO) {
        JOptionPane.showMessageDialog(null,
            "Dados cadastrados:\n" + usuarioDTO.toString());
    }
}