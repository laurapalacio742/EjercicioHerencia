import java.util.ArrayList;
import java.util.List;

public class Paciente extends Persona {
    private int historiaClinica;
    private String sexo;
    private String grupoSanguineo;
    private List<String> alergias = new ArrayList<>();

    public Paciente() {}

    public int getHistoriaClinica() { return historiaClinica; }
    public void setHistoriaClinica(int historiaClinica) { this.historiaClinica = historiaClinica; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getGrupoSanguineo() { return grupoSanguineo; }
    public void setGrupoSanguineo(String grupoSanguineo) { this.grupoSanguineo = grupoSanguineo; }
    public List<String> getAlergias() { return alergias; }
    public void addAlergia(String a) { if (a != null && !a.isEmpty()) alergias.add(a); }

    @Override
    public void imprimirDatosPersona() {
        super.imprimirDatosPersona();
        System.out.println("Historia clínica: " + historiaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo sanguíneo: " + grupoSanguineo);
        if (alergias.isEmpty()) System.out.println("Alergias: Ninguna registrada.");
        else {
            System.out.println("Alergias:");
            for (String a : alergias) System.out.println("  - " + a);
        }
        System.out.println("------------------------------");
    }
}
