package com.kakao.sdk.partner.model;

import com.kakao.sdk.common.model.ApprovalType.Companion;
import com.kakao.sdk.common.model.ApprovalType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"project", "Lcom/kakao/sdk/common/model/ApprovalType;", "Lcom/kakao/sdk/common/model/ApprovalType$Companion;", "partner-common_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class ApprovalTypeKt {
    public static final ApprovalType project(Companion approvalType$Companion0) {
        A.checkNotNullParameter(approvalType$Companion0, "<this>");
        return new ProjectApprovalType();
    }
}

