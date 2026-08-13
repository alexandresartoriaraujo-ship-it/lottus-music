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
    public  void setTitulo(String titulo){
        this . titulo = titulo;

    }
    public void setArtista(String artista){
        this . artista = artista;
    }
    public void setAnoDeLancamento(String anoDeLancamento){
        this. anoDeLancamento = anoDeLancamento;
    }
    public void setLetras(String letras){
        this. letras = letras;
    }

    public void setGenero(String genero){
        this. genero = genero;
    }
    public void setDescricao(String descricao){
        this. descricao = descricao;
    }
    public void setOuvintes(int ouvintes){
        this. ouvintes = ouvintes;
    }
    public void setAlbum(String album){
        this. album = album;
    }
    public void setImgCapa(String imgCapa){
        this. imgCapa = imgCapa;

    }
