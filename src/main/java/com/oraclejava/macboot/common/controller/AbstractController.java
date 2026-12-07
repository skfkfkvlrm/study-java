package com.oraclejava.macboot.common.controller;

public abstract class AbstractController {
    public String redirect(String url) {
        return "redirect:" + url;
    }
}
