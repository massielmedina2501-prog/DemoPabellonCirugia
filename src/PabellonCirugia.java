public class PabellonCirugia {

    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = Estado.DISPONIBLE;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }


    public String toString() {
        return "Numero: " + numero +
                ", Especialidad: " + especialidad +
                ", Estado: " + estado;
    }


    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        PabellonCirugia otro = (PabellonCirugia) obj;

        return this.numero == otro.numero &&
                this.especialidad.equals(otro.especialidad);
    }
}