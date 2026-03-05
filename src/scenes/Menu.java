package scenes;

import enuns.Estado;
import jogo.CriacaoPersonagem;
import jogo.GameContext;

public class Menu {

    public Estado cena(GameContext ctx) {
        System.out.println("Ben-vindo a Codverse! Escolha uma opção:");
        System.out.println("1. Começar" + "\n" + "2. Sair");

        int op = ctx.sc.nextInt();
        ctx.sc.nextLine();

        if (op == 1) {
            System.out.println("Digite o nome do seu personagem: ");
            String nome = ctx.sc.nextLine();
            int classe;
            do{
            System.out.println("Escolha sua classe: " + "\n" + "1. Guerreiro...");
             classe = ctx.sc.nextInt();
            ctx.sc.nextLine();

            ctx.jogador = CriacaoPersonagem.escolhendoClasse(classe, nome);
            }while(classe != 1);

            if (ctx.jogador == null) {
                System.out.println("Você precisa criar um personagem primeiro!");
                return Estado.MENU;
                
            }
            return Estado.COMBATE;

        } else if (op == 2) {
            return Estado.SAIR;
        } else {
            System.out.println("Opção inválida! Tente novamente.");
        }
        return Estado.MENU;
    }

}
