package com.chatbot.bot.Repository;

import com.chatbot.bot.model.FAQ;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.List;

@Repository
public class FAQRepository {

    private List<FAQ> faqs;

    @PostConstruct
    public void init() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/data/faqs.json");
        faqs = mapper.readValue(is, new TypeReference<List<FAQ>>() {
        });
    }

    public List<FAQ> findAll() {
        return faqs;
    }
}
