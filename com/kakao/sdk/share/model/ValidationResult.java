package com.kakao.sdk.share.model;

import com.google.gson.k;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000B\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0012\u0010\r\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u000EJ\u0012\u0010\u0010\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000EJ\u0012\u0010\u0011\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000EJH\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001C\u001A\u00020\u001B2\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001C\u0010\u001DR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001E\u001A\u0004\b\u001F\u0010\fR\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001A\u0004\b!\u0010\u000ER\u0017\u0010\u0006\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001A\u0004\b\"\u0010\u000ER\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001A\u0004\b#\u0010\u000ER\u0019\u0010\b\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001A\u0004\b$\u0010\u000E¨\u0006%"}, d2 = {"Lcom/kakao/sdk/share/model/ValidationResult;", "", "", "templateId", "Lcom/google/gson/k;", "templateArgs", "templateMsg", "warningMsg", "argumentMsg", "<init>", "(JLcom/google/gson/k;Lcom/google/gson/k;Lcom/google/gson/k;Lcom/google/gson/k;)V", "component1", "()J", "component2", "()Lcom/google/gson/k;", "component3", "component4", "component5", "copy", "(JLcom/google/gson/k;Lcom/google/gson/k;Lcom/google/gson/k;Lcom/google/gson/k;)Lcom/kakao/sdk/share/model/ValidationResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTemplateId", "Lcom/google/gson/k;", "getTemplateArgs", "getTemplateMsg", "getWarningMsg", "getArgumentMsg", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ValidationResult {
    private final k argumentMsg;
    private final k templateArgs;
    private final long templateId;
    private final k templateMsg;
    private final k warningMsg;

    public ValidationResult(long v, k k0, k k1, k k2, k k3) {
        A.checkNotNullParameter(k1, "templateMsg");
        super();
        this.templateId = v;
        this.templateArgs = k0;
        this.templateMsg = k1;
        this.warningMsg = k2;
        this.argumentMsg = k3;
    }

    public final long component1() {
        return this.templateId;
    }

    public final k component2() {
        return this.templateArgs;
    }

    public final k component3() {
        return this.templateMsg;
    }

    public final k component4() {
        return this.warningMsg;
    }

    public final k component5() {
        return this.argumentMsg;
    }

    public final ValidationResult copy(long v, k k0, k k1, k k2, k k3) {
        A.checkNotNullParameter(k1, "templateMsg");
        return new ValidationResult(v, k0, k1, k2, k3);
    }

    public static ValidationResult copy$default(ValidationResult validationResult0, long v, k k0, k k1, k k2, k k3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = validationResult0.templateId;
        }
        if((v1 & 2) != 0) {
            k0 = validationResult0.templateArgs;
        }
        if((v1 & 4) != 0) {
            k1 = validationResult0.templateMsg;
        }
        if((v1 & 8) != 0) {
            k2 = validationResult0.warningMsg;
        }
        if((v1 & 16) != 0) {
            k3 = validationResult0.argumentMsg;
        }
        return validationResult0.copy(v, k0, k1, k2, k3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ValidationResult)) {
            return false;
        }
        if(this.templateId != ((ValidationResult)object0).templateId) {
            return false;
        }
        if(!A.areEqual(this.templateArgs, ((ValidationResult)object0).templateArgs)) {
            return false;
        }
        if(!A.areEqual(this.templateMsg, ((ValidationResult)object0).templateMsg)) {
            return false;
        }
        return A.areEqual(this.warningMsg, ((ValidationResult)object0).warningMsg) ? A.areEqual(this.argumentMsg, ((ValidationResult)object0).argumentMsg) : false;
    }

    public final k getArgumentMsg() {
        return this.argumentMsg;
    }

    public final k getTemplateArgs() {
        return this.templateArgs;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final k getTemplateMsg() {
        return this.templateMsg;
    }

    public final k getWarningMsg() {
        return this.warningMsg;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.templateId);
        int v1 = 0;
        int v2 = this.templateArgs == null ? 0 : this.templateArgs.hashCode();
        int v3 = this.templateMsg.hashCode();
        int v4 = this.warningMsg == null ? 0 : this.warningMsg.hashCode();
        k k0 = this.argumentMsg;
        if(k0 != null) {
            v1 = k0.hashCode();
        }
        return ((v3 + (v * 0x1F + v2) * 0x1F) * 0x1F + v4) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "ValidationResult(templateId=" + this.templateId + ", templateArgs=" + this.templateArgs + ", templateMsg=" + this.templateMsg + ", warningMsg=" + this.warningMsg + ", argumentMsg=" + this.argumentMsg + ')';
    }
}

