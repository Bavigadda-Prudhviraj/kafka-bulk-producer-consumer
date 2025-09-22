package org.prudhviraj.springboot.eventHandler;

import com.launchdarkly.eventsource.EventHandler;
import com.launchdarkly.eventsource.MessageEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;

public class WikimediaChangesHandler implements EventHandler {

    private static final Logger logger = LoggerFactory.getLogger(WikimediaChangesHandler.class);
    private KafkaTemplate<String, String> kafkaTemplate;
    private String topic;

    public WikimediaChangesHandler(KafkaTemplate<String, String> kafkaTemplate, String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }
    @Override
    public void onOpen() throws Exception {
        logger.info("Connected to Wikimedia stream.");
    }

    @Override
    public void onClosed() throws Exception {
        logger.info("Disconnected from Wikimedia stream.");
    }


    @Override
    public void onMessage(String s, MessageEvent messageEvent) throws Exception {
        logger.info("onMessage() is called message data -> {}", messageEvent.getData());
        this.kafkaTemplate.send(topic, messageEvent.getData());

    }

    @Override
    public void onComment(String s) throws Exception {

    }

    @Override
    public void onError(Throwable throwable) {

    }
    // implement onOpen, onClosed, onMessage, onComment, onError
}
