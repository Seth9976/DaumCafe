package com.kakao.tv.common.model.qoe;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000B\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0012\u0010\r\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ4\u0010\u000E\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J \u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001ER\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\nR\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\fR\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001F\u001A\u0004\b#\u0010\n¨\u0006$"}, d2 = {"Lcom/kakao/tv/common/model/qoe/QoeEvent;", "Landroid/os/Parcelable;", "", "name", "", "time", "type", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/kakao/tv/common/model/qoe/QoeEvent;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "Ljava/lang/Integer;", "getTime", "getType", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class QoeEvent implements Parcelable {
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final QoeEvent createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "in");
            String s = parcel0.readString();
            return parcel0.readInt() == 0 ? new QoeEvent(s, null, parcel0.readString()) : new QoeEvent(s, parcel0.readInt(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final QoeEvent[] newArray(int v) {
            return new QoeEvent[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String name;
    private final Integer time;
    private final String type;

    static {
        QoeEvent.CREATOR = new Creator();
    }

    public QoeEvent(String s, Integer integer0, String s1) {
        super();
        this.name = s;
        this.time = integer0;
        this.type = s1;
    }

    public final String component1() {
        return this.name;
    }

    public final Integer component2() {
        return this.time;
    }

    public final String component3() {
        return this.type;
    }

    public final QoeEvent copy(String s, Integer integer0, String s1) {
        return new QoeEvent(s, integer0, s1);
    }

    public static QoeEvent copy$default(QoeEvent qoeEvent0, String s, Integer integer0, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = qoeEvent0.name;
        }
        if((v & 2) != 0) {
            integer0 = qoeEvent0.time;
        }
        if((v & 4) != 0) {
            s1 = qoeEvent0.type;
        }
        return qoeEvent0.copy(s, integer0, s1);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof QoeEvent && A.areEqual(this.name, ((QoeEvent)object0).name) && A.areEqual(this.time, ((QoeEvent)object0).time) && A.areEqual(this.type, ((QoeEvent)object0).type);
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getTime() {
        return this.time;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.name == null ? 0 : this.name.hashCode();
        int v2 = this.time == null ? 0 : this.time.hashCode();
        String s = this.type;
        if(s != null) {
            v = s.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("QoeEvent(name=");
        stringBuilder0.append(this.name);
        stringBuilder0.append(", time=");
        stringBuilder0.append(this.time);
        stringBuilder0.append(", type=");
        return j0.r(stringBuilder0, this.type, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1;
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.name);
        Integer integer0 = this.time;
        if(integer0 == null) {
            v1 = 0;
        }
        else {
            parcel0.writeInt(1);
            v1 = (int)integer0;
        }
        parcel0.writeInt(v1);
        parcel0.writeString(this.type);
    }
}

