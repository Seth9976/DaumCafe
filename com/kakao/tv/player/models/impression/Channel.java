package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0001?BS\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\n\u001A\u00020\b\u0012\b\b\u0002\u0010\f\u001A\u00020\u000B\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u000F\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u000F\u0010\u0013J\u001F\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0012\u0010\u001C\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0012\u0010\u001E\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b#\u0010\u0019J\u0012\u0010$\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\\\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\b2\b\b\u0002\u0010\f\u001A\u00020\u000B2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\rH\u00C6\u0001\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010(\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b(\u0010\u001DJ\u0010\u0010)\u001A\u00020\u000BH\u00D6\u0001\u00A2\u0006\u0004\b)\u0010\u0019J\u001A\u0010,\u001A\u00020\b2\b\u0010+\u001A\u0004\u0018\u00010*H\u00D6\u0003\u00A2\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010.\u001A\u0004\b/\u0010\u001BR\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u00100\u001A\u0004\b1\u0010\u001DR\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00102\u001A\u0004\b3\u0010\u001FR\u0017\u0010\t\u001A\u00020\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u00104\u001A\u0004\b5\u0010!R\"\u0010\n\u001A\u00020\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\n\u00104\u001A\u0004\b6\u0010!\"\u0004\b7\u00108R\"\u0010\f\u001A\u00020\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\f\u00109\u001A\u0004\b:\u0010\u0019\"\u0004\b;\u0010<R\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010=\u001A\u0004\b>\u0010%\u00A8\u0006@"}, d2 = {"Lcom/kakao/tv/player/models/impression/Channel;", "Landroid/os/Parcelable;", "", "id", "", "name", "Lcom/kakao/tv/player/models/impression/ChannelSkinData;", "channelSkinData", "", "hasPlusFriend", "friendChannel", "", "friendCount", "Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "plusFriendProfile", "<init>", "(JLjava/lang/String;Lcom/kakao/tv/player/models/impression/ChannelSkinData;ZZILcom/kakao/tv/player/models/impression/PlusFriendProfile;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lcom/kakao/tv/player/models/impression/ChannelSkinData;", "component4", "()Z", "component5", "component6", "component7", "()Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "copy", "(JLjava/lang/String;Lcom/kakao/tv/player/models/impression/ChannelSkinData;ZZILcom/kakao/tv/player/models/impression/PlusFriendProfile;)Lcom/kakao/tv/player/models/impression/Channel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getName", "Lcom/kakao/tv/player/models/impression/ChannelSkinData;", "getChannelSkinData", "Z", "getHasPlusFriend", "getFriendChannel", "setFriendChannel", "(Z)V", "I", "getFriendCount", "setFriendCount", "(I)V", "Lcom/kakao/tv/player/models/impression/PlusFriendProfile;", "getPlusFriendProfile", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Channel implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/Channel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/Channel;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/Channel;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public Channel createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new Channel(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public Channel[] newArray(int v) {
            return new Channel[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final ChannelSkinData channelSkinData;
    private boolean friendChannel;
    private int friendCount;
    private final boolean hasPlusFriend;
    private final long id;
    private final String name;
    private final PlusFriendProfile plusFriendProfile;

    static {
        Channel.CREATOR = new CREATOR(null);
    }

    public Channel() {
        this(0L, null, null, false, false, 0, null, 0x7F, null);
    }

    public Channel(long v, String s, ChannelSkinData channelSkinData0, boolean z, boolean z1, int v1, PlusFriendProfile plusFriendProfile0) {
        super();
        this.id = v;
        this.name = s;
        this.channelSkinData = channelSkinData0;
        this.hasPlusFriend = z;
        this.friendChannel = z1;
        this.friendCount = v1;
        this.plusFriendProfile = plusFriendProfile0;
    }

    public Channel(long v, String s, ChannelSkinData channelSkinData0, boolean z, boolean z1, int v1, PlusFriendProfile plusFriendProfile0, int v2, s s1) {
        this(((v2 & 1) == 0 ? v : 0L), ((v2 & 2) == 0 ? s : null), ((v2 & 4) == 0 ? channelSkinData0 : null), ((v2 & 8) == 0 ? z : false), ((v2 & 16) == 0 ? z1 : false), ((v2 & 0x20) == 0 ? v1 : 0), ((v2 & 0x40) == 0 ? plusFriendProfile0 : null));
    }

    public Channel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        long v = parcel0.readLong();
        String s = parcel0.readString();
        Parcelable parcelable0 = parcel0.readParcelable(ChannelSkinData.class.getClassLoader());
        boolean z = true;
        boolean z1 = parcel0.readByte() != 0;
        if(parcel0.readByte() == 0) {
            z = false;
        }
        this(v, s, ((ChannelSkinData)parcelable0), z1, z, parcel0.readInt(), ((PlusFriendProfile)parcel0.readParcelable(PlusFriendProfile.class.getClassLoader())));
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final ChannelSkinData component3() {
        return this.channelSkinData;
    }

    public final boolean component4() {
        return this.hasPlusFriend;
    }

    public final boolean component5() {
        return this.friendChannel;
    }

    public final int component6() {
        return this.friendCount;
    }

    public final PlusFriendProfile component7() {
        return this.plusFriendProfile;
    }

    public final Channel copy(long v, String s, ChannelSkinData channelSkinData0, boolean z, boolean z1, int v1, PlusFriendProfile plusFriendProfile0) {
        return new Channel(v, s, channelSkinData0, z, z1, v1, plusFriendProfile0);
    }

    public static Channel copy$default(Channel channel0, long v, String s, ChannelSkinData channelSkinData0, boolean z, boolean z1, int v1, PlusFriendProfile plusFriendProfile0, int v2, Object object0) {
        long v3 = (v2 & 1) == 0 ? v : channel0.id;
        String s1 = (v2 & 2) == 0 ? s : channel0.name;
        ChannelSkinData channelSkinData1 = (v2 & 4) == 0 ? channelSkinData0 : channel0.channelSkinData;
        boolean z2 = (v2 & 8) == 0 ? z : channel0.hasPlusFriend;
        boolean z3 = (v2 & 16) == 0 ? z1 : channel0.friendChannel;
        int v4 = (v2 & 0x20) == 0 ? v1 : channel0.friendCount;
        return (v2 & 0x40) == 0 ? channel0.copy(v3, s1, channelSkinData1, z2, z3, v4, plusFriendProfile0) : channel0.copy(v3, s1, channelSkinData1, z2, z3, v4, channel0.plusFriendProfile);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof Channel && this.id == ((Channel)object0).id && A.areEqual(this.name, ((Channel)object0).name) && A.areEqual(this.channelSkinData, ((Channel)object0).channelSkinData) && this.hasPlusFriend == ((Channel)object0).hasPlusFriend && this.friendChannel == ((Channel)object0).friendChannel && this.friendCount == ((Channel)object0).friendCount && A.areEqual(this.plusFriendProfile, ((Channel)object0).plusFriendProfile);
    }

    public final ChannelSkinData getChannelSkinData() {
        return this.channelSkinData;
    }

    public final boolean getFriendChannel() {
        return this.friendChannel;
    }

    public final int getFriendCount() {
        return this.friendCount;
    }

    public final boolean getHasPlusFriend() {
        return this.hasPlusFriend;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final PlusFriendProfile getPlusFriendProfile() {
        return this.plusFriendProfile;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.id);
        int v1 = 0;
        int v2 = this.name == null ? 0 : this.name.hashCode();
        int v3 = this.channelSkinData == null ? 0 : this.channelSkinData.hashCode();
        int v4 = this.hasPlusFriend;
        int v5 = 1;
        if(v4) {
            v4 = 1;
        }
        if(!this.friendChannel) {
            v5 = false;
        }
        int v6 = j0.c(this.friendCount, ((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F, 0x1F);
        PlusFriendProfile plusFriendProfile0 = this.plusFriendProfile;
        if(plusFriendProfile0 != null) {
            v1 = plusFriendProfile0.hashCode();
        }
        return v6 + v1;
    }

    public final void setFriendChannel(boolean z) {
        this.friendChannel = z;
    }

    public final void setFriendCount(int v) {
        this.friendCount = v;
    }

    @Override
    public String toString() {
        return "Channel(id=" + this.id + ", name=" + this.name + ", channelSkinData=" + this.channelSkinData + ", hasPlusFriend=" + this.hasPlusFriend + ", friendChannel=" + this.friendChannel + ", friendCount=" + this.friendCount + ", plusFriendProfile=" + this.plusFriendProfile + ")";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.id);
        parcel0.writeString(this.name);
        parcel0.writeParcelable(this.channelSkinData, v);
        parcel0.writeByte(((byte)this.hasPlusFriend));
        parcel0.writeByte(((byte)this.friendChannel));
        parcel0.writeInt(this.friendCount);
        parcel0.writeParcelable(this.plusFriendProfile, v);
    }
}

