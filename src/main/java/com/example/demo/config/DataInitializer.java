package com.example.demo.config;

import com.example.demo.model.Chamado;
import com.example.demo.model.Prioridade;
import com.example.demo.model.Status;
import com.example.demo.repository.ChamadoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.UUID;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedChamados(ChamadoRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            List<Chamado> iniciais = List.of(
                    new Chamado(UUID.randomUUID().toString(), "PC não liga", "João", "TI", Prioridade.ALTA, Status.ABERTO),
                    new Chamado(UUID.randomUUID().toString(), "Impressora sem tinta", "Maria", "Financeiro", Prioridade.MEDIA, Status.EM_ANDAMENTO),
                    new Chamado(UUID.randomUUID().toString(), "Sem acesso ao email", "Carlos", "RH", Prioridade.ALTA, Status.RESOLVIDO),
                    new Chamado(UUID.randomUUID().toString(), "Teclado quebrado", "Ana", "Marketing", Prioridade.BAIXA, Status.ABERTO),
                    new Chamado(UUID.randomUUID().toString(), "Lentidão na internet", "Pedro", "TI", Prioridade.MEDIA, Status.EM_ANDAMENTO),
                    new Chamado(UUID.randomUUID().toString(), "Instalar Photoshop", "Lucas", "Marketing", Prioridade.BAIXA, Status.RESOLVIDO),
                    new Chamado(UUID.randomUUID().toString(), "Monitor piscando", "Fernanda", "Financeiro", Prioridade.MEDIA, Status.ABERTO),
                    new Chamado(UUID.randomUUID().toString(), "Esqueci a senha do sistema", "Juliana", "Vendas", Prioridade.ALTA, Status.RESOLVIDO),
                    new Chamado(UUID.randomUUID().toString(), "Mouse não funciona", "Roberto", "Vendas", Prioridade.BAIXA, Status.ABERTO),
                    new Chamado(UUID.randomUUID().toString(), "Sistema financeiro fora do ar", "Camila", "Financeiro", Prioridade.ALTA, Status.EM_ANDAMENTO)
            );

            repository.saveAll(iniciais);
        };
    }
}
