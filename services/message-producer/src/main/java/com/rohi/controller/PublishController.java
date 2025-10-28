package com.rohi.controller;


import com.rohi.enums.ResponseStatus;
import com.rohi.model.APIResponse;
import com.rohi.service.PublishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/publish")
@Validated
public class PublishController {

    private final PublishService publishService;

    public PublishController(PublishService publishService) {
        this.publishService = publishService;
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<APIResponse> postMessage(@RequestBody @Valid MultiValueMap<String, Object> messageRequest){
        publishService.publishMessage(messageRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(new APIResponse(ResponseStatus.SUCCESS.name(), "message published successfully", ""));
    }
}
