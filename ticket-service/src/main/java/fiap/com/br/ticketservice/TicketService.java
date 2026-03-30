package fiap.com.br.ticketservice;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.service.invoker.HttpServiceArgumentResolver;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public void purchase(Long ticketId){
        Ticket ticket = ticketRepository.findByIdForUpdate(ticketId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found")
        );

        // verificar se tem disponivel
        if(ticket.getAvailable() <= 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No ticket available");
        }

        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}

        //realizar a venda (decremento)
        ticket.setAvailable(ticket.getAvailable() - 1);

        //salvar
        //ticketRepository.save(ticket);

    }

}
