package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.VerifyCode;

public interface VerifyCodeMapper {
    VerifyCode selectByEmail(String email);

    void insert(VerifyCode verifyCode);

    void updateByEmail(VerifyCode verifyCode);
}
