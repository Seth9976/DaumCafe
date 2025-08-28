package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.tv.player.models.toros.FeedbackData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0015\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002CDBm\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0010\u0010\u0014J\u001F\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001A\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001DJ\u0010\u0010\u001F\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010\u001DJ\u0012\u0010 \u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0012\u0010\"\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0012\u0010&\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b&\u0010!J\u0012\u0010\'\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010(J\u0012\u0010)\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010!Jv\u0010*\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00022\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0006H\u00C6\u0001\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b,\u0010!J\u0010\u0010-\u001A\u00020\u0015H\u00D6\u0001\u00A2\u0006\u0004\b-\u0010\u001BJ\u001A\u00101\u001A\u0002002\b\u0010/\u001A\u0004\u0018\u00010.H\u00D6\u0003\u00A2\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u00103\u001A\u0004\b4\u0010\u001DR\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u00103\u001A\u0004\b5\u0010\u001DR\u0017\u0010\u0005\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u00103\u001A\u0004\b6\u0010\u001DR\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00107\u001A\u0004\b8\u0010!R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u00109\u001A\u0004\b:\u0010#R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010;\u001A\u0004\b<\u0010%R\u0019\u0010\f\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\f\u00107\u001A\u0004\b=\u0010!R\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010>\u001A\u0004\b?\u0010(R$\u0010\u000F\u001A\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u00107\u001A\u0004\b@\u0010!\"\u0004\bA\u0010B\u00A8\u0006E"}, d2 = {"Lcom/kakao/tv/player/models/impression/ClipLink;", "Landroid/os/Parcelable;", "", "id", "channelId", "clipId", "", "displayTitle", "Lcom/kakao/tv/player/models/impression/Channel;", "channel", "Lcom/kakao/tv/player/models/impression/Clip;", "clip", "fbId", "Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;", "feedbackData", "viewableImpressionUrl", "<init>", "(JJJLjava/lang/String;Lcom/kakao/tv/player/models/impression/Channel;Lcom/kakao/tv/player/models/impression/Clip;Ljava/lang/String;Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()J", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "()Lcom/kakao/tv/player/models/impression/Channel;", "component6", "()Lcom/kakao/tv/player/models/impression/Clip;", "component7", "component8", "()Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;", "component9", "copy", "(JJJLjava/lang/String;Lcom/kakao/tv/player/models/impression/Channel;Lcom/kakao/tv/player/models/impression/Clip;Ljava/lang/String;Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;Ljava/lang/String;)Lcom/kakao/tv/player/models/impression/ClipLink;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getChannelId", "getClipId", "Ljava/lang/String;", "getDisplayTitle", "Lcom/kakao/tv/player/models/impression/Channel;", "getChannel", "Lcom/kakao/tv/player/models/impression/Clip;", "getClip", "getFbId", "Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;", "getFeedbackData", "getViewableImpressionUrl", "setViewableImpressionUrl", "(Ljava/lang/String;)V", "CREATOR", "CommonFeedbackData", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ClipLink implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/ClipLink$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/ClipLink;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/ClipLink;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public ClipLink createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ClipLink(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public ClipLink[] newArray(int v) {
            return new ClipLink[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001F\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000E\u0010\u000FR\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;", "Landroid/os/Parcelable;", "Lcom/kakao/tv/player/models/toros/FeedbackData;", "event", "<init>", "(Lcom/kakao/tv/player/models/toros/FeedbackData;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/kakao/tv/player/models/toros/FeedbackData;", "getEvent", "()Lcom/kakao/tv/player/models/toros/FeedbackData;", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CommonFeedbackData implements Parcelable {
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/ClipLink$CommonFeedbackData;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class com.kakao.tv.player.models.impression.ClipLink.CommonFeedbackData.CREATOR implements Parcelable.Creator {
            private com.kakao.tv.player.models.impression.ClipLink.CommonFeedbackData.CREATOR() {
                super();
            }

            public com.kakao.tv.player.models.impression.ClipLink.CommonFeedbackData.CREATOR(s s0) {
                this();
            }

            public CommonFeedbackData createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                return new CommonFeedbackData(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public CommonFeedbackData[] newArray(int v) {
                return new CommonFeedbackData[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }
        }

        public static final com.kakao.tv.player.models.impression.ClipLink.CommonFeedbackData.CREATOR CREATOR;
        private final FeedbackData event;

        static {
            CommonFeedbackData.CREATOR = new com.kakao.tv.player.models.impression.ClipLink.CommonFeedbackData.CREATOR(null);
        }

        public CommonFeedbackData(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            this(((FeedbackData)parcel0.readParcelable(FeedbackData.class.getClassLoader())));
        }

        public CommonFeedbackData(FeedbackData feedbackData0) {
            super();
            this.event = feedbackData0;
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final FeedbackData getEvent() {
            return this.event;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "parcel");
            parcel0.writeParcelable(this.event, v);
        }
    }

    public static final CREATOR CREATOR;
    private final Channel channel;
    private final long channelId;
    private final Clip clip;
    private final long clipId;
    private final String displayTitle;
    private final String fbId;
    private final CommonFeedbackData feedbackData;
    private final long id;
    @c("vimpUrl")
    private String viewableImpressionUrl;

    static {
        ClipLink.CREATOR = new CREATOR(null);
    }

    public ClipLink() {
        this(0L, 0L, 0L, null, null, null, null, null, null, 0x1FF, null);
    }

    public ClipLink(long v, long v1, long v2, String s, Channel channel0, Clip clip0, String s1, CommonFeedbackData clipLink$CommonFeedbackData0, String s2) {
        super();
        this.id = v;
        this.channelId = v1;
        this.clipId = v2;
        this.displayTitle = s;
        this.channel = channel0;
        this.clip = clip0;
        this.fbId = s1;
        this.feedbackData = clipLink$CommonFeedbackData0;
        this.viewableImpressionUrl = s2;
    }

    public ClipLink(long v, long v1, long v2, String s, Channel channel0, Clip clip0, String s1, CommonFeedbackData clipLink$CommonFeedbackData0, String s2, int v3, s s3) {
        this(((v3 & 1) == 0 ? v : 0L), ((v3 & 2) == 0 ? v1 : 0L), ((v3 & 4) == 0 ? v2 : 0L), ((v3 & 8) == 0 ? s : null), ((v3 & 16) == 0 ? channel0 : null), ((v3 & 0x20) == 0 ? clip0 : null), ((v3 & 0x40) == 0 ? s1 : null), ((v3 & 0x80) == 0 ? clipLink$CommonFeedbackData0 : null), ((v3 & 0x100) == 0 ? s2 : null));
    }

    public ClipLink(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readLong(), parcel0.readLong(), parcel0.readLong(), parcel0.readString(), ((Channel)parcel0.readParcelable(Channel.class.getClassLoader())), ((Clip)parcel0.readParcelable(Clip.class.getClassLoader())), parcel0.readString(), ((CommonFeedbackData)parcel0.readParcelable(FeedbackData.class.getClassLoader())), parcel0.readString());
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.channelId;
    }

    public final long component3() {
        return this.clipId;
    }

    public final String component4() {
        return this.displayTitle;
    }

    public final Channel component5() {
        return this.channel;
    }

    public final Clip component6() {
        return this.clip;
    }

    public final String component7() {
        return this.fbId;
    }

    public final CommonFeedbackData component8() {
        return this.feedbackData;
    }

    public final String component9() {
        return this.viewableImpressionUrl;
    }

    public final ClipLink copy(long v, long v1, long v2, String s, Channel channel0, Clip clip0, String s1, CommonFeedbackData clipLink$CommonFeedbackData0, String s2) {
        return new ClipLink(v, v1, v2, s, channel0, clip0, s1, clipLink$CommonFeedbackData0, s2);
    }

    public static ClipLink copy$default(ClipLink clipLink0, long v, long v1, long v2, String s, Channel channel0, Clip clip0, String s1, CommonFeedbackData clipLink$CommonFeedbackData0, String s2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : clipLink0.id;
        long v5 = (v3 & 2) == 0 ? v1 : clipLink0.channelId;
        long v6 = (v3 & 4) == 0 ? v2 : clipLink0.clipId;
        String s3 = (v3 & 8) == 0 ? s : clipLink0.displayTitle;
        Channel channel1 = (v3 & 16) == 0 ? channel0 : clipLink0.channel;
        Clip clip1 = (v3 & 0x20) == 0 ? clip0 : clipLink0.clip;
        String s4 = (v3 & 0x40) == 0 ? s1 : clipLink0.fbId;
        CommonFeedbackData clipLink$CommonFeedbackData1 = (v3 & 0x80) == 0 ? clipLink$CommonFeedbackData0 : clipLink0.feedbackData;
        return (v3 & 0x100) == 0 ? clipLink0.copy(v4, v5, v6, s3, channel1, clip1, s4, clipLink$CommonFeedbackData1, s2) : clipLink0.copy(v4, v5, v6, s3, channel1, clip1, s4, clipLink$CommonFeedbackData1, clipLink0.viewableImpressionUrl);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 中等(70)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof ClipLink && this.id == ((ClipLink)object0).id && this.channelId == ((ClipLink)object0).channelId && this.clipId == ((ClipLink)object0).clipId && A.areEqual(this.displayTitle, ((ClipLink)object0).displayTitle) && A.areEqual(this.channel, ((ClipLink)object0).channel) && A.areEqual(this.clip, ((ClipLink)object0).clip) && A.areEqual(this.fbId, ((ClipLink)object0).fbId) && A.areEqual(this.feedbackData, ((ClipLink)object0).feedbackData) && A.areEqual(this.viewableImpressionUrl, ((ClipLink)object0).viewableImpressionUrl);
    }

    public final Channel getChannel() {
        return this.channel;
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final Clip getClip() {
        return this.clip;
    }

    public final long getClipId() {
        return this.clipId;
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final String getFbId() {
        return this.fbId;
    }

    public final CommonFeedbackData getFeedbackData() {
        return this.feedbackData;
    }

    public final long getId() {
        return this.id;
    }

    public final String getViewableImpressionUrl() {
        return this.viewableImpressionUrl;
    }

    @Override
    public int hashCode() {
        int v = a.c(a.c(Long.hashCode(this.id) * 0x1F, 0x1F, this.channelId), 0x1F, this.clipId);
        int v1 = 0;
        int v2 = this.displayTitle == null ? 0 : this.displayTitle.hashCode();
        int v3 = this.channel == null ? 0 : this.channel.hashCode();
        int v4 = this.clip == null ? 0 : this.clip.hashCode();
        int v5 = this.fbId == null ? 0 : this.fbId.hashCode();
        int v6 = this.feedbackData == null ? 0 : this.feedbackData.hashCode();
        String s = this.viewableImpressionUrl;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (((((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v1;
    }

    public final void setViewableImpressionUrl(String s) {
        this.viewableImpressionUrl = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ClipLink(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", channelId=");
        stringBuilder0.append(this.channelId);
        stringBuilder0.append(", clipId=");
        stringBuilder0.append(this.clipId);
        stringBuilder0.append(", displayTitle=");
        stringBuilder0.append(this.displayTitle);
        stringBuilder0.append(", channel=");
        stringBuilder0.append(this.channel);
        stringBuilder0.append(", clip=");
        stringBuilder0.append(this.clip);
        stringBuilder0.append(", fbId=");
        stringBuilder0.append(this.fbId);
        stringBuilder0.append(", feedbackData=");
        stringBuilder0.append(this.feedbackData);
        stringBuilder0.append(", viewableImpressionUrl=");
        return j0.r(stringBuilder0, this.viewableImpressionUrl, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.id);
        parcel0.writeLong(this.channelId);
        parcel0.writeLong(this.clipId);
        parcel0.writeString(this.displayTitle);
        parcel0.writeParcelable(this.channel, v);
        parcel0.writeParcelable(this.clip, v);
        parcel0.writeString(this.fbId);
        parcel0.writeParcelable(this.feedbackData, v);
        parcel0.writeString(this.viewableImpressionUrl);
    }
}

