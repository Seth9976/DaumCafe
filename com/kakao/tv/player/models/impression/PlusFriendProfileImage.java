package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001D2\u00020\u0001:\u0001\u001DB\u0013\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001F\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0012\u0010\u0010\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001C\u0010\u0012\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000FJ\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\u0011¨\u0006\u001E"}, d2 = {"Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "Landroid/os/Parcelable;", "", "profileImageUrl", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProfileImageUrl", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlusFriendProfileImage implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/PlusFriendProfileImage;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public PlusFriendProfileImage createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new PlusFriendProfileImage(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public PlusFriendProfileImage[] newArray(int v) {
            return new PlusFriendProfileImage[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    @c("small_url")
    private final String profileImageUrl;

    static {
        PlusFriendProfileImage.CREATOR = new CREATOR(null);
    }

    public PlusFriendProfileImage() {
        this(null, 1, null);
    }

    public PlusFriendProfileImage(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readString());
    }

    public PlusFriendProfileImage(String s) {
        super();
        this.profileImageUrl = s;
    }

    public PlusFriendProfileImage(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        this(s);
    }

    public final String component1() {
        return this.profileImageUrl;
    }

    public final PlusFriendProfileImage copy(String s) {
        return new PlusFriendProfileImage(s);
    }

    public static PlusFriendProfileImage copy$default(PlusFriendProfileImage plusFriendProfileImage0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = plusFriendProfileImage0.profileImageUrl;
        }
        return plusFriendProfileImage0.copy(s);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof PlusFriendProfileImage && A.areEqual(this.profileImageUrl, ((PlusFriendProfileImage)object0).profileImageUrl);
    }

    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    @Override
    public int hashCode() {
        return this.profileImageUrl == null ? 0 : this.profileImageUrl.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("PlusFriendProfileImage(profileImageUrl="), this.profileImageUrl, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.profileImageUrl);
    }
}

