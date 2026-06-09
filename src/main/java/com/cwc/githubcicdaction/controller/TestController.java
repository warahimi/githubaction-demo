package com.cwc.githubcicdaction.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {
    @GetMapping
    public String getTestMessage()
    {
        return "Hello welcome to GitHub Action Demo.";
    }
    @GetMapping("/message")
    public String getTestMessage2()
    {
        return "This is a message from GitHub Action Demo.";
    }
}
