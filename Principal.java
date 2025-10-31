public class Principal {
    public static void main(String[] args) {
        ModeloDatos modelo = new ModeloDatos();

        Paciente p1 = new Paciente();
        p1.setDni("1001"); p1.setNombre("Ana"); p1.setApellido("Lopez"); p1.setFechaNacimiento("01/01/1990"); p1.setDireccion("Calle 1"); p1.setCiudad("Armenia"); p1.setHistoriaClinica(123); p1.setSexo("F"); p1.setGrupoSanguineo("O+"); p1.addAlergia("Penicilina");
        Paciente p2 = new Paciente();
        p2.setDni("1002"); p2.setNombre("Carlos"); p2.setApellido("Perez"); p2.setFechaNacimiento("05/05/1985"); p2.setDireccion("Calle 2"); p2.setCiudad("Pereira"); p2.setHistoriaClinica(456); p2.setSexo("M"); p2.setGrupoSanguineo("A-");

        modelo.registrarPaciente(p1);
        modelo.registrarPaciente(p2);

        
        EmpleadoEventual ee = new EmpleadoEventual();
        ee.setDni("2001"); ee.setNombre("Laura"); ee.setApellido("Cataño"); ee.setCodigoEmpleado("E-01"); ee.setFechaIngreso("10/02/2023"); ee.setHonorariosPorHora(25000); ee.setFechaTerminoContrato("10/08/2023");
        modelo.registrarEmpleadoEventual(ee);

        EmpleadoPlanilla ep = new EmpleadoPlanilla();
        ep.setDni("3001"); ep.setNombre("Mariana"); ep.setApellido("Gomez"); ep.setCodigoEmpleado("P-01"); ep.setFechaIngreso("12/03/2020"); ep.setArea("Administración"); ep.setCargo("Auxiliar"); ep.setSalarioMensual(1200000); ep.setPorcentajeHoraExtra(0.25);
        modelo.registrarEmpleadoPlanilla(ep);

        Medico m = new Medico();
        m.setDni("4001"); m.setNombre("Juan"); m.setApellido("Ramirez"); m.setCodigoEmpleado("M-01"); m.setFechaIngreso("01/01/2015"); m.setArea("Medicina"); m.setCargo("Médico"); m.setSalarioMensual(4000000); m.setPorcentajeHoraExtra(0.50);
        m.setEspecialidad("Medicina General"); m.setNumeroConsultorio(12);
        modelo.registrarMedico(m);

        CitaMedica cita = new CitaMedica(p1, m, "20/10/2025", "10:00", "Consulta general");
        modelo.registrarCita(cita);

        modelo.imprimirPacientes();
        modelo.imprimirEmpleadosEventuales();
        modelo.imprimirEmpleadosPlanilla();
        modelo.imprimirCitas();
    }
}
