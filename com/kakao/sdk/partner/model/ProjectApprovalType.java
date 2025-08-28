package com.kakao.sdk.partner.model;

import com.kakao.sdk.common.model.ApprovalType;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/sdk/partner/model/ProjectApprovalType;", "Lcom/kakao/sdk/common/model/ApprovalType;", "()V", "value", "", "getValue", "()Ljava/lang/String;", "partner-common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ProjectApprovalType extends ApprovalType {
    private final String value;

    public ProjectApprovalType() {
        super();
        this.value = "project";
    }

    @Override  // com.kakao.sdk.common.model.ApprovalType
    public String getValue() {
        return this.value;
    }
}

