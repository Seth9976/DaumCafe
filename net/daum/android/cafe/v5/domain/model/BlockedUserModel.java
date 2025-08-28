package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001A\u00020\tHÆ\u0003J;\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/BlockedUserModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profileId", "", "nickname", "imageUrl", "type", "Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "status", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "getImageUrl", "getType", "()Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BlockedUserModel implements a {
    public static final int $stable;
    private final String imageUrl;
    private final String nickname;
    private final String profileId;
    private final ProfileStatusModel status;
    private final ProfileTypeModel type;

    public BlockedUserModel(String s, String s1, String s2, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(profileTypeModel0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        super();
        this.profileId = s;
        this.nickname = s1;
        this.imageUrl = s2;
        this.type = profileTypeModel0;
        this.status = profileStatusModel0;
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final ProfileTypeModel component4() {
        return this.type;
    }

    public final ProfileStatusModel component5() {
        return this.status;
    }

    public final BlockedUserModel copy(String s, String s1, String s2, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(profileTypeModel0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        return new BlockedUserModel(s, s1, s2, profileTypeModel0, profileStatusModel0);
    }

    public static BlockedUserModel copy$default(BlockedUserModel blockedUserModel0, String s, String s1, String s2, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = blockedUserModel0.profileId;
        }
        if((v & 2) != 0) {
            s1 = blockedUserModel0.nickname;
        }
        if((v & 4) != 0) {
            s2 = blockedUserModel0.imageUrl;
        }
        if((v & 8) != 0) {
            profileTypeModel0 = blockedUserModel0.type;
        }
        if((v & 16) != 0) {
            profileStatusModel0 = blockedUserModel0.status;
        }
        return blockedUserModel0.copy(s, s1, s2, profileTypeModel0, profileStatusModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BlockedUserModel)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((BlockedUserModel)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((BlockedUserModel)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((BlockedUserModel)object0).imageUrl)) {
            return false;
        }
        return this.type == ((BlockedUserModel)object0).type ? this.status == ((BlockedUserModel)object0).status : false;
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

    public final ProfileStatusModel getStatus() {
        return this.status;
    }

    public final ProfileTypeModel getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.imageUrl)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("BlockedUserModel(profileId=", this.profileId, ", nickname=", this.nickname, ", imageUrl=");
        stringBuilder0.append(this.imageUrl);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

