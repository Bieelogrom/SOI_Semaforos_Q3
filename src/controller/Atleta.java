package controller;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Atleta extends Thread {
	private int id;
	private int pontosCorrida;
	private int pontosTiro;
	private int pontosTotais;
	private Semaphore armas;
	private Random rnd = new Random();
	
	private static int colocacaoAtual = 1;
	
	public Atleta(int id, Semaphore armas) {
        this.id = id;
        this.armas = armas;
    }
	
	
	public int getPontosTotais() {
		return pontosTotais;
	}



	public void setPontosTotais(int pontosTotais) {
		this.pontosTotais = pontosTotais;
	}


	public int getIdAtleta() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	@Override
	public void run() {
		try {
			correr();
			atirar();
			pedalar();
			finalizar();
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}
	}

	private void finalizar() {
	      synchronized (Atleta.class) {
	            // atribui pontos de colocação
	            pontosCorrida = 250 - ((colocacaoAtual - 1) * 10);
	            colocacaoAtual++;
	        }
	        pontosTotais = pontosCorrida + pontosTiro;
	        System.out.printf("Atleta %d finalizou! Pontos corrida=%d, pontos tiro=%d, TOTAL=%d%n",
	                id, pontosCorrida, pontosTiro, pontosTotais);
	}

	private void pedalar() throws Exception {
		// TODO Auto-generated method stub
		int distancia = 5000;
		System.out.printf("Atleta %d iniciou a pedalada.%n",id);
		while(distancia > 0) {
			int passos = 30 + rnd.nextInt(11);
			distancia -= passos;
			Thread.sleep(40);
		}
		System.out.printf("Atleta %d terminou o ciclismo.%n", id);
	}

	private void atirar(){
		try {
			armas.acquire();
			System.out.printf("Atleta %d iniciou o tiro.%n",id);
			
			for(int i = 0; i < 3; i++) {
				int tempoTiro = 500 + rnd.nextInt(2501);
				Thread.sleep(tempoTiro);
				int pontos = rnd.nextInt(11);
				pontosTiro += pontos;
				System.out.printf("Atleta %d fez o tiro %d: %d pontos.%n", id, i, pontos);
			}
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
	        System.out.printf("Atleta %d terminou os tiros (total %d pontos).%n", id, pontosTiro);
	        armas.release(); // libera a arma para outro atleta
		}
	}

	private void correr() throws Exception {
		int distancia = 3000;
		System.out.printf("Atleta %d iniciou a corrida.%n", id);
		while(distancia > 0) {
			int passos = rnd.nextInt(6);
			distancia -= passos;
			Thread.sleep(30);
		}
		System.out.printf("Atleta %d terminou a corrida.%n",id);
	}
	
	
	
}
