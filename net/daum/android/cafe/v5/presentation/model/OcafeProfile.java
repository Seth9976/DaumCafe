package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001C\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 52\u00020\u0001:\u00015BA\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\b\u0002\u0010\f\u001A\u00020\r\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0006\u0010 \u001A\u00020\u000BJ\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0005H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\tH\u00C6\u0003J\t\u0010&\u001A\u00020\u000BH\u00C6\u0003J\t\u0010\'\u001A\u00020\rH\u00C6\u0003JO\u0010(\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\rH\u00C6\u0001J\u0006\u0010)\u001A\u00020*J\u0013\u0010+\u001A\u00020\u000B2\b\u0010,\u001A\u0004\u0018\u00010-H\u00D6\u0003J\t\u0010.\u001A\u00020*H\u00D6\u0001J\t\u0010/\u001A\u00020\u0003H\u00D6\u0001J\u0016\u00100\u001A\u0002012\u0006\u00102\u001A\u0002032\u0006\u00104\u001A\u00020*R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001A\u0010\u0006\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0018R\u001A\u0010\u0007\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u0011\"\u0004\b\u001A\u0010\u0018R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u001DR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001F\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "Landroid/os/Parcelable;", "profileId", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "nickname", "introduction", "type", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "isRealName", "", "status", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/ProfileType;ZLnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;)V", "getProfileId", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "setImage", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;)V", "getNickname", "setNickname", "(Ljava/lang/String;)V", "getIntroduction", "setIntroduction", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "()Z", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "isCertified", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfile implements Parcelable {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u000E\u0010\b\u001A\u00020\u00032\u0006\u0010\t\u001A\u00020\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "<init>", "()V", "from", "model", "empty", "type", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OcafeProfile empty(ProfileType profileType0) {
            A.checkNotNullParameter(profileType0, "type");
            return new OcafeProfile("", new OcafeImage(null), "", "", profileType0, false, null, 0x40, null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OcafeProfileModel)a0));
        }

        public OcafeProfile from(OcafeProfileModel ocafeProfileModel0) {
            A.checkNotNullParameter(ocafeProfileModel0, "model");
            return new OcafeProfile(ocafeProfileModel0.getProfileId(), new OcafeImage(ocafeProfileModel0.getImageUrl()), ocafeProfileModel0.getNickname(), ocafeProfileModel0.getIntroduction(), ProfileType.Companion.from(ocafeProfileModel0.getType()), ocafeProfileModel0.isRealName(), ocafeProfileModel0.getStatus());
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

        public final OcafeProfile createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            Object object0 = OcafeImage.CREATOR.createFromParcel(parcel0);
            String s1 = parcel0.readString();
            String s2 = parcel0.readString();
            ProfileType profileType0 = ProfileType.valueOf(parcel0.readString());
            return parcel0.readInt() == 0 ? new OcafeProfile(s, ((OcafeImage)object0), s1, s2, profileType0, false, ProfileStatusModel.valueOf(parcel0.readString())) : new OcafeProfile(s, ((OcafeImage)object0), s1, s2, profileType0, true, ProfileStatusModel.valueOf(parcel0.readString()));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OcafeProfile[] newArray(int v) {
            return new OcafeProfile[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private OcafeImage image;
    private String introduction;
    private final boolean isRealName;
    private String nickname;
    private final String profileId;
    private final ProfileStatusModel status;
    private final ProfileType type;

    static {
        OcafeProfile.Companion = new Companion(null);
        OcafeProfile.CREATOR = new Creator();
        OcafeProfile.$stable = 8;
    }

    public OcafeProfile(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, boolean z, ProfileStatusModel profileStatusModel0) {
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
        this.isRealName = z;
        this.status = profileStatusModel0;
    }

    public OcafeProfile(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, boolean z, ProfileStatusModel profileStatusModel0, int v, s s3) {
        this(s, ocafeImage0, s1, s2, profileType0, z, ((v & 0x40) == 0 ? profileStatusModel0 : ProfileStatusModel.NORMAL));
    }

    public final String component1() {
        return this.profileId;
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

    public final boolean component6() {
        return this.isRealName;
    }

    public final ProfileStatusModel component7() {
        return this.status;
    }

    public final OcafeProfile copy(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, boolean z, ProfileStatusModel profileStatusModel0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(profileType0, "type");
        A.checkNotNullParameter(profileStatusModel0, "status");
        return new OcafeProfile(s, ocafeImage0, s1, s2, profileType0, z, profileStatusModel0);
    }

    public static OcafeProfile copy$default(OcafeProfile ocafeProfile0, String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, boolean z, ProfileStatusModel profileStatusModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeProfile0.profileId;
        }
        if((v & 2) != 0) {
            ocafeImage0 = ocafeProfile0.image;
        }
        if((v & 4) != 0) {
            s1 = ocafeProfile0.nickname;
        }
        if((v & 8) != 0) {
            s2 = ocafeProfile0.introduction;
        }
        if((v & 16) != 0) {
            profileType0 = ocafeProfile0.type;
        }
        if((v & 0x20) != 0) {
            z = ocafeProfile0.isRealName;
        }
        if((v & 0x40) != 0) {
            profileStatusModel0 = ocafeProfile0.status;
        }
        return ocafeProfile0.copy(s, ocafeImage0, s1, s2, profileType0, z, profileStatusModel0);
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
        if(!(object0 instanceof OcafeProfile)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeProfile)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.image, ((OcafeProfile)object0).image)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfile)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((OcafeProfile)object0).introduction)) {
            return false;
        }
        if(this.type != ((OcafeProfile)object0).type) {
            return false;
        }
        return this.isRealName == ((OcafeProfile)object0).isRealName ? this.status == ((OcafeProfile)object0).status : false;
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
        return this.status.hashCode() + j0.f((this.type.hashCode() + j0.e(j0.e(z.d(this.image, this.profileId.hashCode() * 0x1F, 0x1F), 0x1F, this.nickname), 0x1F, this.introduction)) * 0x1F, 0x1F, this.isRealName);
    }

    public final boolean isCertified() {
        return this.type == ProfileType.CERTIFIED;
    }

    public final boolean isRealName() {
        return this.isRealName;
    }

    public final void setImage(OcafeImage ocafeImage0) {
        A.checkNotNullParameter(ocafeImage0, "<set-?>");
        this.image = ocafeImage0;
    }

    public final void setIntroduction(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.introduction = s;
    }

    public final void setNickname(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.nickname = s;
    }

    @Override
    public String toString() {
        OcafeImage ocafeImage0 = this.image;
        String s = this.nickname;
        String s1 = this.introduction;
        StringBuilder stringBuilder0 = new StringBuilder("OcafeProfile(profileId=");
        stringBuilder0.append(this.profileId);
        stringBuilder0.append(", image=");
        stringBuilder0.append(ocafeImage0);
        stringBuilder0.append(", nickname=");
        z.z(stringBuilder0, s, ", introduction=", s1, ", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", isRealName=");
        stringBuilder0.append(this.isRealName);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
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
        parcel0.writeInt(((int)this.isRealName));
        parcel0.writeString(this.status.name());
    }
}

