public interface Recarregavel {
    int TEMPO_MAXIMO = 30;
    void recarregar(int tempoMinutos);
}

public interface Autonomo {
    boolean TEM_AUTONOMIA = true;
    void dirigirAutonomo();
}
