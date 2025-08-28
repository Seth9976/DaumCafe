package com.kakao.sdk.user.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\u000B\u0010\u0017\u001A\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u00052\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u001E"}, d2 = {"Lcom/kakao/sdk/user/model/ServiceTerms;", "", "tag", "", "required", "", "agreed", "revocable", "agreedAt", "Ljava/util/Date;", "(Ljava/lang/String;ZZZLjava/util/Date;)V", "getAgreed", "()Z", "getAgreedAt", "()Ljava/util/Date;", "getRequired", "getRevocable", "getTag", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ServiceTerms {
    private final boolean agreed;
    private final Date agreedAt;
    private final boolean required;
    private final boolean revocable;
    private final String tag;

    public ServiceTerms(String s, boolean z, boolean z1, boolean z2, Date date0) {
        A.checkNotNullParameter(s, "tag");
        super();
        this.tag = s;
        this.required = z;
        this.agreed = z1;
        this.revocable = z2;
        this.agreedAt = date0;
    }

    public final String component1() {
        return this.tag;
    }

    public final boolean component2() {
        return this.required;
    }

    public final boolean component3() {
        return this.agreed;
    }

    public final boolean component4() {
        return this.revocable;
    }

    public final Date component5() {
        return this.agreedAt;
    }

    public final ServiceTerms copy(String s, boolean z, boolean z1, boolean z2, Date date0) {
        A.checkNotNullParameter(s, "tag");
        return new ServiceTerms(s, z, z1, z2, date0);
    }

    public static ServiceTerms copy$default(ServiceTerms serviceTerms0, String s, boolean z, boolean z1, boolean z2, Date date0, int v, Object object0) {
        if((v & 1) != 0) {
            s = serviceTerms0.tag;
        }
        if((v & 2) != 0) {
            z = serviceTerms0.required;
        }
        if((v & 4) != 0) {
            z1 = serviceTerms0.agreed;
        }
        if((v & 8) != 0) {
            z2 = serviceTerms0.revocable;
        }
        if((v & 16) != 0) {
            date0 = serviceTerms0.agreedAt;
        }
        return serviceTerms0.copy(s, z, z1, z2, date0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ServiceTerms)) {
            return false;
        }
        if(!A.areEqual(this.tag, ((ServiceTerms)object0).tag)) {
            return false;
        }
        if(this.required != ((ServiceTerms)object0).required) {
            return false;
        }
        if(this.agreed != ((ServiceTerms)object0).agreed) {
            return false;
        }
        return this.revocable == ((ServiceTerms)object0).revocable ? A.areEqual(this.agreedAt, ((ServiceTerms)object0).agreedAt) : false;
    }

    public final boolean getAgreed() {
        return this.agreed;
    }

    public final Date getAgreedAt() {
        return this.agreedAt;
    }

    public final boolean getRequired() {
        return this.required;
    }

    public final boolean getRevocable() {
        return this.revocable;
    }

    public final String getTag() {
        return this.tag;
    }

    @Override
    public int hashCode() {
        int v = this.tag.hashCode();
        int v1 = this.required;
        int v2 = 1;
        if(v1) {
            v1 = 1;
        }
        int v3 = this.agreed;
        if(v3) {
            v3 = 1;
        }
        if(!this.revocable) {
            v2 = false;
        }
        return this.agreedAt == null ? (((v * 0x1F + v1) * 0x1F + v3) * 0x1F + v2) * 0x1F : (((v * 0x1F + v1) * 0x1F + v3) * 0x1F + v2) * 0x1F + this.agreedAt.hashCode();
    }

    @Override
    public String toString() {
        return "ServiceTerms(tag=" + this.tag + ", required=" + this.required + ", agreed=" + this.agreed + ", revocable=" + this.revocable + ", agreedAt=" + this.agreedAt + ')';
    }
}

