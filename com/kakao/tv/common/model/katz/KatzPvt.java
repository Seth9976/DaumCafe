package com.kakao.tv.common.model.katz;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ.\u0010\r\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000F\u0010\nJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J \u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001ER$\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\n\"\u0004\b!\u0010\"R*\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001A\u0004\b$\u0010\f\"\u0004\b%\u0010&¨\u0006\'"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPvt;", "Landroid/os/Parcelable;", "", "version", "", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent;", "events", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/kakao/tv/common/model/katz/KatzPvt;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getVersion", "setVersion", "(Ljava/lang/String;)V", "Ljava/util/List;", "getEvents", "setEvents", "(Ljava/util/List;)V", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzPvt implements Parcelable {
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final KatzPvt createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "in");
            String s = parcel0.readString();
            if(parcel0.readInt() != 0) {
                int v = parcel0.readInt();
                ArrayList arrayList0 = new ArrayList(v);
                while(v != 0) {
                    arrayList0.add(((KatzPvtEvent)KatzPvtEvent.CREATOR.createFromParcel(parcel0)));
                    --v;
                }
                return new KatzPvt(s, arrayList0);
            }
            return new KatzPvt(s, null);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final KatzPvt[] newArray(int v) {
            return new KatzPvt[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private List events;
    private String version;

    static {
        KatzPvt.CREATOR = new Creator();
    }

    public KatzPvt() {
        this(null, null, 3, null);
    }

    public KatzPvt(String s, List list0) {
        super();
        this.version = s;
        this.events = list0;
    }

    public KatzPvt(String s, List list0, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            list0 = null;
        }
        this(s, list0);
    }

    public final String component1() {
        return this.version;
    }

    public final List component2() {
        return this.events;
    }

    public final KatzPvt copy(String s, List list0) {
        return new KatzPvt(s, list0);
    }

    public static KatzPvt copy$default(KatzPvt katzPvt0, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = katzPvt0.version;
        }
        if((v & 2) != 0) {
            list0 = katzPvt0.events;
        }
        return katzPvt0.copy(s, list0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KatzPvt && A.areEqual(this.version, ((KatzPvt)object0).version) && A.areEqual(this.events, ((KatzPvt)object0).events);
    }

    public final List getEvents() {
        return this.events;
    }

    public final String getVersion() {
        return this.version;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.version == null ? 0 : this.version.hashCode();
        List list0 = this.events;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    public final void setEvents(List list0) {
        this.events = list0;
    }

    public final void setVersion(String s) {
        this.version = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KatzPvt(version=");
        stringBuilder0.append(this.version);
        stringBuilder0.append(", events=");
        return d.d(stringBuilder0, this.events, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.version);
        List list0 = this.events;
        if(list0 != null) {
            parcel0.writeInt(1);
            parcel0.writeInt(list0.size());
            for(Object object0: list0) {
                ((KatzPvtEvent)object0).writeToParcel(parcel0, 0);
            }
            return;
        }
        parcel0.writeInt(0);
    }
}

