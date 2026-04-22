import Modulos.Caminhao;
import Modulos.Pacote;
import Modulos.Rota;
import Modulos.Veiculo;

void main() {
    Veiculo caminhao = new Caminhao("ABC1234", 500, 6);
    Pacote pacote = new Pacote("BR999", 10.5);

    Rota rota = new Rota(pacote, caminhao);
    rota.iniciarEntrega();
    }

