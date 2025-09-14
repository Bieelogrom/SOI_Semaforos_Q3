package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Semaphore;

import controller.Atleta;

public class Main {
	public static void main(String[] args) {
		Semaphore armas = new Semaphore(5);
		List<Atleta> atletas = new ArrayList<>();
		
        for (int i = 1; i <= 25; i++) {
            Atleta atleta = new Atleta(i, armas);
            atletas.add(atleta);
            atleta.start();
        }
        
        for (Atleta atleta : atletas) {
            try {
                atleta.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // ordena pelo total de pontos (maior primeiro)
        atletas.sort(Comparator.comparingInt(Atleta::getPontosTotais).reversed());

        System.out.println("\n===== RANKING FINAL =====");
        int posicao = 1;
        for (Atleta atleta : atletas) {
            System.out.printf("%dº lugar - Atleta %d: %d pontos%n",
                    posicao, atleta.getIdAtleta(), atleta.getPontosTotais());
            posicao++;
        }
	}
}
