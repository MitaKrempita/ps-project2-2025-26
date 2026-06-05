package org.raf.consumer;

import com.rabbitmq.client.Channel;
import org.raf.config.RabbitMQConfig;
import org.raf.repository.GuidesRepository;
import org.raf.service.GuidesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import rs.raf.AdventureEventDTO;

import java.io.IOException;
import java.util.Map;

@Component
public class AdventureEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(AdventureEventConsumer.class);

    @Autowired
    private GuidesRepository guidesRepository;

    // SLUŠALAC 1: Kada se kreira avantura
    @RabbitListener(queues = RabbitMQConfig.QUEUE_CREATED)
    public void onAdventureCreated(AdventureEventDTO event) throws Exception {
        log.info("[RabbitMQ] Primljen događaj: KREIRANA avantura. Podaci: {}", event);
        try {
            if (event.getGuideId() != null) {
                guidesRepository.findById(event.getGuideId()).ifPresent(guide -> {
                    String staraBiografija = guide.getBio() != null ? guide.getBio() : "";
                    guide.setBio(staraBiografija + " [ANGAŽOVAN NA TURU ID: " + event.getAdventureId() + "]");
                    guidesRepository.save(guide);
                    log.info(">>> [RabbitMQ] Baza ažurirana! Vodič {} je angažovan.", guide.getFirstName());
                });
            } else {
                log.info(">>> Avantura ID {} je kreirana kao slobodna (nema vodiča).", event.getAdventureId());
            }
            // Spring ovde AUTOMATSKI šalje basicAck jer je metoda uspešno završena!
        } catch (Exception e) {
            log.error("Greška pri obradi kreiranja: {}", e.getMessage());
            throw e; // Spring automatski šalje nack/requeue kada se baci Exception!
        }
    }

    // SLUŠALAC 2: Kada se obriše avantura
    @RabbitListener(queues = RabbitMQConfig.QUEUE_DELETED)
    public void onAdventureDeleted(AdventureEventDTO event) throws Exception {
        log.info("[RabbitMQ] Primljen događaj: OBRISANA avantura. Podaci: {}", event);
        try {
            if (event.getGuideId() != null) {
                guidesRepository.findById(event.getGuideId()).ifPresent(guide -> {
                    if (guide.getBio() != null) {
                        guide.setBio(guide.getBio().replace(" [ANGAŽOVAN NA TURU ID: " + event.getAdventureId() + "]", ""));
                    }
                    if (guide.getRating() < 5.0) {
                        guide.setRating(Math.min(5.0, guide.getRating() + 0.1));
                    }
                    guidesRepository.save(guide);
                    log.info(">>> [RabbitMQ] Baza ažurirana! Vodič {} je ponovo slobodan.", guide.getFirstName());
                });
            }
            // Spring ovde AUTOMATSKI šalje basicAck!
        } catch (Exception e) {
            log.error("Greška pri obradi brisanja: {}", e.getMessage());
            throw e; // Spring automatski šalje nack/requeue!
        }
    }
}