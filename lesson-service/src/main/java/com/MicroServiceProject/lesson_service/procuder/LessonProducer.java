package com.MicroServiceProject.lesson_service.procuder;

import com.MicroServiceProject.lesson_service.model.Lesson;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class LessonProducer {

    @Autowired
    KafkaTemplate<Long, String> kafkaTemplate;

    @Autowired
    ObjectMapper objectMapper;

    public void sendLessonTopic(Lesson lesson) throws JsonProcessingException {

        Long id = lesson.getId();

        String value = objectMapper.writeValueAsString(lesson);

        CompletableFuture<SendResult<Long, String>> completableFuture = kafkaTemplate.sendDefault(id, value);


        completableFuture.thenApply(result -> {
            handleSuccess(id, value, result);
            return result;
        });

        completableFuture.exceptionally(throwable ->{
            handleFailer(throwable);
            return null;
        });
    }


        private void handleSuccess (Long id, String value, SendResult<Long, String> result){
            System.out.printf("Message gönderildi. Key: " +  id  + "value: " + value + "partitaion: " + result.getRecordMetadata().partition());
        }

    private void handleFailer (Throwable throwable){
        System.out.printf("Message gönderildi. Hata Alındı" + throwable.getMessage());
        try {
            throw throwable;
        }catch (Throwable throwable1){
            System.err.println("Error in Failer: " + throwable1.getMessage());
        }
    }
}
