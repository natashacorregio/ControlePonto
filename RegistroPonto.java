import java.time.LocalDate;
import java.time.LocalDateTime;

public class RegistroPonto {
    private int idRegPonto;
    private Funcionario func;
    private LocalDate dataRegistro;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSaida;

    // Getters e Setters
    public int getIdRegPonto() { return idRegPonto; }
    public void setIdRegPonto(int idRegPonto) { this.idRegPonto = idRegPonto; }

    public Funcionario getFunc() { return func; }
    public void setFunc(Funcionario func) { this.func = func; }

    public LocalDate getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDate dataRegistro) { this.dataRegistro = dataRegistro; }

    public LocalDateTime getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(LocalDateTime horaEntrada) { this.horaEntrada = horaEntrada; }

    public LocalDateTime getHoraSaida() { return horaSaida; }
    public void setHoraSaida(LocalDateTime horaSaida) { this.horaSaida = horaSaida; }

    // Método para apresentar o registro
    public void apresentarRegistroPonto() {
        System.out.println("Funcionário: " + func.getNome());
        System.out.println("Data: " + dataRegistro);
        System.out.println("Entrada: " + horaEntrada);
        System.out.println("Saída: " + horaSaida);
    }
}

