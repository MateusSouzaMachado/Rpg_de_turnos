package models;

import templates.TemplatePersonagem;

public class Guerreiro extends TemplatePersonagem{
    public Guerreiro(String nome, int idade, String classe, int nivel, int pontosVida, int pontosMana, int defesa, int ataqueMaximo, int ataqueMinimo) {
        super(nome, idade, classe, nivel, pontosVida, pontosMana, defesa, ataqueMaximo, ataqueMinimo);
    }

    @Override
    public void atacar(TemplatePersonagem alvo) {
        
        System.out.println(this.nome + " ataca " + alvo.getNome());

        int dano = dado.nextInt(ataqueMaximo - ataqueMinimo ) + ataqueMinimo;
        
        alvo.receberDano(dano);
    }

    @Override
    public void defender() {
        // Implementação da defesa do guerreiro
    }

    @Override
    public void receberDano(int dano) {

        this.pontosVida -= dano;

        
        
    }

}
