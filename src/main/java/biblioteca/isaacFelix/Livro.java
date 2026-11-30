package biblioteca.isaacFelix;

import java.util.Objects;

public class Livro {

    private String titulo;
    private String autor;
    private int ano;

    public Livro(){
    }

    public Livro(String titulo,String autor,int ano){
        this.titulo = titulo;
        this.autor = autor;
        setAno(ano);
    }

    public String getTitulo(){
        return titulo;
    }
    public String getAutor(){
        return autor;
    }
    public int getAno(){
        return ano;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public void setAutor(String autor){
        this.autor = autor;
    }
    public void setAno(int ano){
        if (ano <= 0 ) {
            throw new IllegalArgumentException("Ano inválido!");
        } else{
            this.ano = ano;
        }
    }

    @Override
    public String toString() {
        return "Título: " + titulo + " | Autor: " + autor + " | Ano Lido: " + ano;
    }

    @Override
    public int hashCode() {
        String tituloPadrao = (titulo == null) ? "" : titulo.trim().toLowerCase();
        return Objects.hash(tituloPadrao);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Livro other = (Livro) obj;

        String titulo1 = (this.titulo == null) ? "" : this.titulo.trim();
        String titulo2 = (other.titulo == null) ? "" : other.titulo.trim();

        return titulo1.equalsIgnoreCase(titulo2);
    }
}


