import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModeloDatos {
    private Map<String, Paciente> mapaPacientes = new HashMap<>();
    private Map<String, EmpleadoEventual> mapaEmpleadosEventuales = new HashMap<>();
    private Map<String, EmpleadoPlanilla> mapaEmpleadosPlanilla = new HashMap<>();
    private Map<String, Medico> mapaMedicos = new HashMap<>();
    private List<CitaMedica> listaCitas = new ArrayList<>();

    public Map<String, Paciente> getMapaPacientes() { return mapaPacientes; }
    public Map<String, EmpleadoEventual> getMapaEmpleadosEventuales() { return mapaEmpleadosEventuales; }
    public Map<String, EmpleadoPlanilla> getMapaEmpleadosPlanilla() { return mapaEmpleadosPlanilla; }
    public Map<String, Medico> getMapaMedicos() { return mapaMedicos; }
    public List<CitaMedica> getListaCitas() { return listaCitas; }

    public void registrarPaciente(Paciente p) {
        if (p == null || p.getDni() == null || p.getDni().isEmpty()) return;
        if (mapaPacientes.containsKey(p.getDni())) return;
        mapaPacientes.put(p.getDni(), p);
    }

    public void registrarEmpleadoEventual(EmpleadoEventual e) {
        if (e == null || e.getDni() == null || e.getDni().isEmpty()) return;
        if (mapaEmpleadosEventuales.containsKey(e.getDni())) return;
        mapaEmpleadosEventuales.put(e.getDni(), e);
    }

    public void registrarEmpleadoPlanilla(EmpleadoPlanilla e) {
        if (e == null || e.getDni() == null || e.getDni().isEmpty()) return;
        if (mapaEmpleadosPlanilla.containsKey(e.getDni())) return;
        mapaEmpleadosPlanilla.put(e.getDni(), e);
    }

    public void registrarMedico(Medico m) {
        if (m == null || m.getDni() == null || m.getDni().isEmpty()) return;
        if (mapaMedicos.containsKey(m.getDni())) return;
        mapaMedicos.put(m.getDni(), m);
        mapaEmpleadosPlanilla.put(m.getDni(), m);
    }

    public void registrarCita(CitaMedica c) {
        if (c == null) return;
        listaCitas.add(c);
    }

    public void imprimirPacientes() {
        System.out.println("\n--- PACIENTES ---");
        if (mapaPacientes.isEmpty()) { System.out.println("No hay pacientes."); return; }
        for (Paciente p : mapaPacientes.values()) p.imprimirDatosPersona();
    }

    public void imprimirEmpleadosEventuales() {
        System.out.println("\n--- EMPLEADOS EVENTUALES ---");
        if (mapaEmpleadosEventuales.isEmpty()) { System.out.println("No hay empleados eventuales."); return; }
        for (EmpleadoEventual e : mapaEmpleadosEventuales.values()) e.imprimirDatosPersona();
    }

    public void imprimirEmpleadosPlanilla() {
        System.out.println("\n--- EMPLEADOS POR PLANILLA ---");
        if (mapaEmpleadosPlanilla.isEmpty()) System.out.println("No hay empleados por planilla.");
        else for (EmpleadoPlanilla e : mapaEmpleadosPlanilla.values()) e.imprimirDatosPersona();

        System.out.println("\n--- MEDICOS (tipo planilla) ---");
        if (mapaMedicos.isEmpty()) System.out.println("No hay médicos.");
        else for (Medico m : mapaMedicos.values()) m.imprimirDatosPersona();
    }

    public void imprimirCitas() {
        System.out.println("\n--- CITAS MÉDICAS ---");
        if (listaCitas.isEmpty()) { System.out.println("No hay citas."); return; }
        for (CitaMedica c : listaCitas) c.imprimirCita();
    }
}
