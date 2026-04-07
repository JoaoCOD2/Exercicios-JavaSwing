package AlunoDAO;

import AlunoDTO.AlunoDTO;
import javax.swing.JOptionPane;

public class AlunoDAO {

    public void mostrarResultado(AlunoDTO alunoDTO) {
        double media = alunoDTO.calcularMedia();

        String situacao;
        if (media >= 7) {
            situacao = "Aprovado";
        } else {
            situacao = "Reprovado";
        }

        JOptionPane.showMessageDialog(null,
            "Aluno: " + alunoDTO.getNome() +
            "\nMédia: " + media +
            "\nSituação: " + situacao);
    }
}