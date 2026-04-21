package es.juegos.pruebas.pelea.juego;

import java.util.ArrayList;
import java.util.Random;

class Jugador {
    String nombre;
    int vida;
    int ataque;
    int defensa;
    String habilidadEspecial;
    ArrayList<String> gritos;
    int iniciativa;

    public Jugador(String nombre, int vida, int ataque, int defensa, String habilidadEspecial, ArrayList<String> gritos
    		, int iniciativa) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidadEspecial = habilidadEspecial;
        this.gritos = gritos;
        this.iniciativa = iniciativa;
    }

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

	/**
	 * @return the habilidadEspecial
	 */
	public String getHabilidadEspecial() {
		return habilidadEspecial;
	}

	/**
	 * @param habilidadEspecial the habilidadEspecial to set
	 */
	public void setHabilidadEspecial(String habilidadEspecial) {
		this.habilidadEspecial = habilidadEspecial;
	}

	/**
	 * @return the gritos
	 */
	public ArrayList<String> getGritos() {
		return gritos;
	}

	/**
	 * @param gritos the gritos to set
	 */
	public void setGritos(ArrayList<String> gritos) {
		this.gritos = gritos;
	}

	public int atacar() {
        Random rand = new Random();
        return ataque + rand.nextInt(10);  // 
    }

    public void recibirDanio(int danio) {
        this.vida -= Math.max(0, danio - defensa);
    }

    public boolean estaVivo() {
        return vida > 0;
    }

	/**
	 * @return the iniciativa
	 */
	public int getIniciativa() {
		return iniciativa;
	}

	/**
	 * @param iniciativa the iniciativa to set
	 */
	public void setIniciativa(int iniciativa) {
		this.iniciativa = iniciativa;
	}

	@Override
	public String toString() {
		return "Nombre: " + getNombre() + "getVida: " + getVida() + "Ataque: " + getAtaque() + "Defensa: " + getDefensa()
				+ "HabilidadEspecial: " + getHabilidadEspecial() + "Gritos: " + getGritos() + "atacar:"
				+ atacar() + "estaVivo: " + estaVivo() + "Iniciativa: " + getIniciativa();
	}

	
}
