public class Entrenador {

    private String nombre;

    private Digimon digimon1;
    private Digimon digimon2;
    private Digimon digimon3;
    private Digimon digimon4;

    private boolean utilizado1;
    private boolean utilizado2;
    private boolean utilizado3;
    private boolean utilizado4;

    private int rondasGanadas;

    public Entrenador(String nombre) {

        this.nombre = nombre;

        this.utilizado1 = false;
        this.utilizado2 = false;
        this.utilizado3 = false;
        this.utilizado4 = false;

        this.rondasGanadas = 0;
    }

    public void agregarDigimon(Digimon digimon, int posicion) {

        if (posicion == 1) {
            digimon1 = digimon;

        } else if (posicion == 2) {
            digimon2 = digimon;

        } else if (posicion == 3) {
            digimon3 = digimon;

        } else if (posicion == 4) {
            digimon4 = digimon;
        }
    }

    public Digimon seleccionarDigimon(int posicion) {

        if (posicion == 1 && !utilizado1 && digimon1 != null) {
            utilizado1 = true;
            return digimon1;
        }

        if (posicion == 2 && !utilizado2 && digimon2 != null) {
            utilizado2 = true;
            return digimon2;
        }

        if (posicion == 3 && !utilizado3 && digimon3 != null) {
            utilizado3 = true;
            return digimon3;
        }

        if (posicion == 4 && !utilizado4 && digimon4 != null) {
            utilizado4 = true;
            return digimon4;
        }

        return null;
    }

    public boolean estaDisponible(int posicion) {

        if (posicion == 1) {
            return digimon1 != null && !utilizado1;
        }

        if (posicion == 2) {
            return digimon2 != null && !utilizado2;
        }

        if (posicion == 3) {
            return digimon3 != null && !utilizado3;
        }

        if (posicion == 4) {
            return digimon4 != null && !utilizado4;
        }

        return false;
    }

    public Digimon getDigimon(int posicion) {

        if (posicion == 1) {
            return digimon1;
        }

        if (posicion == 2) {
            return digimon2;
        }

        if (posicion == 3) {
            return digimon3;
        }

        if (posicion == 4) {
            return digimon4;
        }

        return null;
    }

    public void registrarVictoria() {
        rondasGanadas++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getRondasGanadas() {
        return rondasGanadas;
    }
}