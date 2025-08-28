package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.kakao.tv.common.model.AgeType;
import com.kakao.tv.player.models.enums.LiveStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB\u00BB\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000E\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u000F\u001A\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0012\u0012\u0010\b\u0002\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0017\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0019\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\u0004\b\u001A\u0010\u001BB\u0011\b\u0016\u0012\u0006\u0010\u001D\u001A\u00020\u001C\u00A2\u0006\u0004\b\u001A\u0010\u001EJ\u001F\u0010\"\u001A\u00020!2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010 \u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b\"\u0010#J\u000F\u0010$\u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010&\u001A\u0004\b\'\u0010(R\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010&\u001A\u0004\b)\u0010(R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010*\u001A\u0004\b+\u0010,R\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010-\u001A\u0004\b.\u0010/R$\u0010\n\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\n\u00100\u001A\u0004\b1\u00102\"\u0004\b3\u00104R\u0019\u0010\f\u001A\u0004\u0018\u00010\u000B8\u0006\u00A2\u0006\f\n\u0004\b\f\u00105\u001A\u0004\b6\u00107R$\u0010\r\u001A\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\r\u0010-\u001A\u0004\b8\u0010/\"\u0004\b9\u0010:R\u0017\u0010\u000E\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010&\u001A\u0004\b;\u0010(R\u0017\u0010\u000F\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010-\u001A\u0004\b<\u0010/R\u0019\u0010\u0010\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010-\u001A\u0004\b=\u0010/R\u0019\u0010\u0011\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010-\u001A\u0004\b>\u0010/R\u001A\u0010\u0013\u001A\u00020\u00128\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0013\u0010?\u001A\u0004\b\u0013\u0010@R\u001F\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010A\u001A\u0004\bB\u0010CR\u001F\u0010\u0017\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\b\u0017\u0010A\u001A\u0004\bD\u0010CR\u0019\u0010\u0019\u001A\u0004\u0018\u00010\u00188\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010E\u001A\u0004\bF\u0010G\u00A8\u0006I"}, d2 = {"Lcom/kakao/tv/player/models/impression/Live;", "Landroid/os/Parcelable;", "", "id", "channelId", "Lcom/kakao/tv/player/models/impression/LiveType;", "liveType", "", "description", "Lcom/kakao/tv/player/models/enums/LiveStatus;", "status", "Lcom/kakao/tv/common/model/AgeType;", "ageLimit", "ccuCount", "playCount", "startTime", "thumbnailUrl", "coverThumbnailUrl", "", "isNeedPassword", "", "tagList", "Lcom/kakao/tv/player/models/impression/LiveProfile;", "liveProfileList", "Lcom/kakao/tv/player/models/impression/LiveAdditionalData;", "liveAdditionalData", "<init>", "(JJLcom/kakao/tv/player/models/impression/LiveType;Ljava/lang/String;Lcom/kakao/tv/player/models/enums/LiveStatus;Lcom/kakao/tv/common/model/AgeType;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lcom/kakao/tv/player/models/impression/LiveAdditionalData;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "J", "getId", "()J", "getChannelId", "Lcom/kakao/tv/player/models/impression/LiveType;", "getLiveType", "()Lcom/kakao/tv/player/models/impression/LiveType;", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "Lcom/kakao/tv/player/models/enums/LiveStatus;", "getStatus", "()Lcom/kakao/tv/player/models/enums/LiveStatus;", "setStatus", "(Lcom/kakao/tv/player/models/enums/LiveStatus;)V", "Lcom/kakao/tv/common/model/AgeType;", "getAgeLimit", "()Lcom/kakao/tv/common/model/AgeType;", "getCcuCount", "setCcuCount", "(Ljava/lang/String;)V", "getPlayCount", "getStartTime", "getThumbnailUrl", "getCoverThumbnailUrl", "Z", "()Z", "Ljava/util/List;", "getTagList", "()Ljava/util/List;", "getLiveProfileList", "Lcom/kakao/tv/player/models/impression/LiveAdditionalData;", "getLiveAdditionalData", "()Lcom/kakao/tv/player/models/impression/LiveAdditionalData;", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Live implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/Live$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/Live;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/Live;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public Live createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new Live(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public Live[] newArray(int v) {
            return new Live[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final AgeType ageLimit;
    private String ccuCount;
    private final long channelId;
    private final String coverThumbnailUrl;
    private final String description;
    private final long id;
    @c("needPassword")
    private final boolean isNeedPassword;
    private final LiveAdditionalData liveAdditionalData;
    private final List liveProfileList;
    private final LiveType liveType;
    private final long playCount;
    private final String startTime;
    private LiveStatus status;
    private final List tagList;
    private final String thumbnailUrl;

    static {
        Live.CREATOR = new CREATOR(null);
    }

    public Live() {
        this(0L, 0L, null, null, null, null, null, 0L, null, null, null, false, null, null, null, 0x7FFF, null);
    }

    public Live(long v, long v1, LiveType liveType0, String s, LiveStatus liveStatus0, AgeType ageType0, String s1, long v2, String s2, String s3, String s4, boolean z, List list0, List list1, LiveAdditionalData liveAdditionalData0) {
        A.checkNotNullParameter(s, "description");
        A.checkNotNullParameter(s2, "startTime");
        super();
        this.id = v;
        this.channelId = v1;
        this.liveType = liveType0;
        this.description = s;
        this.status = liveStatus0;
        this.ageLimit = ageType0;
        this.ccuCount = s1;
        this.playCount = v2;
        this.startTime = s2;
        this.thumbnailUrl = s3;
        this.coverThumbnailUrl = s4;
        this.isNeedPassword = z;
        this.tagList = list0;
        this.liveProfileList = list1;
        this.liveAdditionalData = liveAdditionalData0;
    }

    public Live(long v, long v1, LiveType liveType0, String s, LiveStatus liveStatus0, AgeType ageType0, String s1, long v2, String s2, String s3, String s4, boolean z, List list0, List list1, LiveAdditionalData liveAdditionalData0, int v3, s s5) {
        long v4 = 0L;
        String s6 = "";
        if((v3 & 0x80) == 0) {
            v4 = v2;
        }
        if((v3 & 0x100) == 0) {
            s6 = s2;
        }
        this(((v3 & 1) == 0 ? v : 0L), ((v3 & 2) == 0 ? v1 : 0L), ((v3 & 4) == 0 ? liveType0 : null), ((v3 & 8) == 0 ? s : ""), ((v3 & 16) == 0 ? liveStatus0 : null), ((v3 & 0x20) == 0 ? ageType0 : null), ((v3 & 0x40) == 0 ? s1 : null), v4, s6, ((v3 & 0x200) == 0 ? s3 : null), ((v3 & 0x400) == 0 ? s4 : null), ((v3 & 0x800) == 0 ? z : false), ((v3 & 0x1000) == 0 ? list0 : null), ((v3 & 0x2000) == 0 ? list1 : null), ((v3 & 0x4000) == 0 ? liveAdditionalData0 : null));
    }

    public Live(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        long v = parcel0.readLong();
        long v1 = parcel0.readLong();
        Object object0 = b0.getOrNull(LiveType.values(), parcel0.readInt());
        String s = parcel0.readString();
        String s1 = s == null ? "" : s;
        A.checkNotNullExpressionValue(s1, "parcel.readString() ?: \"\"");
        LiveStatus liveStatus0 = (LiveStatus)b0.getOrNull(LiveStatus.values(), parcel0.readInt());
        AgeType ageType0 = (AgeType)b0.getOrNull(AgeType.values(), parcel0.readInt());
        String s2 = parcel0.readString();
        long v2 = parcel0.readLong();
        String s3 = parcel0.readString();
        if(s3 == null) {
            s3 = "";
        }
        A.checkNotNullExpressionValue(s3, "parcel.readString() ?: \"\"");
        this(v, v1, ((LiveType)object0), s1, liveStatus0, ageType0, s2, v2, s3, parcel0.readString(), parcel0.readString(), parcel0.readByte() != 0, parcel0.createStringArrayList(), parcel0.createTypedArrayList(LiveProfile.CREATOR), ((LiveAdditionalData)parcel0.readParcelable(LiveAdditionalData.class.getClassLoader())));
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final AgeType getAgeLimit() {
        return this.ageLimit;
    }

    public final String getCcuCount() {
        return this.ccuCount;
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final String getCoverThumbnailUrl() {
        return this.coverThumbnailUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final long getId() {
        return this.id;
    }

    public final LiveAdditionalData getLiveAdditionalData() {
        return this.liveAdditionalData;
    }

    public final List getLiveProfileList() {
        return this.liveProfileList;
    }

    public final LiveType getLiveType() {
        return this.liveType;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final LiveStatus getStatus() {
        return this.status;
    }

    public final List getTagList() {
        return this.tagList;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final boolean isNeedPassword() {
        return this.isNeedPassword;
    }

    public final void setCcuCount(String s) {
        this.ccuCount = s;
    }

    public final void setStatus(LiveStatus liveStatus0) {
        this.status = liveStatus0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.id);
        parcel0.writeLong(this.channelId);
        int v1 = -1;
        parcel0.writeInt((this.liveType == null ? -1 : this.liveType.ordinal()));
        parcel0.writeString(this.description);
        parcel0.writeInt((this.status == null ? -1 : this.status.ordinal()));
        AgeType ageType0 = this.ageLimit;
        if(ageType0 != null) {
            v1 = ageType0.ordinal();
        }
        parcel0.writeInt(v1);
        parcel0.writeString(this.ccuCount);
        parcel0.writeLong(this.playCount);
        parcel0.writeString(this.startTime);
        parcel0.writeString(this.thumbnailUrl);
        parcel0.writeString(this.coverThumbnailUrl);
        parcel0.writeByte(((byte)this.isNeedPassword));
        parcel0.writeStringList(this.tagList);
        parcel0.writeTypedList(this.liveProfileList);
        parcel0.writeParcelable(this.liveAdditionalData, v);
    }
}

