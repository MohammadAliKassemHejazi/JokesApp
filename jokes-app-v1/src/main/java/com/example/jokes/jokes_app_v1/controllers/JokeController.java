package com.example.jokes.jokes_app_v1.controllers;

import com.example.jokes.jokes_app_v1.service.JokeSerive;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class JokeController {
    private final JokeSerive jokeSerive;

    public JokeController(JokeSerive jokeSerive) {
        this.jokeSerive = jokeSerive;
    }
    @RequestMapping({"/",""})
    public String ShowJokes (Model model) {
        model.addAttribute("joke",jokeSerive.getJoke());
        return "index";
    }
}
