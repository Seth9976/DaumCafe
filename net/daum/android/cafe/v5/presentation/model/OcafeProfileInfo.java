package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeProfileInfoModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001@Bg\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010$\u001A\u00020\rJ\u0006\u0010%\u001A\u00020&J\t\u0010\'\u001A\u00020\u0003H\u00C6\u0003J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u0003H\u00C6\u0003J\t\u0010*\u001A\u00020\u0003H\u00C6\u0003J\t\u0010+\u001A\u00020\tH\u00C6\u0003J\t\u0010,\u001A\u00020\u000BH\u00C6\u0003J\t\u0010-\u001A\u00020\rH\u00C6\u0003J\u0010\u0010.\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010 J\u0010\u0010/\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010 J\u0010\u00100\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010 J\u0010\u00101\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010 J\u0084\u0001\u00102\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\rH\u00C6\u0001\u00A2\u0006\u0002\u00103J\u0006\u00104\u001A\u000205J\u0013\u00106\u001A\u00020\r2\b\u00107\u001A\u0004\u0018\u000108H\u00D6\u0003J\t\u00109\u001A\u000205H\u00D6\u0001J\t\u0010:\u001A\u00020\u0003H\u00D6\u0001J\u0016\u0010;\u001A\u00020<2\u0006\u0010=\u001A\u00020>2\u0006\u0010?\u001A\u000205R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u001ER\u0015\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010!\u001A\u0004\b\u001F\u0010 R\u0015\u0010\u000F\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010!\u001A\u0004\b\"\u0010 R\u0015\u0010\u0010\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010!\u001A\u0004\b#\u0010 R\u0015\u0010\u0011\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010!\u001A\u0004\b\u0011\u0010 \u00A8\u0006A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo;", "Landroid/os/Parcelable;", "profileId", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "nickname", "introduction", "type", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "status", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "isMine", "", "hasBlockedUser", "hasCreatedTable", "hasJoinedTable", "isRealName", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/ProfileType;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getProfileId", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getNickname", "getIntroduction", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "()Z", "getHasBlockedUser", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasCreatedTable", "getHasJoinedTable", "isCertified", "toOcafeProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/ProfileType;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileInfo implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileInfoModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OcafeProfileInfoModel)a0));
        }

        public OcafeProfileInfo from(OcafeProfileInfoModel ocafeProfileInfoModel0) {
            A.checkNotNullParameter(ocafeProfileInfoModel0, "model");
            return new OcafeProfileInfo(ocafeProfileInfoModel0.getProfileId(), new OcafeImage(ocafeProfileInfoModel0.getImageUrl()), ocafeProfileInfoModel0.getNickname(), ocafeProfileInfoModel0.getIntroduction(), ProfileType.Companion.from(ocafeProfileInfoModel0.getType()), ocafeProfileInfoModel0.getStatus(), ocafeProfileInfoModel0.isMine(), ocafeProfileInfoModel0.getExistsBlockedProfiles(), ocafeProfileInfoModel0.getExistsCreatedTables(), ocafeProfileInfoModel0.getExistsJoinedTables(), ocafeProfileInfoModel0.isRealName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OcafeProfileInfo createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            Object object0 = OcafeImage.CREATOR.createFromParcel(parcel0);
            String s1 = parcel0.readString();
            String s2 = parcel0.readString();
            ProfileType profileType0 = ProfileType.valueOf(parcel0.readString());
            ProfileStatusModel profileStatusModel0 = ProfileStatusModel.valueOf(parcel0.readString());
            boolean z = false;
            boolean z1 = parcel0.readInt() != 0;
            Boolean boolean0 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean1 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            Boolean boolean2 = parcel0.readInt() == 0 ? null : Boolean.valueOf(parcel0.readInt() != 0);
            if(parcel0.readInt() == 0) {
                return new OcafeProfileInfo(s, ((OcafeImage)object0), s1, s2, profileType0, profileStatusModel0, z1, boolean0, boolean1, boolean2, null);
            }
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new OcafeProfileInfo(s, ((OcafeImage)object0), s1, s2, profileType0, profileStatusModel0, z1, boolean0, boolean1, boolean2, Boolean.valueOf(z));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OcafeProfileInfo[] newArray(int v) {
            return new OcafeProfileInfo[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final Boolean hasBlockedUser;
    private final Boolean hasCreatedTable;
    private final Boolean hasJoinedTable;
    private final OcafeImage image;
    private final String introduction;
    private final boolean isMine;
    private final Boolean isRealName;
    private final String nickname;
    private final String profileId;
    private final ProfileStatusModel status;
    private final ProfileType type;

    static {
        OcafeProfileInfo.Companion = new Companion(null);
        OcafeProfileInfo.CREATOR = new Creator();
    }

    public OcafeProfileInfo(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(profileType0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        super();
        this.profileId = s;
        this.image = ocafeImage0;
        this.nickname = s1;
        this.introduction = s2;
        this.type = profileType0;
        this.status = profileStatusModel0;
        this.isMine = z;
        this.hasBlockedUser = boolean0;
        this.hasCreatedTable = boolean1;
        this.hasJoinedTable = boolean2;
        this.isRealName = boolean3;
    }

    public final String component1() {
        return this.profileId;
    }

    public final Boolean component10() {
        return this.hasJoinedTable;
    }

    public final Boolean component11() {
        return this.isRealName;
    }

    public final OcafeImage component2() {
        return this.image;
    }

    public final String component3() {
        return this.nickname;
    }

    public final String component4() {
        return this.introduction;
    }

    public final ProfileType component5() {
        return this.type;
    }

    public final ProfileStatusModel component6() {
        return this.status;
    }

    public final boolean component7() {
        return this.isMine;
    }

    public final Boolean component8() {
        return this.hasBlockedUser;
    }

    public final Boolean component9() {
        return this.hasCreatedTable;
    }

    public final OcafeProfileInfo copy(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(profileType0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        return new OcafeProfileInfo(s, ocafeImage0, s1, s2, profileType0, profileStatusModel0, z, boolean0, boolean1, boolean2, boolean3);
    }

    public static OcafeProfileInfo copy$default(OcafeProfileInfo ocafeProfileInfo0, String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, int v, Object object0) {
        String s3 = (v & 1) == 0 ? s : ocafeProfileInfo0.profileId;
        OcafeImage ocafeImage1 = (v & 2) == 0 ? ocafeImage0 : ocafeProfileInfo0.image;
        String s4 = (v & 4) == 0 ? s1 : ocafeProfileInfo0.nickname;
        String s5 = (v & 8) == 0 ? s2 : ocafeProfileInfo0.introduction;
        ProfileType profileType1 = (v & 16) == 0 ? profileType0 : ocafeProfileInfo0.type;
        ProfileStatusModel profileStatusModel1 = (v & 0x20) == 0 ? profileStatusModel0 : ocafeProfileInfo0.status;
        boolean z1 = (v & 0x40) == 0 ? z : ocafeProfileInfo0.isMine;
        Boolean boolean4 = (v & 0x80) == 0 ? boolean0 : ocafeProfileInfo0.hasBlockedUser;
        Boolean boolean5 = (v & 0x100) == 0 ? boolean1 : ocafeProfileInfo0.hasCreatedTable;
        Boolean boolean6 = (v & 0x200) == 0 ? boolean2 : ocafeProfileInfo0.hasJoinedTable;
        return (v & 0x400) == 0 ? ocafeProfileInfo0.copy(s3, ocafeImage1, s4, s5, profileType1, profileStatusModel1, z1, boolean4, boolean5, boolean6, boolean3) : ocafeProfileInfo0.copy(s3, ocafeImage1, s4, s5, profileType1, profileStatusModel1, z1, boolean4, boolean5, boolean6, ocafeProfileInfo0.isRealName);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeProfileInfo)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeProfileInfo)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.image, ((OcafeProfileInfo)object0).image)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfileInfo)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((OcafeProfileInfo)object0).introduction)) {
            return false;
        }
        if(this.type != ((OcafeProfileInfo)object0).type) {
            return false;
        }
        if(this.status != ((OcafeProfileInfo)object0).status) {
            return false;
        }
        if(this.isMine != ((OcafeProfileInfo)object0).isMine) {
            return false;
        }
        if(!A.areEqual(this.hasBlockedUser, ((OcafeProfileInfo)object0).hasBlockedUser)) {
            return false;
        }
        if(!A.areEqual(this.hasCreatedTable, ((OcafeProfileInfo)object0).hasCreatedTable)) {
            return false;
        }
        return A.areEqual(this.hasJoinedTable, ((OcafeProfileInfo)object0).hasJoinedTable) ? A.areEqual(this.isRealName, ((OcafeProfileInfo)object0).isRealName) : false;
    }

    public final Boolean getHasBlockedUser() {
        return this.hasBlockedUser;
    }

    public final Boolean getHasCreatedTable() {
        return this.hasCreatedTable;
    }

    public final Boolean getHasJoinedTable() {
        return this.hasJoinedTable;
    }

    public final OcafeImage getImage() {
        return this.image;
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

    public final ProfileType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = j0.f((this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(z.d(this.image, this.profileId.hashCode() * 0x1F, 0x1F), 0x1F, this.nickname), 0x1F, this.introduction)) * 0x1F) * 0x1F, 0x1F, this.isMine);
        int v1 = 0;
        int v2 = this.hasBlockedUser == null ? 0 : this.hasBlockedUser.hashCode();
        int v3 = this.hasCreatedTable == null ? 0 : this.hasCreatedTable.hashCode();
        int v4 = this.hasJoinedTable == null ? 0 : this.hasJoinedTable.hashCode();
        Boolean boolean0 = this.isRealName;
        if(boolean0 != null) {
            v1 = boolean0.hashCode();
        }
        return (((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    public final boolean isCertified() {
        return this.type == ProfileType.CERTIFIED;
    }

    public final boolean isMine() {
        return this.isMine;
    }

    public final Boolean isRealName() {
        return this.isRealName;
    }

    public final OcafeProfile toOcafeProfile() {
        return this.isRealName == null ? new OcafeProfile(this.profileId, this.image, this.nickname, this.introduction, this.type, false, this.status) : new OcafeProfile(this.profileId, this.image, this.nickname, this.introduction, this.type, this.isRealName.booleanValue(), this.status);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OcafeProfileInfo(profileId=");
        stringBuilder0.append(this.profileId);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", nickname=");
        z.z(stringBuilder0, this.nickname, ", introduction=", this.introduction, ", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", isMine=");
        stringBuilder0.append(this.isMine);
        stringBuilder0.append(", hasBlockedUser=");
        stringBuilder0.append(this.hasBlockedUser);
        stringBuilder0.append(", hasCreatedTable=");
        stringBuilder0.append(this.hasCreatedTable);
        stringBuilder0.append(", hasJoinedTable=");
        stringBuilder0.append(this.hasJoinedTable);
        stringBuilder0.append(", isRealName=");
        stringBuilder0.append(this.isRealName);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.profileId);
        this.image.writeToParcel(parcel0, v);
        parcel0.writeString(this.nickname);
        parcel0.writeString(this.introduction);
        parcel0.writeString(this.type.name());
        parcel0.writeString(this.status.name());
        parcel0.writeInt(((int)this.isMine));
        Boolean boolean0 = this.hasBlockedUser;
        if(boolean0 == null) {
            parcel0.writeInt(0);
        }
        else {
            androidx.compose.ui.contentcapture.a.B(parcel0, 1, boolean0);
        }
        Boolean boolean1 = this.hasCreatedTable;
        if(boolean1 == null) {
            parcel0.writeInt(0);
        }
        else {
            androidx.compose.ui.contentcapture.a.B(parcel0, 1, boolean1);
        }
        Boolean boolean2 = this.hasJoinedTable;
        if(boolean2 == null) {
            parcel0.writeInt(0);
        }
        else {
            androidx.compose.ui.contentcapture.a.B(parcel0, 1, boolean2);
        }
        Boolean boolean3 = this.isRealName;
        if(boolean3 == null) {
            parcel0.writeInt(0);
            return;
        }
        androidx.compose.ui.contentcapture.a.B(parcel0, 1, boolean3);
    }
}

