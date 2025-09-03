package services;
import java.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Igor.helpdesk.domain.Chamado;
import com.Igor.helpdesk.domain.Cliente;
import com.Igor.helpdesk.domain.Tecnico;
import com.Igor.helpdesk.domain.enums.Perfil;
import com.Igor.helpdesk.domain.enums.Prioridade;
import com.Igor.helpdesk.domain.enums.Status;
import com.Igor.helpdesk.repositories.ChamadoRepository;
import com.Igor.helpdesk.repositories.ClienteRepository;
import com.Igor.helpdesk.repositories.TecnicoRepository;

@Service
public class DBService {
	
	@Autowired
	private TecnicoRepository tecnicoRepository;
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private ChamadoRepository chamadoRepository;
	public void instanciaDB(){
		Tecnico tec1 = new Tecnico(null, "Bill Gates", "76045777093", "bill@mail.com", "123");
		tec1.addPerfil(Perfil.ADMIN);
		
		Cliente cli1 = new Cliente(null, "Linus Torvalds", "70511744013", "linus@mail.com", "123");
		
		Chamado cha1 = new Chamado(null, Prioridade.MEDIA, Status.ANDAMENTO, "Chamado 01", "primeiro chamado", tec1, cli1);

		tecnicoRepository.saveAll(Arrays.asList(tec1));
		clienteRepository.saveAll(Arrays.asList(cli1));
		chamadoRepository.saveAll(Arrays.asList(cha1));
		
	}

}
