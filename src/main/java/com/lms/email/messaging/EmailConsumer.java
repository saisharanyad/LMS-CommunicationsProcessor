package com.lms.email.messaging;



import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.lms.dto.BookStatusDTO;
import com.lms.respository.BookStatusCommRepository;


@Service
public class EmailConsumer {

    
    private static final Logger log = LoggerFactory.getLogger(EmailConsumer.class);
    
    private BookStatusCommRepository bookStatusCommRepository;
    
    @Autowired
    public EmailConsumer(BookStatusCommRepository bookStatusCommRepository) {
    		this.bookStatusCommRepository = bookStatusCommRepository;
    }

  
    @KafkaListener(topics="EMAIL-WISHLIST-BOOK-STATUS",groupId = "lms-wishlist-email-group",containerFactory = "kafkaListenerContainerFactory")
    public void emailConsumer(ConsumerRecord<String,String> bookStatusDTO) {
    		log.info("In Email Consumer -- kafka message listener :: "+bookStatusDTO.key()+"--"+bookStatusDTO.value());
    		
    			String jsonValue = bookStatusDTO.value();
            Gson gson = new Gson();
            BookStatusDTO bookstatus = gson.fromJson(jsonValue, BookStatusDTO.class);
    		
    		//send email to end user using userid to fetch user details
    		log.info("EMAIL SENT TO USER");
    		
    		//update final status in DB
    		bookStatusCommRepository.updateBookCommStatus(bookstatus.getBookId(),bookstatus.getUserId());
        
    }




}
