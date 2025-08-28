package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J.\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001A\u0010\u0014J\u0010\u0010\u001B\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001B\u0010\u0012J\u001A\u0010\u001E\u001A\u00020\u00062\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CHÖ\u0003¢\u0006\u0004\b\u001E\u0010\u001FR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001A\u0004\b!\u0010\u0014R\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001A\u0004\b#\u0010\u0012R\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001A\u0004\b\u0007\u0010\u0017¨\u0006&"}, d2 = {"Lcom/kakao/tv/player/models/impression/ClipChapterThumnail;", "Landroid/os/Parcelable;", "", "thumbnailUrl", "", "timeInSec", "", "isDefault", "<init>", "(Ljava/lang/String;IZ)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;IZ)Lcom/kakao/tv/player/models/impression/ClipChapterThumnail;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getThumbnailUrl", "I", "getTimeInSec", "Z", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ClipChapterThumnail implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/ClipChapterThumnail$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/ClipChapterThumnail;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/ClipChapterThumnail;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public ClipChapterThumnail createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ClipChapterThumnail(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public ClipChapterThumnail[] newArray(int v) {
            return new ClipChapterThumnail[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final boolean isDefault;
    private final String thumbnailUrl;
    private final int timeInSec;

    static {
        ClipChapterThumnail.CREATOR = new CREATOR(null);
    }

    public ClipChapterThumnail(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        String s = parcel0.readString();
        if(s == null) {
            s = "";
        }
        A.checkNotNullExpressionValue(s, "parcel.readString() ?: \"\"");
        this(s, parcel0.readInt(), parcel0.readByte() != 0);
    }

    public ClipChapterThumnail(String s, int v, boolean z) {
        A.checkNotNullParameter(s, "thumbnailUrl");
        super();
        this.thumbnailUrl = s;
        this.timeInSec = v;
        this.isDefault = z;
    }

    public final String component1() {
        return this.thumbnailUrl;
    }

    public final int component2() {
        return this.timeInSec;
    }

    public final boolean component3() {
        return this.isDefault;
    }

    public final ClipChapterThumnail copy(String s, int v, boolean z) {
        A.checkNotNullParameter(s, "thumbnailUrl");
        return new ClipChapterThumnail(s, v, z);
    }

    public static ClipChapterThumnail copy$default(ClipChapterThumnail clipChapterThumnail0, String s, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = clipChapterThumnail0.thumbnailUrl;
        }
        if((v1 & 2) != 0) {
            v = clipChapterThumnail0.timeInSec;
        }
        if((v1 & 4) != 0) {
            z = clipChapterThumnail0.isDefault;
        }
        return clipChapterThumnail0.copy(s, v, z);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof ClipChapterThumnail && A.areEqual(this.thumbnailUrl, ((ClipChapterThumnail)object0).thumbnailUrl) && this.timeInSec == ((ClipChapterThumnail)object0).timeInSec && this.isDefault == ((ClipChapterThumnail)object0).isDefault;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getTimeInSec() {
        return this.timeInSec;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.timeInSec, (this.thumbnailUrl == null ? 0 : this.thumbnailUrl.hashCode()) * 0x1F, 0x1F);
        int v1 = this.isDefault;
        if(v1) {
            v1 = 1;
        }
        return v + v1;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ClipChapterThumnail(thumbnailUrl=");
        stringBuilder0.append(this.thumbnailUrl);
        stringBuilder0.append(", timeInSec=");
        stringBuilder0.append(this.timeInSec);
        stringBuilder0.append(", isDefault=");
        return z.l(stringBuilder0, this.isDefault, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.thumbnailUrl);
        parcel0.writeInt(this.timeInSec);
        parcel0.writeByte(((byte)this.isDefault));
    }
}

