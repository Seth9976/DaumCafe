package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCreatorModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profileId", "", "nickname", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCreatorModel implements a {
    public static final int $stable;
    private final String nickname;
    private final String profileId;

    public OtableCreatorModel(String s, String s1) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        super();
        this.profileId = s;
        this.nickname = s1;
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.nickname;
    }

    public final OtableCreatorModel copy(String s, String s1) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        return new OtableCreatorModel(s, s1);
    }

    public static OtableCreatorModel copy$default(OtableCreatorModel otableCreatorModel0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableCreatorModel0.profileId;
        }
        if((v & 2) != 0) {
            s1 = otableCreatorModel0.nickname;
        }
        return otableCreatorModel0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCreatorModel)) {
            return false;
        }
        return A.areEqual(this.profileId, ((OtableCreatorModel)object0).profileId) ? A.areEqual(this.nickname, ((OtableCreatorModel)object0).nickname) : false;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    @Override
    public int hashCode() {
        return this.nickname.hashCode() + this.profileId.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableCreatorModel(profileId=" + this.profileId + ", nickname=" + this.nickname + ")";
    }
}

