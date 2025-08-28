package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\f\u00A2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\bH\u00C6\u0003J\t\u0010\'\u001A\u00020\nH\u00C6\u0003J\t\u0010(\u001A\u00020\fH\u00C6\u0003J\u0010\u0010)\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001EJ\u0010\u0010*\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001EJ\u0010\u0010+\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001EJ\u0010\u0010,\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001EJ\u0084\u0001\u0010-\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\fH\u00C6\u0001\u00A2\u0006\u0002\u0010.J\u0013\u0010/\u001A\u00020\f2\b\u00100\u001A\u0004\u0018\u000101H\u00D6\u0003J\t\u00102\u001A\u000203H\u00D6\u0001J\t\u00104\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u001CR\u0015\u0010\r\u001A\u0004\u0018\u00010\f\u00A2\u0006\n\n\u0002\u0010\u001F\u001A\u0004\b\u001D\u0010\u001ER\u0015\u0010\u000E\u001A\u0004\u0018\u00010\f\u00A2\u0006\n\n\u0002\u0010\u001F\u001A\u0004\b \u0010\u001ER\u0015\u0010\u000F\u001A\u0004\u0018\u00010\f\u00A2\u0006\n\n\u0002\u0010\u001F\u001A\u0004\b!\u0010\u001ER\u0015\u0010\u0010\u001A\u0004\u0018\u00010\f\u00A2\u0006\n\n\u0002\u0010\u001F\u001A\u0004\b\u0010\u0010\u001E\u00A8\u00065"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeProfileInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profileId", "", "nickname", "introduction", "imageUrl", "type", "Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "status", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "isMine", "", "existsBlockedProfiles", "existsCreatedTables", "existsJoinedTables", "isRealName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "getIntroduction", "getImageUrl", "getType", "()Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "()Z", "getExistsBlockedProfiles", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExistsCreatedTables", "getExistsJoinedTables", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/daum/android/cafe/v5/domain/model/OcafeProfileInfoModel;", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileInfoModel implements a {
    public static final int $stable;
    private final Boolean existsBlockedProfiles;
    private final Boolean existsCreatedTables;
    private final Boolean existsJoinedTables;
    private final String imageUrl;
    private final String introduction;
    private final boolean isMine;
    private final Boolean isRealName;
    private final String nickname;
    private final String profileId;
    private final ProfileStatusModel status;
    private final ProfileTypeModel type;

    public OcafeProfileInfoModel(String s, String s1, String s2, String s3, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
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
        this.isMine = z;
        this.existsBlockedProfiles = boolean0;
        this.existsCreatedTables = boolean1;
        this.existsJoinedTables = boolean2;
        this.isRealName = boolean3;
    }

    public final String component1() {
        return this.profileId;
    }

    public final Boolean component10() {
        return this.existsJoinedTables;
    }

    public final Boolean component11() {
        return this.isRealName;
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
        return this.isMine;
    }

    public final Boolean component8() {
        return this.existsBlockedProfiles;
    }

    public final Boolean component9() {
        return this.existsCreatedTables;
    }

    public final OcafeProfileInfoModel copy(String s, String s1, String s2, String s3, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(profileTypeModel0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        return new OcafeProfileInfoModel(s, s1, s2, s3, profileTypeModel0, profileStatusModel0, z, boolean0, boolean1, boolean2, boolean3);
    }

    public static OcafeProfileInfoModel copy$default(OcafeProfileInfoModel ocafeProfileInfoModel0, String s, String s1, String s2, String s3, ProfileTypeModel profileTypeModel0, ProfileStatusModel profileStatusModel0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, int v, Object object0) {
        String s4 = (v & 1) == 0 ? s : ocafeProfileInfoModel0.profileId;
        String s5 = (v & 2) == 0 ? s1 : ocafeProfileInfoModel0.nickname;
        String s6 = (v & 4) == 0 ? s2 : ocafeProfileInfoModel0.introduction;
        String s7 = (v & 8) == 0 ? s3 : ocafeProfileInfoModel0.imageUrl;
        ProfileTypeModel profileTypeModel1 = (v & 16) == 0 ? profileTypeModel0 : ocafeProfileInfoModel0.type;
        ProfileStatusModel profileStatusModel1 = (v & 0x20) == 0 ? profileStatusModel0 : ocafeProfileInfoModel0.status;
        boolean z1 = (v & 0x40) == 0 ? z : ocafeProfileInfoModel0.isMine;
        Boolean boolean4 = (v & 0x80) == 0 ? boolean0 : ocafeProfileInfoModel0.existsBlockedProfiles;
        Boolean boolean5 = (v & 0x100) == 0 ? boolean1 : ocafeProfileInfoModel0.existsCreatedTables;
        Boolean boolean6 = (v & 0x200) == 0 ? boolean2 : ocafeProfileInfoModel0.existsJoinedTables;
        return (v & 0x400) == 0 ? ocafeProfileInfoModel0.copy(s4, s5, s6, s7, profileTypeModel1, profileStatusModel1, z1, boolean4, boolean5, boolean6, boolean3) : ocafeProfileInfoModel0.copy(s4, s5, s6, s7, profileTypeModel1, profileStatusModel1, z1, boolean4, boolean5, boolean6, ocafeProfileInfoModel0.isRealName);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeProfileInfoModel)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeProfileInfoModel)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfileInfoModel)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((OcafeProfileInfoModel)object0).introduction)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OcafeProfileInfoModel)object0).imageUrl)) {
            return false;
        }
        if(this.type != ((OcafeProfileInfoModel)object0).type) {
            return false;
        }
        if(this.status != ((OcafeProfileInfoModel)object0).status) {
            return false;
        }
        if(this.isMine != ((OcafeProfileInfoModel)object0).isMine) {
            return false;
        }
        if(!A.areEqual(this.existsBlockedProfiles, ((OcafeProfileInfoModel)object0).existsBlockedProfiles)) {
            return false;
        }
        if(!A.areEqual(this.existsCreatedTables, ((OcafeProfileInfoModel)object0).existsCreatedTables)) {
            return false;
        }
        return A.areEqual(this.existsJoinedTables, ((OcafeProfileInfoModel)object0).existsJoinedTables) ? A.areEqual(this.isRealName, ((OcafeProfileInfoModel)object0).isRealName) : false;
    }

    public final Boolean getExistsBlockedProfiles() {
        return this.existsBlockedProfiles;
    }

    public final Boolean getExistsCreatedTables() {
        return this.existsCreatedTables;
    }

    public final Boolean getExistsJoinedTables() {
        return this.existsJoinedTables;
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
        int v = j0.f((this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.introduction), 0x1F, this.imageUrl)) * 0x1F) * 0x1F, 0x1F, this.isMine);
        int v1 = 0;
        int v2 = this.existsBlockedProfiles == null ? 0 : this.existsBlockedProfiles.hashCode();
        int v3 = this.existsCreatedTables == null ? 0 : this.existsCreatedTables.hashCode();
        int v4 = this.existsJoinedTables == null ? 0 : this.existsJoinedTables.hashCode();
        Boolean boolean0 = this.isRealName;
        if(boolean0 != null) {
            v1 = boolean0.hashCode();
        }
        return (((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    public final boolean isMine() {
        return this.isMine;
    }

    public final Boolean isRealName() {
        return this.isRealName;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OcafeProfileInfoModel(profileId=", this.profileId, ", nickname=", this.nickname, ", introduction=");
        z.z(stringBuilder0, this.introduction, ", imageUrl=", this.imageUrl, ", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", isMine=");
        stringBuilder0.append(this.isMine);
        stringBuilder0.append(", existsBlockedProfiles=");
        stringBuilder0.append(this.existsBlockedProfiles);
        stringBuilder0.append(", existsCreatedTables=");
        stringBuilder0.append(this.existsCreatedTables);
        stringBuilder0.append(", existsJoinedTables=");
        stringBuilder0.append(this.existsJoinedTables);
        stringBuilder0.append(", isRealName=");
        stringBuilder0.append(this.isRealName);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

