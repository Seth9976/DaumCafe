package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J1\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\n¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ProfileModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profileId", "", "imageUrl", "nickname", "suspendStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProfileId", "()Ljava/lang/String;", "getImageUrl", "getNickname", "getSuspendStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileModel implements a {
    public static final int $stable;
    private final String imageUrl;
    private final String nickname;
    private final String profileId;
    private final String suspendStatus;

    public ProfileModel(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "nickname");
        A.checkNotNullParameter(s3, "suspendStatus");
        super();
        this.profileId = s;
        this.imageUrl = s1;
        this.nickname = s2;
        this.suspendStatus = s3;
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.imageUrl;
    }

    public final String component3() {
        return this.nickname;
    }

    public final String component4() {
        return this.suspendStatus;
    }

    public final ProfileModel copy(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "nickname");
        A.checkNotNullParameter(s3, "suspendStatus");
        return new ProfileModel(s, s1, s2, s3);
    }

    public static ProfileModel copy$default(ProfileModel profileModel0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = profileModel0.profileId;
        }
        if((v & 2) != 0) {
            s1 = profileModel0.imageUrl;
        }
        if((v & 4) != 0) {
            s2 = profileModel0.nickname;
        }
        if((v & 8) != 0) {
            s3 = profileModel0.suspendStatus;
        }
        return profileModel0.copy(s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ProfileModel)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((ProfileModel)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((ProfileModel)object0).imageUrl)) {
            return false;
        }
        return A.areEqual(this.nickname, ((ProfileModel)object0).nickname) ? A.areEqual(this.suspendStatus, ((ProfileModel)object0).suspendStatus) : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getSuspendStatus() {
        return this.suspendStatus;
    }

    @Override
    public int hashCode() {
        return this.suspendStatus.hashCode() + j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.imageUrl), 0x1F, this.nickname);
    }

    @Override
    public String toString() {
        return androidx.compose.ui.contentcapture.a.t(androidx.compose.ui.contentcapture.a.w("ProfileModel(profileId=", this.profileId, ", imageUrl=", this.imageUrl, ", nickname="), this.nickname, ", suspendStatus=", this.suspendStatus, ")");
    }
}

