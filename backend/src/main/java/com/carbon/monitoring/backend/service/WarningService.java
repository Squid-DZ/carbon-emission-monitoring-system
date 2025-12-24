package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.Email;

public interface WarningService {
    public void sendWarningEmail(Email email);
}
