public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    public EmpleadoEventual() {}

    public double getHonorariosPorHora() { return honorariosPorHora; }
    public void setHonorariosPorHora(double honorariosPorHora) { this.honorariosPorHora = honorariosPorHora; }
    public String getFechaTerminoContrato() { return fechaTerminoContrato; }
    public void setFechaTerminoContrato(String fechaTerminoContrato) { this.fechaTerminoContrato = fechaTerminoContrato; }

    @Override
    public void imprimirDatosPersona() {
        super.imprimirDatosPersona();
        System.out.println("Honorarios por hora: " + honorariosPorHora);
        System.out.println("Fecha término contrato: " + fechaTerminoContrato);
        System.out.println("------------------------------");
    }
}
