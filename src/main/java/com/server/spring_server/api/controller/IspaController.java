package com.server.spring_server.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.server.spring_server.api.model.Ispa;
import com.server.spring_server.api.model.IspaArduno;
import com.server.spring_server.api.service.IspaService;

import graphql.com.google.common.base.Optional;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class IspaController {
    IspaService ispaService = IspaService.getInstance();

    @GetMapping("/ispa")
    public List<Ispa> getAllIspa() {
        return ispaService.getAll();
    }

    @GetMapping("/ispa/id")
    public IspaArduno getId(@RequestParam String id) {
        Optional<Ispa> optional = ispaService.getIspa(id);
        if (optional.isPresent()) {
            return new IspaArduno(true, optional.get().getIspaId(), optional.get().getMode());
        } else {
            return new IspaArduno(false, null, null);
        }
    }

    @PostMapping("/ispa/setmode")
    public IspaArduno postSetMode( @RequestParam String id, @RequestParam String mode) {
        Optional<Ispa> optional = ispaService.setIspaMode(id, mode);
        if (optional.isPresent()) {
            return new IspaArduno(true, optional.get().getIspaId(), optional.get().getMode());
        }
        return new IspaArduno(false, null, null);
    }

}
