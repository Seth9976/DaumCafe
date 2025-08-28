package com.kakao.sdk.user.model;

import B.e;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\r\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u00052\b\u0010\u000F\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/kakao/sdk/user/model/RevokedServiceTerms;", "", "tag", "", "agreed", "", "(Ljava/lang/String;Z)V", "getAgreed", "()Z", "getTag", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class RevokedServiceTerms {
    private final boolean agreed;
    private final String tag;

    public RevokedServiceTerms(String s, boolean z) {
        A.checkNotNullParameter(s, "tag");
        super();
        this.tag = s;
        this.agreed = z;
    }

    public final String component1() {
        return this.tag;
    }

    public final boolean component2() {
        return this.agreed;
    }

    public final RevokedServiceTerms copy(String s, boolean z) {
        A.checkNotNullParameter(s, "tag");
        return new RevokedServiceTerms(s, z);
    }

    public static RevokedServiceTerms copy$default(RevokedServiceTerms revokedServiceTerms0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = revokedServiceTerms0.tag;
        }
        if((v & 2) != 0) {
            z = revokedServiceTerms0.agreed;
        }
        return revokedServiceTerms0.copy(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RevokedServiceTerms)) {
            return false;
        }
        return A.areEqual(this.tag, ((RevokedServiceTerms)object0).tag) ? this.agreed == ((RevokedServiceTerms)object0).agreed : false;
    }

    public final boolean getAgreed() {
        return this.agreed;
    }

    public final String getTag() {
        return this.tag;
    }

    @Override
    public int hashCode() {
        int v = this.tag.hashCode();
        int v1 = this.agreed;
        if(v1) {
            v1 = 1;
        }
        return v * 0x1F + v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RevokedServiceTerms(tag=");
        stringBuilder0.append(this.tag);
        stringBuilder0.append(", agreed=");
        return e.s(stringBuilder0, this.agreed, ')');
    }
}

