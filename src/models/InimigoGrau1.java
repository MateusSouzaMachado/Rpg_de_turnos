package models;

import templates.TemplatePersonagem;

public class InimigoGrau1 extends TemplatePersonagem{

    public InimigoGrau1(String nome, int idade, String classe, int nivel, int pontosVida, int pontosMana, int defesa, int ataqueMaximo, int ataqueMinimo) {
        super(nome, idade, classe, nivel, pontosVida, pontosMana, defesa, ataqueMaximo, ataqueMinimo);
    }

    @Override
    public void atacar(TemplatePersonagem alvo) {
        // Implementação do ataque do inimigo grau 1
    }

    @Override
    public void defender() {
        // Implementação da defesa do inimigo grau 1
    }

    @Override
    public void receberDano(int dano) {
        // Implementação de como o inimigo grau 1 recebe dano
    }

}
