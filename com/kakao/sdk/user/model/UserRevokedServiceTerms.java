package com.kakao.sdk.user.model;

import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u000E\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u0010\b\u0002\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lcom/kakao/sdk/user/model/UserRevokedServiceTerms;", "", "id", "", "revokedServiceTerms", "", "Lcom/kakao/sdk/user/model/RevokedServiceTerms;", "(JLjava/util/List;)V", "getId", "()J", "getRevokedServiceTerms", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class UserRevokedServiceTerms {
    private final long id;
    private final List revokedServiceTerms;

    public UserRevokedServiceTerms(long v, List list0) {
        super();
        this.id = v;
        this.revokedServiceTerms = list0;
    }

    public final long component1() {
        return this.id;
    }

    public final List component2() {
        return this.revokedServiceTerms;
    }

    public final UserRevokedServiceTerms copy(long v, List list0) {
        return new UserRevokedServiceTerms(v, list0);
    }

    public static UserRevokedServiceTerms copy$default(UserRevokedServiceTerms userRevokedServiceTerms0, long v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = userRevokedServiceTerms0.id;
        }
        if((v1 & 2) != 0) {
            list0 = userRevokedServiceTerms0.revokedServiceTerms;
        }
        return userRevokedServiceTerms0.copy(v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserRevokedServiceTerms)) {
            return false;
        }
        return this.id == ((UserRevokedServiceTerms)object0).id ? A.areEqual(this.revokedServiceTerms, ((UserRevokedServiceTerms)object0).revokedServiceTerms) : false;
    }

    public final long getId() {
        return this.id;
    }

    public final List getRevokedServiceTerms() {
        return this.revokedServiceTerms;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.id);
        return this.revokedServiceTerms == null ? v * 0x1F : v * 0x1F + this.revokedServiceTerms.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("UserRevokedServiceTerms(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", revokedServiceTerms=");
        return a.u(stringBuilder0, this.revokedServiceTerms, ')');
    }
}

