package com.rohi.service;

import com.rohi.model.APIResponse;
import com.rohi.model.MessagePayload;
import org.springframework.util.MultiValueMap;

public interface PublishService {

    APIResponse publishMessage(MultiValueMap<String, Object> body);
}
