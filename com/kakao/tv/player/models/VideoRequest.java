package com.kakao.tv.player.models;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.models.enums.VideoType;
import com.kakao.tv.player.utils.KakaoTVLinkifyUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001B\u0018\u0000 /2\u00020\u0001:\u00020/BU\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\n\u0012\u0006\u0010\u000F\u001A\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001A\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u001F\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0015\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\u001DR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001E\u001A\u0004\b\u001F\u0010 R\u0017\u0010\u0006\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001E\u001A\u0004\b!\u0010 R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001E\u001A\u0004\b\"\u0010 R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001A\u0004\b$\u0010%R\u0017\u0010\u000B\u001A\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000B\u0010&\u001A\u0004\b\'\u0010\u001AR\"\u0010\r\u001A\u00020\f8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\r\u0010(\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001A\u0010\u000E\u001A\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000E\u0010&\u001A\u0004\b-\u0010\u001AR\u001A\u0010\u000F\u001A\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000F\u0010(\u001A\u0004\b.\u0010*¨\u00061"}, d2 = {"Lcom/kakao/tv/player/models/VideoRequest;", "Landroid/os/Parcelable;", "Lcom/kakao/tv/player/models/enums/VideoType;", "type", "", "linkId", "referer", "fbId", "Lcom/kakao/tv/common/model/VideoProfile;", "videoProfile", "", "startPositionSec", "", "autoPlay", "replayCount", "continuousPlay", "<init>", "(Lcom/kakao/tv/player/models/enums/VideoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/VideoProfile;IZIZ)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/kakao/tv/player/models/enums/VideoType;", "getType", "()Lcom/kakao/tv/player/models/enums/VideoType;", "Ljava/lang/String;", "getLinkId", "()Ljava/lang/String;", "getReferer", "getFbId", "Lcom/kakao/tv/common/model/VideoProfile;", "getVideoProfile", "()Lcom/kakao/tv/common/model/VideoProfile;", "I", "getStartPositionSec", "Z", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "getReplayCount$kakaotv_player_release", "getContinuousPlay", "CREATOR", "Builder", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoRequest implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000F\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0002\u0010\u0005B\u000F\b\u0016\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\t\u001A\u00020\nJ\u0006\u0010\u0016\u001A\u00020\u0007J\b\u0010\u000B\u001A\u00020\u0000H\u0007J\u0010\u0010\f\u001A\u00020\u00002\b\u0010\f\u001A\u0004\u0018\u00010\u0004J\u000E\u0010\r\u001A\u00020\u00002\u0006\u0010\r\u001A\u00020\u0004J\u0006\u0010\u0017\u001A\u00020\u0000J\u0010\u0010\u000E\u001A\u00020\u00002\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FJ\u000E\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\u0004J\r\u0010\u0018\u001A\u00020\u0000H\u0000¢\u0006\u0002\b\u0019J\u000E\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u0013\u001A\u00020\u0012J\u000E\u0010\u0014\u001A\u00020\u00002\u0006\u0010\u0014\u001A\u00020\u0015J\u0006\u0010\u001B\u001A\u00020\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\u0004X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0012X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/player/models/VideoRequest$Builder;", "", "()V", "url", "", "(Ljava/lang/String;)V", "videoRequest", "Lcom/kakao/tv/player/models/VideoRequest;", "(Lcom/kakao/tv/player/models/VideoRequest;)V", "autoPlay", "", "continuousPlay", "fbId", "linkId", "profile", "Lcom/kakao/tv/common/model/VideoProfile;", "referer", "replayCount", "", "startPositionSec", "type", "Lcom/kakao/tv/player/models/enums/VideoType;", "build", "live", "replay", "replay$kakaotv_player_release", "startPosition", "vod", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private boolean autoPlay;
        private boolean continuousPlay;
        private String fbId;
        private String linkId;
        private VideoProfile profile;
        private String referer;
        private int replayCount;
        private int startPositionSec;
        private VideoType type;

        public Builder() {
            super();
            this.type = VideoType.INVALID;
            this.linkId = "";
            this.referer = "";
            this.startPositionSec = -1;
        }

        public Builder(VideoRequest videoRequest0) {
            A.checkNotNullParameter(videoRequest0, "videoRequest");
            super();
            this.type = VideoType.INVALID;
            this.linkId = "";
            this.referer = "";
            this.startPositionSec = -1;
            this.type = videoRequest0.getType();
            this.linkId = videoRequest0.getLinkId();
            this.referer = videoRequest0.getReferer();
            this.fbId = videoRequest0.getFbId();
            this.profile = videoRequest0.getVideoProfile();
            this.replayCount = videoRequest0.getReplayCount$kakaotv_player_release();
        }

        public Builder(String s) {
            A.checkNotNullParameter(s, "url");
            super();
            this.type = VideoType.INVALID;
            String s1 = "";
            this.linkId = "";
            this.referer = "";
            this.startPositionSec = -1;
            this.type = KakaoTVLinkifyUtils.getVideoType(s);
            String s2 = KakaoTVLinkifyUtils.getVideoKey(s);
            if(s2 != null) {
                s1 = s2;
            }
            this.linkId = s1;
            this.referer = s;
        }

        public final Builder autoPlay(boolean z) {
            this.autoPlay = z;
            return this;
        }

        public final VideoRequest build() {
            return this.type == VideoType.LIVE ? new VideoRequest(this.type, this.linkId, this.referer, this.fbId, VideoProfile.AUTO, this.startPositionSec, this.autoPlay, this.replayCount, this.continuousPlay, null) : new VideoRequest(this.type, this.linkId, this.referer, this.fbId, this.profile, this.startPositionSec, this.autoPlay, this.replayCount, this.continuousPlay, null);
        }

        public final Builder continuousPlay() {
            this.continuousPlay = true;
            return this;
        }

        public final Builder fbId(String s) {
            this.fbId = s;
            return this;
        }

        public final Builder linkId(String s) {
            A.checkNotNullParameter(s, "linkId");
            if(!KotlinUtils.isNumeric(s)) {
                switch(VideoRequest.Builder.WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
                    case 1: {
                        if(!N.endsWith$default(s, "@my", false, 2, null)) {
                            s = s + "@my";
                        }
                        break;
                    }
                    case 2: {
                        if(!N.endsWith$default(s, "@now", false, 2, null)) {
                            s = s + "@now";
                        }
                        break;
                    }
                    default: {
                        throw new IllegalStateException("linkId()를 호출하기 전에 live(), vod(), type()를 먼저 호출해서 타입을 지정해주지 않으면 올바르게 동작할 수 없습니다.");
                    }
                }
            }
            this.linkId = s;
            return this;
        }

        public final Builder live() {
            this.type = VideoType.LIVE;
            return this;
        }

        public final Builder profile(VideoProfile videoProfile0) {
            this.profile = videoProfile0;
            return this;
        }

        public final Builder referer(String s) {
            A.checkNotNullParameter(s, "referer");
            this.referer = s;
            return this;
        }

        public final Builder replay$kakaotv_player_release() {
            ++this.replayCount;
            return this;
        }

        public final Builder startPosition(int v) {
            this.startPositionSec = v;
            return this;
        }

        public final Builder type(VideoType videoType0) {
            A.checkNotNullParameter(videoType0, "type");
            this.type = videoType0;
            return this;
        }

        public final Builder vod() {
            this.type = VideoType.VOD;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/VideoRequest$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/VideoRequest;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/VideoRequest;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public VideoRequest createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new VideoRequest(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public VideoRequest[] newArray(int v) {
            return new VideoRequest[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private boolean autoPlay;
    private final boolean continuousPlay;
    private final String fbId;
    private final String linkId;
    private final String referer;
    private final int replayCount;
    private final int startPositionSec;
    private final VideoType type;
    private final VideoProfile videoProfile;

    static {
        VideoRequest.CREATOR = new CREATOR(null);
    }

    public VideoRequest(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        VideoType[] arr_videoType = VideoType.values();
        VideoType videoType0 = arr_videoType[parcel0.readInt()];
        String s = parcel0.readString();
        String s1 = s == null ? "" : s;
        A.checkNotNullExpressionValue(s1, "parcel.readString() ?: \"\"");
        String s2 = parcel0.readString();
        String s3 = s2 == null ? "" : s2;
        A.checkNotNullExpressionValue(s3, "parcel.readString() ?: \"\"");
        String s4 = parcel0.readString();
        this(videoType0, s1, s3, (s4 == null ? "" : s4), ((VideoProfile)b0.getOrNull(VideoProfile.values(), parcel0.readInt())), parcel0.readInt(), parcel0.readInt() == 1, parcel0.readInt(), parcel0.readInt() == 1);
    }

    private VideoRequest(VideoType videoType0, String s, String s1, String s2, VideoProfile videoProfile0, int v, boolean z, int v1, boolean z1) {
        super();
        this.type = videoType0;
        this.linkId = s;
        this.referer = s1;
        this.fbId = s2;
        this.videoProfile = videoProfile0;
        this.startPositionSec = v;
        this.autoPlay = z;
        this.replayCount = v1;
        this.continuousPlay = z1;
    }

    public VideoRequest(VideoType videoType0, String s, String s1, String s2, VideoProfile videoProfile0, int v, boolean z, int v1, boolean z1, s s3) {
        this(videoType0, s, s1, s2, videoProfile0, v, z, v1, z1);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final boolean getContinuousPlay() {
        return this.continuousPlay;
    }

    public final String getFbId() {
        return this.fbId;
    }

    public final String getLinkId() {
        return this.linkId;
    }

    public final String getReferer() {
        return this.referer;
    }

    public final int getReplayCount$kakaotv_player_release() {
        return this.replayCount;
    }

    public final int getStartPositionSec() {
        return this.startPositionSec;
    }

    public final VideoType getType() {
        return this.type;
    }

    public final VideoProfile getVideoProfile() {
        return this.videoProfile;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeInt(this.type.ordinal());
        parcel0.writeString(this.linkId);
        parcel0.writeString(this.referer);
        parcel0.writeString(this.fbId);
        parcel0.writeInt((this.videoProfile == null ? -1 : this.videoProfile.ordinal()));
        parcel0.writeInt(this.startPositionSec);
        parcel0.writeInt(((int)this.autoPlay));
        parcel0.writeInt(this.replayCount);
        parcel0.writeInt(((int)this.continuousPlay));
    }
}

