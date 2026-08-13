import java.sql.Time;
import java.time.LocalDate;

public class Musicas {
    public String titulo;
    public String artista;
    private double duracao;
    public LocalDate lancamento;
    public String letras;
    public Genero genero;
    public String descricao;
    public int id;
    public String ouvintes;
    public String album;
    public int reproducoes;

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        if (duracao > 0) {
            this.duracao = duracao;
        } else {
            IO.println("A duração não pode ser negativa");
        }
    }

    public String getTitulo(){
        if (titulo )
    }

}
