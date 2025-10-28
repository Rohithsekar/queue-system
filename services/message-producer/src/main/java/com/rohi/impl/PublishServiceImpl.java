package com.rohi.impl;

import com.rohi.model.APIResponse;
import com.rohi.service.PublishService;
import org.springframework.util.MultiValueMap;

public class PublishServiceImpl implements PublishService {
    @Override
    public APIResponse publishMessage(MultiValueMap<String, Object> messagePayload) {
        return null;
    }
}
