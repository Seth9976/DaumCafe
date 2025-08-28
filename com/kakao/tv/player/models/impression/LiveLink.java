package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0011\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0001:BU\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\r\u0010\u000EB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\u0004\b\r\u0010\u0011J\u001F\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001AJ\u0012\u0010\u001D\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0012\u0010\u001F\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0012\u0010!\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b#\u0010\u001EJ^\u0010$\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00022\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0006H\u00C6\u0001\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\u001EJ\u0010\u0010\'\u001A\u00020\u0012H\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010\u0018J\u001A\u0010+\u001A\u00020*2\b\u0010)\u001A\u0004\u0018\u00010(H\u00D6\u0003\u00A2\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010-\u001A\u0004\b.\u0010\u001AR\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010-\u001A\u0004\b/\u0010\u001AR\u0017\u0010\u0005\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010-\u001A\u0004\b0\u0010\u001AR$\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0007\u00101\u001A\u0004\b2\u0010\u001E\"\u0004\b3\u00104R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u00105\u001A\u0004\b6\u0010 R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00107\u001A\u0004\b8\u0010\"R\u0019\u0010\f\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\f\u00101\u001A\u0004\b9\u0010\u001E\u00A8\u0006;"}, d2 = {"Lcom/kakao/tv/player/models/impression/LiveLink;", "Landroid/os/Parcelable;", "", "id", "channelId", "liveId", "", "displayTitle", "Lcom/kakao/tv/player/models/impression/Channel;", "channel", "Lcom/kakao/tv/player/models/impression/Live;", "live", "fbId", "<init>", "(JJJLjava/lang/String;Lcom/kakao/tv/player/models/impression/Channel;Lcom/kakao/tv/player/models/impression/Live;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()J", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "()Lcom/kakao/tv/player/models/impression/Channel;", "component6", "()Lcom/kakao/tv/player/models/impression/Live;", "component7", "copy", "(JJJLjava/lang/String;Lcom/kakao/tv/player/models/impression/Channel;Lcom/kakao/tv/player/models/impression/Live;Ljava/lang/String;)Lcom/kakao/tv/player/models/impression/LiveLink;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getChannelId", "getLiveId", "Ljava/lang/String;", "getDisplayTitle", "setDisplayTitle", "(Ljava/lang/String;)V", "Lcom/kakao/tv/player/models/impression/Channel;", "getChannel", "Lcom/kakao/tv/player/models/impression/Live;", "getLive", "getFbId", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LiveLink implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/LiveLink$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/LiveLink;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/LiveLink;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public LiveLink createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new LiveLink(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public LiveLink[] newArray(int v) {
            return new LiveLink[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final Channel channel;
    private final long channelId;
    private String displayTitle;
    private final String fbId;
    private final long id;
    private final Live live;
    private final long liveId;

    static {
        LiveLink.CREATOR = new CREATOR(null);
    }

    public LiveLink() {
        this(0L, 0L, 0L, null, null, null, null, 0x7F, null);
    }

    public LiveLink(long v, long v1, long v2, String s, Channel channel0, Live live0, String s1) {
        super();
        this.id = v;
        this.channelId = v1;
        this.liveId = v2;
        this.displayTitle = s;
        this.channel = channel0;
        this.live = live0;
        this.fbId = s1;
    }

    public LiveLink(long v, long v1, long v2, String s, Channel channel0, Live live0, String s1, int v3, s s2) {
        this(((v3 & 1) == 0 ? v : 0L), ((v3 & 2) == 0 ? v1 : 0L), ((v3 & 4) == 0 ? v2 : 0L), ((v3 & 8) == 0 ? s : null), ((v3 & 16) == 0 ? channel0 : null), ((v3 & 0x20) == 0 ? live0 : null), ((v3 & 0x40) == 0 ? s1 : null));
    }

    public LiveLink(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readLong(), parcel0.readLong(), parcel0.readLong(), parcel0.readString(), ((Channel)parcel0.readParcelable(Channel.class.getClassLoader())), ((Live)parcel0.readParcelable(Live.class.getClassLoader())), parcel0.readString());
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.channelId;
    }

    public final long component3() {
        return this.liveId;
    }

    public final String component4() {
        return this.displayTitle;
    }

    public final Channel component5() {
        return this.channel;
    }

    public final Live component6() {
        return this.live;
    }

    public final String component7() {
        return this.fbId;
    }

    public final LiveLink copy(long v, long v1, long v2, String s, Channel channel0, Live live0, String s1) {
        return new LiveLink(v, v1, v2, s, channel0, live0, s1);
    }

    public static LiveLink copy$default(LiveLink liveLink0, long v, long v1, long v2, String s, Channel channel0, Live live0, String s1, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : liveLink0.id;
        long v5 = (v3 & 2) == 0 ? v1 : liveLink0.channelId;
        long v6 = (v3 & 4) == 0 ? v2 : liveLink0.liveId;
        String s2 = (v3 & 8) == 0 ? s : liveLink0.displayTitle;
        Channel channel1 = (v3 & 16) == 0 ? channel0 : liveLink0.channel;
        Live live1 = (v3 & 0x20) == 0 ? live0 : liveLink0.live;
        return (v3 & 0x40) == 0 ? liveLink0.copy(v4, v5, v6, s2, channel1, live1, s1) : liveLink0.copy(v4, v5, v6, s2, channel1, live1, liveLink0.fbId);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof LiveLink && this.id == ((LiveLink)object0).id && this.channelId == ((LiveLink)object0).channelId && this.liveId == ((LiveLink)object0).liveId && A.areEqual(this.displayTitle, ((LiveLink)object0).displayTitle) && A.areEqual(this.channel, ((LiveLink)object0).channel) && A.areEqual(this.live, ((LiveLink)object0).live) && A.areEqual(this.fbId, ((LiveLink)object0).fbId);
    }

    public final Channel getChannel() {
        return this.channel;
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final String getFbId() {
        return this.fbId;
    }

    public final long getId() {
        return this.id;
    }

    public final Live getLive() {
        return this.live;
    }

    public final long getLiveId() {
        return this.liveId;
    }

    @Override
    public int hashCode() {
        int v = a.c(a.c(Long.hashCode(this.id) * 0x1F, 0x1F, this.channelId), 0x1F, this.liveId);
        int v1 = 0;
        int v2 = this.displayTitle == null ? 0 : this.displayTitle.hashCode();
        int v3 = this.channel == null ? 0 : this.channel.hashCode();
        int v4 = this.live == null ? 0 : this.live.hashCode();
        String s = this.fbId;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    public final void setDisplayTitle(String s) {
        this.displayTitle = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LiveLink(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", channelId=");
        stringBuilder0.append(this.channelId);
        stringBuilder0.append(", liveId=");
        stringBuilder0.append(this.liveId);
        stringBuilder0.append(", displayTitle=");
        stringBuilder0.append(this.displayTitle);
        stringBuilder0.append(", channel=");
        stringBuilder0.append(this.channel);
        stringBuilder0.append(", live=");
        stringBuilder0.append(this.live);
        stringBuilder0.append(", fbId=");
        return j0.r(stringBuilder0, this.fbId, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.id);
        parcel0.writeLong(this.channelId);
        parcel0.writeLong(this.liveId);
        parcel0.writeString(this.displayTitle);
        parcel0.writeParcelable(this.channel, v);
        parcel0.writeParcelable(this.live, v);
        parcel0.writeString(this.fbId);
    }
}

