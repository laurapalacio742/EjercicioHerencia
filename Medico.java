public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private int numeroConsultorio;

    public Medico() {}

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public int getNumeroConsultorio() { return numeroConsultorio; }
    public void setNumeroConsultorio(int numeroConsultorio) { this.numeroConsultorio = numeroConsultorio; }

    @Override
    public void imprimirDatosPersona() {
        super.imprimirDatosPersona();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Número consultorio: " + numeroConsultorio);
        System.out.println("------------------------------");
    }
}
