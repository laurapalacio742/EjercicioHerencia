public class Empleado extends Persona {
    private String codigoEmpleado;
    private int horasExtras;
    private String fechaIngreso;
    private String area;
    private String cargo;

    public Empleado() {}

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public int getHorasExtras() { return horasExtras; }
    public void setHorasExtras(int horasExtras) { this.horasExtras = horasExtras; }
    public String getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(String fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    @Override
    public void imprimirDatosPersona() {
        super.imprimirDatosPersona();
        System.out.println("Código empleado: " + codigoEmpleado);
        System.out.println("Horas extras: " + horasExtras);
        System.out.println("Fecha ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
        System.out.println("------------------------------");
    }
}
