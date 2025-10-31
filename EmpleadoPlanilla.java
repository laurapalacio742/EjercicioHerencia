public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajeHoraExtra;

    public EmpleadoPlanilla() {}

    public double getSalarioMensual() { return salarioMensual; }
    public void setSalarioMensual(double salarioMensual) { this.salarioMensual = salarioMensual; }
    public double getPorcentajeHoraExtra() { return porcentajeHoraExtra; }
    public void setPorcentajeHoraExtra(double porcentajeHoraExtra) { this.porcentajeHoraExtra = porcentajeHoraExtra; }

    @Override
    public void imprimirDatosPersona() {
        super.imprimirDatosPersona();
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("Porcentaje hora extra: " + porcentajeHoraExtra);
        System.out.println("------------------------------");
    }
}
