package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,B5\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\t\u0010\rJ\u001F\u0010\u0011\u001A\u00020\u00102\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001A\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ>\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007H\u00C6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u0018J\u0010\u0010\u001F\u001A\u00020\u000EH\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010\u0014J\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010 H\u00D6\u0003\u00A2\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010%\u001A\u0004\b&\u0010\u0016R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010\'\u001A\u0004\b(\u0010\u0018R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010\'\u001A\u0004\b)\u0010\u0018R\u001C\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\b\u0010*\u001A\u0004\b+\u0010\u001B\u00A8\u0006-"}, d2 = {"Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "Landroid/os/Parcelable;", "", "id", "", "uuid", "name", "Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "profileImage", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;)Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getUuid", "getName", "Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "getProfileImage", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlusFriendProfile implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/PlusFriendProfile$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public PlusFriendProfile createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new PlusFriendProfile(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public PlusFriendProfile[] newArray(int v) {
            return new PlusFriendProfile[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final long id;
    private final String name;
    @c("profile_image")
    private final PlusFriendProfileImage profileImage;
    private final String uuid;

    static {
        PlusFriendProfile.CREATOR = new CREATOR(null);
    }

    public PlusFriendProfile() {
        this(0L, null, null, null, 15, null);
    }

    public PlusFriendProfile(long v, String s, String s1, PlusFriendProfileImage plusFriendProfileImage0) {
        super();
        this.id = v;
        this.uuid = s;
        this.name = s1;
        this.profileImage = plusFriendProfileImage0;
    }

    public PlusFriendProfile(long v, String s, String s1, PlusFriendProfileImage plusFriendProfileImage0, int v1, s s2) {
        if((v1 & 1) != 0) {
            v = 0L;
        }
        this(v, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? plusFriendProfileImage0 : null));
    }

    public PlusFriendProfile(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readLong(), parcel0.readString(), parcel0.readString(), ((PlusFriendProfileImage)parcel0.readParcelable(PlusFriendProfileImage.class.getClassLoader())));
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.uuid;
    }

    public final String component3() {
        return this.name;
    }

    public final PlusFriendProfileImage component4() {
        return this.profileImage;
    }

    public final PlusFriendProfile copy(long v, String s, String s1, PlusFriendProfileImage plusFriendProfileImage0) {
        return new PlusFriendProfile(v, s, s1, plusFriendProfileImage0);
    }

    public static PlusFriendProfile copy$default(PlusFriendProfile plusFriendProfile0, long v, String s, String s1, PlusFriendProfileImage plusFriendProfileImage0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = plusFriendProfile0.id;
        }
        if((v1 & 2) != 0) {
            s = plusFriendProfile0.uuid;
        }
        if((v1 & 4) != 0) {
            s1 = plusFriendProfile0.name;
        }
        if((v1 & 8) != 0) {
            plusFriendProfileImage0 = plusFriendProfile0.profileImage;
        }
        return plusFriendProfile0.copy(v, s, s1, plusFriendProfileImage0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof PlusFriendProfile && this.id == ((PlusFriendProfile)object0).id && A.areEqual(this.uuid, ((PlusFriendProfile)object0).uuid) && A.areEqual(this.name, ((PlusFriendProfile)object0).name) && A.areEqual(this.profileImage, ((PlusFriendProfile)object0).profileImage);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final PlusFriendProfileImage getProfileImage() {
        return this.profileImage;
    }

    public final String getUuid() {
        return this.uuid;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.id);
        int v1 = 0;
        int v2 = this.uuid == null ? 0 : this.uuid.hashCode();
        int v3 = this.name == null ? 0 : this.name.hashCode();
        PlusFriendProfileImage plusFriendProfileImage0 = this.profileImage;
        if(plusFriendProfileImage0 != null) {
            v1 = plusFriendProfileImage0.hashCode();
        }
        return ((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "PlusFriendProfile(id=" + this.id + ", uuid=" + this.uuid + ", name=" + this.name + ", profileImage=" + this.profileImage + ")";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.id);
        parcel0.writeString(this.uuid);
        parcel0.writeString(this.name);
        parcel0.writeParcelable(this.profileImage, v);
    }
}

