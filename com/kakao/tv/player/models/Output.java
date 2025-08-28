package com.kakao.tv.player.models;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import com.kakao.tv.common.model.VideoProfile;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,B3\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\t\u0010\rJ\u001F\u0010\u0011\u001A\u00020\u00102\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001A\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ<\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007H\u00C6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u0019J\u0010\u0010\u001F\u001A\u00020\u000EH\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010\u0014J\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010 H\u00D6\u0003\u00A2\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010%\u001A\u0004\b&\u0010\u0016R\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010%\u001A\u0004\b\'\u0010\u0016R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010(\u001A\u0004\b)\u0010\u0019R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010*\u001A\u0004\b+\u0010\u001B\u00A8\u0006-"}, d2 = {"Lcom/kakao/tv/player/models/Output;", "Landroid/os/Parcelable;", "", "width", "height", "", "label", "Lcom/kakao/tv/common/model/VideoProfile;", "profile", "<init>", "(JJLjava/lang/String;Lcom/kakao/tv/common/model/VideoProfile;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()J", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lcom/kakao/tv/common/model/VideoProfile;", "copy", "(JJLjava/lang/String;Lcom/kakao/tv/common/model/VideoProfile;)Lcom/kakao/tv/player/models/Output;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getWidth", "getHeight", "Ljava/lang/String;", "getLabel", "Lcom/kakao/tv/common/model/VideoProfile;", "getProfile", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Output implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/Output$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/Output;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/Output;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public Output createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new Output(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public Output[] newArray(int v) {
            return new Output[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final long height;
    private final String label;
    private final VideoProfile profile;
    private final long width;

    static {
        Output.CREATOR = new CREATOR(null);
    }

    public Output() {
        this(0L, 0L, null, null, 15, null);
    }

    public Output(long v, long v1, String s, VideoProfile videoProfile0) {
        super();
        this.width = v;
        this.height = v1;
        this.label = s;
        this.profile = videoProfile0;
    }

    public Output(long v, long v1, String s, VideoProfile videoProfile0, int v2, s s1) {
        this(((v2 & 1) == 0 ? v : 0L), ((v2 & 2) == 0 ? v1 : 0L), ((v2 & 4) == 0 ? s : null), ((v2 & 8) == 0 ? videoProfile0 : null));
    }

    public Output(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readLong(), parcel0.readLong(), parcel0.readString(), ((VideoProfile)b0.getOrNull(VideoProfile.values(), parcel0.readInt())));
    }

    public final long component1() {
        return this.width;
    }

    public final long component2() {
        return this.height;
    }

    public final String component3() {
        return this.label;
    }

    public final VideoProfile component4() {
        return this.profile;
    }

    public final Output copy(long v, long v1, String s, VideoProfile videoProfile0) {
        return new Output(v, v1, s, videoProfile0);
    }

    public static Output copy$default(Output output0, long v, long v1, String s, VideoProfile videoProfile0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = output0.width;
        }
        if((v2 & 2) != 0) {
            v1 = output0.height;
        }
        if((v2 & 4) != 0) {
            s = output0.label;
        }
        if((v2 & 8) != 0) {
            videoProfile0 = output0.profile;
        }
        return output0.copy(v, v1, s, videoProfile0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof Output && this.width == ((Output)object0).width && this.height == ((Output)object0).height && A.areEqual(this.label, ((Output)object0).label) && A.areEqual(this.profile, ((Output)object0).profile);
    }

    public final long getHeight() {
        return this.height;
    }

    public final String getLabel() {
        return this.label;
    }

    public final VideoProfile getProfile() {
        return this.profile;
    }

    public final long getWidth() {
        return this.width;
    }

    @Override
    public int hashCode() {
        int v = a.c(Long.hashCode(this.width) * 0x1F, 0x1F, this.height);
        int v1 = 0;
        int v2 = this.label == null ? 0 : this.label.hashCode();
        VideoProfile videoProfile0 = this.profile;
        if(videoProfile0 != null) {
            v1 = videoProfile0.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "Output(width=" + this.width + ", height=" + this.height + ", label=" + this.label + ", profile=" + this.profile + ")";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.width);
        parcel0.writeLong(this.height);
        parcel0.writeString(this.label);
        parcel0.writeInt((this.profile == null ? -1 : this.profile.ordinal()));
    }
}

