package es.juegos.pruebas.pelea.juego;

import java.util.Random;

class Enemigo {
    String nombre;
    int vida;
    int ataque;
    int defensa;

    /**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the vida
	 */
	public int getVida() {
		return vida;
	}

	/**
	 * @param vida the vida to set
	 */
	public void setVida(int vida) {
		this.vida = vida;
	}

	/**
	 * @return the ataque
	 */
	public int getAtaque() {
		return ataque;
	}

	/**
	 * @param ataque the ataque to set
	 */
	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}

	/**
	 * @return the defensa
	 */
	public int getDefensa() {
		return defensa;
	}

	/**
	 * @param defensa the defensa to set
	 */
	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}

	public Enemigo(String nombre, int vida, int ataque, int defensa) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public int atacar() {
        Random rand = new Random();
        return ataque + rand.nextInt(10);  // Ataque con un pequeño factor aleatorio
    }

    public void recibirDanio(int danio) {
        this.vida -= Math.max(0, danio - defensa);  // Restar daño con defensa
    }

    public boolean estaVivo() {
        return vida > 0;
    }

	@Override
	public String toString() {
		return "Nombre: " + getNombre() + "getVida: " + getVida() + "Ataque: " + getAtaque() + "Defensa: " + getDefensa()
		+ "atacar: "+ atacar() + "estaVivo: " + estaVivo();
	}
}


