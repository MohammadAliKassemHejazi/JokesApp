package com.example.jokes.jokes_app_v1.service;

import org.springframework.stereotype.Service;
import guru.springframework.norris.chuck.ChuckNorrisQuotes;

@Service
public class JokeSeriveImpl implements JokeSerive {
    private final ChuckNorrisQuotes chunkNorriesQuotes;

    public JokeSeriveImpl() {
        this.chunkNorriesQuotes = new ChuckNorrisQuotes();
    }

    @Override
    public String getJoke() {
        return chunkNorriesQuotes.getRandomQuote();
    }
}
