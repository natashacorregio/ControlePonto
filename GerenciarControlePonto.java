import java.time.LocalDate;
import java.time.LocalDateTime;

public class GerenciarControlePonto {
    public static void main(String[] args) throws InterruptedException {
        // Criando os funcionários
        Gerente gerente = new Gerente();
        gerente.setNome("Carlos");
        gerente.setCpf("12345678900");
        gerente.setCargo("Gerente");
        gerente.setLogin("carlos123");
        gerente.setSenha("senha123");

        Secretaria secretaria = new Secretaria();
        secretaria.setNome("Ana");
        secretaria.setCpf("98765432100");
        secretaria.setCargo("Secretária");
        secretaria.setTelefone("12345678");
        secretaria.setRamal("123");

        Operador operador = new Operador();
        operador.setNome("João");
        operador.setCpf("11223344556");
        operador.setCargo("Operador");
        operador.setValorHora(15.50);

        // Criando o registro de ponto
        RegistroPonto registro = new RegistroPonto();
        registro.setDataRegistro(LocalDate.now());

        // Registrando entrada do gerente
        registro.setFunc(gerente);
        registro.setHoraEntrada(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println(); // Espaço entre os registros
        Thread.sleep(1000); // Pausa de 1 segundo entre os registros

        // Registrando entrada do operador
        registro.setFunc(operador);
        registro.setHoraEntrada(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println(); // Espaço entre os registros
        Thread.sleep(1000); // Pausa de 1 segundo entre os registros

        // Registrando entrada da secretária
        registro.setFunc(secretaria);
        registro.setHoraEntrada(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println(); // Espaço entre os registros
        Thread.sleep(1000); // Pausa de 1 segundo entre os registros

        // Registrando saída do gerente
        registro.setFunc(gerente);
        registro.setHoraSaida(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println(); // Espaço entre os registros
        Thread.sleep(1000); // Pausa de 1 segundo entre os registros

        // Registrando saída do operador
        registro.setFunc(operador);
        registro.setHoraSaida(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println(); // Espaço entre os registros
        Thread.sleep(1000); // Pausa de 1 segundo entre os registros

        // Registrando saída da secretária
        registro.setFunc(secretaria);
        registro.setHoraSaida(LocalDateTime.now());
        registro.apresentarRegistroPonto();
    }
}

