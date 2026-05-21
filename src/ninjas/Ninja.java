package ninjas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class Ninja {

    private int id;
    private String nome;
    private String jutsu;
    private String nivel;
    private int idade;
    private String vila;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getJutsu() {
        return jutsu;
    }

    public void setJutsu(String jutsu) {
        this.jutsu = jutsu;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getVila() {
        return vila;
    }

    public void setVila(String vila) {
        this.vila = vila;
    }

    public ArrayList<Ninja> listarNinjas() {
        ArrayList<Ninja> lista = new ArrayList<>();
        String query = "SELECT id, nome, jutsu, nivel, idade, vila FROM ninjas ORDER BY nome";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Ninja ninja = new Ninja();
                ninja.setId(rs.getInt("id"));
                ninja.setNome(rs.getString("nome"));
                ninja.setJutsu(rs.getString("jutsu"));
                ninja.setNivel(rs.getString("nivel"));
                ninja.setIdade(rs.getInt("idade"));
                ninja.setVila(rs.getString("vila"));
                lista.add(ninja);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar ninjas: " + e.getMessage());
        }

        return lista;
    }

    public boolean criar(String nome, String jutsu, String nivel, int idade, String vila) {
        String query = "INSERT INTO ninjas (nome, jutsu, nivel, idade, vila) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, nome);
            stmt.setString(2, jutsu);
            stmt.setString(3, nivel);
            stmt.setInt(4, idade);
            stmt.setString(5, vila);
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao inserir ninja: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String query = "DELETE FROM ninjas WHERE id = ?";

        try (Connection con = new Conexao().openConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Erro ao excluir ninja: " + e.getMessage());
            return false;
        }
    }
}
