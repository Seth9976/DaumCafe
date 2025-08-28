package com.kakao.tv.player.models.klimt;

import androidx.annotation.Keep;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\u00032\b\u0010\n\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000B\u001A\u00020\fHÖ\u0001J\t\u0010\r\u001A\u00020\u000EHÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0002\u0010\u0005\"\u0004\b\u0006\u0010\u0004¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/models/klimt/AgeAuth;", "", "isAgeAuth", "", "(Z)V", "()Z", "setAgeAuth", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class AgeAuth {
    private boolean isAgeAuth;

    public AgeAuth() {
        this(false, 1, null);
    }

    public AgeAuth(boolean z) {
        super();
        this.isAgeAuth = z;
    }

    public AgeAuth(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        this(z);
    }

    public final boolean component1() {
        return this.isAgeAuth;
    }

    public final AgeAuth copy(boolean z) {
        return new AgeAuth(z);
    }

    public static AgeAuth copy$default(AgeAuth ageAuth0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = ageAuth0.isAgeAuth;
        }
        return ageAuth0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof AgeAuth && this.isAgeAuth == ((AgeAuth)object0).isAgeAuth;
    }

    @Override
    public int hashCode() {
        return this.isAgeAuth == 0 ? 0 : 1;
    }

    public final boolean isAgeAuth() {
        return this.isAgeAuth;
    }

    public final void setAgeAuth(boolean z) {
        this.isAgeAuth = z;
    }

    @Override
    public String toString() {
        return z.l(new StringBuilder("AgeAuth(isAgeAuth="), this.isAgeAuth, ")");
    }
}

