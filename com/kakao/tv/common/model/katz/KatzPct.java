package com.kakao.tv.common.model.katz;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001C\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001A\u00020\u000BHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001A\u0010\u0011\u001A\u00020\u00102\b\u0010\u000F\u001A\u0004\u0018\u00010\u000EHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u000BHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0016\u001A\u00020\u000BHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0003\u0010\u001A\u001A\u0004\b\u001B\u0010\u0007\"\u0004\b\u001C\u0010\u0005¨\u0006\u001D"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPct;", "Landroid/os/Parcelable;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/kakao/tv/common/model/katz/KatzPct;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUrl", "setUrl", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzPct implements Parcelable {
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final KatzPct createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "in");
            return new KatzPct(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final KatzPct[] newArray(int v) {
            return new KatzPct[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private String url;

    static {
        KatzPct.CREATOR = new Creator();
    }

    public KatzPct() {
        this(null, 1, null);
    }

    public KatzPct(String s) {
        super();
        this.url = s;
    }

    public KatzPct(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        this(s);
    }

    public final String component1() {
        return this.url;
    }

    public final KatzPct copy(String s) {
        return new KatzPct(s);
    }

    public static KatzPct copy$default(KatzPct katzPct0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = katzPct0.url;
        }
        return katzPct0.copy(s);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KatzPct && A.areEqual(this.url, ((KatzPct)object0).url);
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.url == null ? 0 : this.url.hashCode();
    }

    public final void setUrl(String s) {
        this.url = s;
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("KatzPct(url="), this.url, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.url);
    }
}

