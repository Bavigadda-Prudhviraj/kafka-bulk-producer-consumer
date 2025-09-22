package org.prudhvi.springboot.consumer;

import org.prudhvi.springboot.entity.WikimediaData;
import org.prudhvi.springboot.repository.WikimediaDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaDataConsumer {
    public static final Logger logger = LoggerFactory.getLogger(KafkaDataConsumer.class);
    WikimediaDataRepository wikimediaDataRepository;
    public KafkaDataConsumer(WikimediaDataRepository wikimediaDataRepository) {
        this.wikimediaDataRepository = wikimediaDataRepository;
    }

    @KafkaListener(
            topics = "wikimedia_recentChange",
            groupId = "wiki-consumer-group")
    public void consume(String data) {
        logger.info("Consumed data: " + data);
        wikimediaDataRepository.save(new WikimediaData(data));
    }
}
