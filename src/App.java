
import java.util.Scanner;

import enuns.Estado;
import jogo.GameContext;
import models.Jogador;
import scenes.Menu;

public class App {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        boolean Rodando = true;
        Estado estadoAtual = Estado.MENU;
        GameContext ctx = new GameContext(sc);
        Menu menu = new Menu();

        while (Rodando) {

            switch (estadoAtual) {
                case MENU:
                    estadoAtual = menu.cena(ctx);
                   break;
                case COMBATE:
                    Jogador Inimigo = new Jogador("Inimigo", 80, 5, 15, 9);

                    while (ctx.jogador.getPontosVida() > 0 && Inimigo.getPontosVida() > 0) {

                        ctx.jogador.atacar(Inimigo);
                        Thread.sleep(1000); // Pausa de 1 segundo entre os ataques
                        if (Inimigo.getPontosVida() > 0) {
                            Inimigo.atacar(ctx.jogador);
                            Thread.sleep(1000); // Pausa de 1 segundo entre os ataques
                        }

                        if (Inimigo.getPontosVida() <= 0) {
                            System.out.println("Parabéns! Você venceu o combate!");
                            estadoAtual = Estado.MENU;
                        } else if (ctx.jogador.getPontosVida() <= 0) {
                            System.out.println("Você foi derrotado!");
                            estadoAtual = Estado.MENU;
                        }
                    }
                    break;
                case SAIR:
                    System.out.println("Saindo do jogo...");
                    Thread.sleep(1000);
                    Rodando = false;
                    break;
            }
        }
         sc.close();

    }
}
