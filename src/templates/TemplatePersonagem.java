package templates;

import java.util.Random;

public abstract class TemplatePersonagem {

    Random random = new Random();

    protected String nome;
    protected int pontosVida;
    protected int pontosMana;
    protected int defesa;
    protected int ataqueMaximo;
    protected int ataqueMinimo;
    protected static final Random dado = new Random();
    

    public TemplatePersonagem(String nome, int pontosVida, int defesa, int ataqueMaximo, int ataqueMinimo) {
        this.nome = nome;
        this.pontosVida = pontosVida;
        this.defesa = defesa;
        this.ataqueMaximo = ataqueMaximo;
        this.ataqueMinimo = ataqueMinimo;
    }

    public abstract void atacar(TemplatePersonagem alvo);

    public abstract void defender();

    public abstract void receberDano(int dano);

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontosVida() {
        return pontosVida;
    }

    public void setPontosVida(int pontosVida) {
        this.pontosVida = pontosVida;
    }

    
}
