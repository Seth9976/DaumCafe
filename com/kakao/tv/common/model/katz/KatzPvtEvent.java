package com.kakao.tv.common.model.katz;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u000278B=\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n\u00A2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\nH\u00C6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u0013J\u0010\u0010\u001B\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u0011J\u001A\u0010\u001E\u001A\u00020\u00022\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CH\u00D6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b \u0010\u0011J \u0010%\u001A\u00020$2\u0006\u0010\"\u001A\u00020!2\u0006\u0010#\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010\'\u001A\u0004\b(\u0010\u000FR\"\u0010\u0005\u001A\u00020\u00048\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0005\u0010)\u001A\u0004\b*\u0010\u0011\"\u0004\b+\u0010,R\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010-\u001A\u0004\b.\u0010\u0013R$\u0010\t\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\t\u0010/\u001A\u0004\b0\u0010\u0015\"\u0004\b1\u00102R$\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u000B\u00103\u001A\u0004\b4\u0010\u0017\"\u0004\b5\u00106\u00A8\u00069"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPvtEvent;", "Landroid/os/Parcelable;", "", "withAdId", "", "time", "", "url", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;", "type", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;", "name", "<init>", "(ZILjava/lang/String;Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;)V", "component1", "()Z", "component2", "()I", "component3", "()Ljava/lang/String;", "component4", "()Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;", "component5", "()Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;", "copy", "(ZILjava/lang/String;Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;)Lcom/kakao/tv/common/model/katz/KatzPvtEvent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Z", "getWithAdId", "I", "getTime", "setTime", "(I)V", "Ljava/lang/String;", "getUrl", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;", "getType", "setType", "(Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;)V", "Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;", "getName", "setName", "(Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;)V", "Name", "Type", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzPvtEvent implements Parcelable {
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final KatzPvtEvent createFromParcel(Parcel parcel0) {
            Type katzPvtEvent$Type0;
            A.checkNotNullParameter(parcel0, "in");
            boolean z = parcel0.readInt() != 0;
            int v = parcel0.readInt();
            String s = parcel0.readString();
            if(parcel0.readInt() == 0) {
                katzPvtEvent$Type0 = null;
            }
            else {
                String s1 = parcel0.readString();
                katzPvtEvent$Type0 = (Type)Enum.valueOf(Type.class, s1);
            }
            if(parcel0.readInt() != 0) {
                String s2 = parcel0.readString();
                return new KatzPvtEvent(z, v, s, katzPvtEvent$Type0, ((Name)Enum.valueOf(Name.class, s2)));
            }
            return new KatzPvtEvent(z, v, s, katzPvtEvent$Type0, null);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final KatzPvtEvent[] newArray(int v) {
            return new KatzPvtEvent[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Name;", "", "(Ljava/lang/String;I)V", "IMPRESSION", "START", "PLAYING", "WATCHING", "COMPLETE", "PROFILE_CHANGE", "AD_REQUEST", "END", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class Name extends Enum {
        private static final Name[] $VALUES;
        @c("ad_request")
        public static final enum Name AD_REQUEST;
        @c("complete")
        public static final enum Name COMPLETE;
        @c("end")
        public static final enum Name END;
        @c("impression")
        public static final enum Name IMPRESSION;
        @c("playing")
        public static final enum Name PLAYING;
        @c("profile_change")
        public static final enum Name PROFILE_CHANGE;
        @c("start")
        public static final enum Name START;
        @c("watching")
        public static final enum Name WATCHING;

        static {
            Name.IMPRESSION = new Name("IMPRESSION", 0);
            Name.START = new Name("START", 1);
            Name.PLAYING = new Name("PLAYING", 2);
            Name.WATCHING = new Name("WATCHING", 3);
            Name.COMPLETE = new Name("COMPLETE", 4);
            Name.PROFILE_CHANGE = new Name("PROFILE_CHANGE", 5);
            Name.AD_REQUEST = new Name("AD_REQUEST", 6);
            Name.END = new Name("END", 7);
            Name.$VALUES = new Name[]{Name.IMPRESSION, Name.START, Name.PLAYING, Name.WATCHING, Name.COMPLETE, Name.PROFILE_CHANGE, Name.AD_REQUEST, Name.END};
        }

        private Name(String s, int v) {
            super(s, v);
        }

        public static Name valueOf(String s) {
            return (Name)Enum.valueOf(Name.class, s);
        }

        public static Name[] values() {
            return (Name[])Name.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPvtEvent$Type;", "", "(Ljava/lang/String;I)V", "INTERVAL", "RUNNING_TIME", "OFFSET", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        @c("interval")
        public static final enum Type INTERVAL;
        @c("offset")
        public static final enum Type OFFSET;
        @c("running_time")
        public static final enum Type RUNNING_TIME;

        static {
            Type.INTERVAL = new Type("INTERVAL", 0);
            Type.RUNNING_TIME = new Type("RUNNING_TIME", 1);
            Type.OFFSET = new Type("OFFSET", 2);
            Type.$VALUES = new Type[]{Type.INTERVAL, Type.RUNNING_TIME, Type.OFFSET};
        }

        private Type(String s, int v) {
            super(s, v);
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
            return (Type[])Type.$VALUES.clone();
        }
    }

    public static final Parcelable.Creator CREATOR;
    private Name name;
    private int time;
    private Type type;
    private final String url;
    private final boolean withAdId;

    static {
        KatzPvtEvent.CREATOR = new Creator();
    }

    public KatzPvtEvent() {
        this(false, 0, null, null, null, 0x1F, null);
    }

    public KatzPvtEvent(boolean z, int v, String s, Type katzPvtEvent$Type0, Name katzPvtEvent$Name0) {
        A.checkNotNullParameter(s, "url");
        super();
        this.withAdId = z;
        this.time = v;
        this.url = s;
        this.type = katzPvtEvent$Type0;
        this.name = katzPvtEvent$Name0;
    }

    public KatzPvtEvent(boolean z, int v, String s, Type katzPvtEvent$Type0, Name katzPvtEvent$Name0, int v1, s s1) {
        if((v1 & 4) != 0) {
            s = "";
        }
        this(((v1 & 1) == 0 ? z : false), ((v1 & 2) == 0 ? v : 0), s, ((v1 & 8) == 0 ? katzPvtEvent$Type0 : null), ((v1 & 16) == 0 ? katzPvtEvent$Name0 : null));
    }

    public final boolean component1() {
        return this.withAdId;
    }

    public final int component2() {
        return this.time;
    }

    public final String component3() {
        return this.url;
    }

    public final Type component4() {
        return this.type;
    }

    public final Name component5() {
        return this.name;
    }

    public final KatzPvtEvent copy(boolean z, int v, String s, Type katzPvtEvent$Type0, Name katzPvtEvent$Name0) {
        A.checkNotNullParameter(s, "url");
        return new KatzPvtEvent(z, v, s, katzPvtEvent$Type0, katzPvtEvent$Name0);
    }

    public static KatzPvtEvent copy$default(KatzPvtEvent katzPvtEvent0, boolean z, int v, String s, Type katzPvtEvent$Type0, Name katzPvtEvent$Name0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = katzPvtEvent0.withAdId;
        }
        if((v1 & 2) != 0) {
            v = katzPvtEvent0.time;
        }
        if((v1 & 4) != 0) {
            s = katzPvtEvent0.url;
        }
        if((v1 & 8) != 0) {
            katzPvtEvent$Type0 = katzPvtEvent0.type;
        }
        if((v1 & 16) != 0) {
            katzPvtEvent$Name0 = katzPvtEvent0.name;
        }
        return katzPvtEvent0.copy(z, v, s, katzPvtEvent$Type0, katzPvtEvent$Name0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KatzPvtEvent && this.withAdId == ((KatzPvtEvent)object0).withAdId && this.time == ((KatzPvtEvent)object0).time && A.areEqual(this.url, ((KatzPvtEvent)object0).url) && A.areEqual(this.type, ((KatzPvtEvent)object0).type) && A.areEqual(this.name, ((KatzPvtEvent)object0).name);
    }

    public final Name getName() {
        return this.name;
    }

    public final int getTime() {
        return this.time;
    }

    public final Type getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getWithAdId() {
        return this.withAdId;
    }

    @Override
    public int hashCode() {
        int v = this.withAdId;
        if(v) {
            v = 1;
        }
        int v1 = j0.c(this.time, v * 0x1F, 0x1F);
        int v2 = 0;
        int v3 = this.url == null ? 0 : this.url.hashCode();
        int v4 = this.type == null ? 0 : this.type.hashCode();
        Name katzPvtEvent$Name0 = this.name;
        if(katzPvtEvent$Name0 != null) {
            v2 = katzPvtEvent$Name0.hashCode();
        }
        return ((v1 + v3) * 0x1F + v4) * 0x1F + v2;
    }

    public final void setName(Name katzPvtEvent$Name0) {
        this.name = katzPvtEvent$Name0;
    }

    public final void setTime(int v) {
        this.time = v;
    }

    public final void setType(Type katzPvtEvent$Type0) {
        this.type = katzPvtEvent$Type0;
    }

    @Override
    public String toString() {
        return "KatzPvtEvent(withAdId=" + this.withAdId + ", time=" + this.time + ", url=" + this.url + ", type=" + this.type + ", name=" + this.name + ")";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeInt(((int)this.withAdId));
        parcel0.writeInt(this.time);
        parcel0.writeString(this.url);
        Type katzPvtEvent$Type0 = this.type;
        if(katzPvtEvent$Type0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeString(katzPvtEvent$Type0.name());
        }
        Name katzPvtEvent$Name0 = this.name;
        if(katzPvtEvent$Name0 != null) {
            parcel0.writeInt(1);
            parcel0.writeString(katzPvtEvent$Name0.name());
            return;
        }
        parcel0.writeInt(0);
    }
}

