package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001D\u001A\u00020\bHÆ\u0003J\t\u0010\u001E\u001A\u00020\nHÆ\u0003J\t\u0010\u001F\u001A\u00020\fHÆ\u0003JO\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\fHÆ\u0001J\u0013\u0010!\u001A\u00020\f2\b\u0010\"\u001A\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001A\u00020%HÖ\u0001J\t\u0010&\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u0018¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profileId", "", "nickname", "introduction", "imageUrl", "type", "Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "status", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "isRealName", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;Z)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "getIntroduction", "getImageUrl", "getType", "()Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileModel implements a {
    public static final int $stable;
    private final String imageUrl;
    private final String introduction;
    private final boolean isRealName;
    private final String nickname;
    private final String profileId;
    private final ProfileStatusModel status;
    private final ProfileTypeModel type;

    public OcafeProfileModel(String s, String s1, String s2, String s3, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(profileTypeModel0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        super();
        this.profileId = s;
        this.nickname = s1;
        this.introduction = s2;
        this.imageUrl = s3;
        this.type = profileTypeModel0;
        this.status = profileStatusModel0;
        this.isRealName = z;
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.introduction;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final ProfileTypeModel component5() {
        return this.type;
    }

    public final ProfileStatusModel component6() {
        return this.status;
    }

    public final boolean component7() {
        return this.isRealName;
    }

    public final OcafeProfileModel copy(String s, String s1, String s2, String s3, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(profileTypeModel0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        return new OcafeProfileModel(s, s1, s2, s3, profileTypeModel0, profileStatusModel0, z);
    }

    public static OcafeProfileModel copy$default(OcafeProfileModel ocafeProfileModel0, String s, String s1, String s2, String s3, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeProfileModel0.profileId;
        }
        if((v & 2) != 0) {
            s1 = ocafeProfileModel0.nickname;
        }
        if((v & 4) != 0) {
            s2 = ocafeProfileModel0.introduction;
        }
        if((v & 8) != 0) {
            s3 = ocafeProfileModel0.imageUrl;
        }
        if((v & 16) != 0) {
            profileTypeModel0 = ocafeProfileModel0.type;
        }
        if((v & 0x20) != 0) {
            profileStatusModel0 = ocafeProfileModel0.status;
        }
        if((v & 0x40) != 0) {
            z = ocafeProfileModel0.isRealName;
        }
        return ocafeProfileModel0.copy(s, s1, s2, s3, profileTypeModel0, profileStatusModel0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeProfileModel)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeProfileModel)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfileModel)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((OcafeProfileModel)object0).introduction)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OcafeProfileModel)object0).imageUrl)) {
            return false;
        }
        if(this.type != ((OcafeProfileModel)object0).type) {
            return false;
        }
        return this.status == ((OcafeProfileModel)object0).status ? this.isRealName == ((OcafeProfileModel)object0).isRealName : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final ProfileStatusModel getStatus() {
        return this.status;
    }

    public final ProfileTypeModel getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isRealName) + (this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.introduction), 0x1F, this.imageUrl)) * 0x1F) * 0x1F;
    }

    public final boolean isRealName() {
        return this.isRealName;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OcafeProfileModel(profileId=", this.profileId, ", nickname=", this.nickname, ", introduction=");
        z.z(stringBuilder0, this.introduction, ", imageUrl=", this.imageUrl, ", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", isRealName=");
        return z.l(stringBuilder0, this.isRealName, ")");
    }
}

