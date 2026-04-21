package modelo;

public class Usuario {

    private String nombreCompleto;
    private int anios;
    private double pesoKg;
    private double alturaMetros;
    private double indiceMasaCorporal;
    private String categoriaIMC;

    public Usuario() {}

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getAnios() {
        return anios;
    }

    public void setAnios(int anios) {
        this.anios = anios;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public double getAlturaMetros() {
        return alturaMetros;
    }

    public void setAlturaMetros(double alturaMetros) {
        this.alturaMetros = alturaMetros;
    }

    public double getIndiceMasaCorporal() {
        return indiceMasaCorporal;
    }

    public String getCategoriaIMC() {
        return categoriaIMC;
    }

    public void calcularIndiceMasaCorporal() {
        if (alturaMetros <= 0) {
            indiceMasaCorporal = 0;
            categoriaIMC = "Error: altura inválida";
            return;
        }

        indiceMasaCorporal = pesoKg / (alturaMetros * alturaMetros);
        asignarCategoria();
    }

    private void asignarCategoria() {
        if (indiceMasaCorporal < 18.5) {
            categoriaIMC = "Bajo peso";
        } else if (indiceMasaCorporal < 25.0) {
            categoriaIMC = "Peso normal";
        } else if (indiceMasaCorporal < 30.0) {
            categoriaIMC = "Sobrepeso";
        } else if (indiceMasaCorporal < 35.0) {
            categoriaIMC = "Obesidad grado I";
        } else if (indiceMasaCorporal < 40.0) {
            categoriaIMC = "Obesidad grado II";
        } else {
            categoriaIMC = "Obesidad grado III";
        }
    }

    public double calcularPesoIdeal() {
        if (alturaMetros <= 0) return 0;
        return 22.0 * (alturaMetros * alturaMetros);
    }
}
