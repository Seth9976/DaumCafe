package com.kakao.tv.player.models.toros;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B\u001B\u0012\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000B\u001A\u00020\n2\u0006\u0010\b\u001A\u00020\u0007H\u0002¢\u0006\u0004\b\u000B\u0010\tJ\u001F\u0010\u000E\u001A\u00020\n2\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\r\u001A\u00020\fH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001C\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0014\u001A\u00020\u00002\u0014\b\u0002\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0011J\u001A\u0010\u001C\u001A\u00020\u001B2\b\u0010\u001A\u001A\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001C\u0010\u001DR&\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001E\u001A\u0004\b\u001F\u0010\u0013¨\u0006!"}, d2 = {"Lcom/kakao/tv/player/models/toros/FeedbackData;", "Landroid/os/Parcelable;", "", "", "customProps", "<init>", "(Ljava/util/Map;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Lkotlin/L;", "writeToMap", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lcom/kakao/tv/player/models/toros/FeedbackData;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getCustomProps", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class FeedbackData implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001C\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001A\u00020\bH\u0002J\u0010\u0010\t\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\bH\u0016J\u001D\u0010\n\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000B2\u0006\u0010\f\u001A\u00020\rH\u0016¢\u0006\u0002\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/models/toros/FeedbackData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/toros/FeedbackData;", "()V", "buildTheMap", "", "", "parcel", "Landroid/os/Parcel;", "createFromParcel", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/toros/FeedbackData;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public static final Map access$buildTheMap(CREATOR feedbackData$CREATOR0, Parcel parcel0) {
            return feedbackData$CREATOR0.buildTheMap(parcel0);
        }

        private final Map buildTheMap(Parcel parcel0) {
            int v = parcel0.readInt();
            Map map0 = new HashMap(v);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    String s = parcel0.readString();
                    String s1 = parcel0.readString();
                    A.checkNotNull(s);
                    A.checkNotNull(s1);
                    map0.put(s, s1);
                    if(v1 == v) {
                        break;
                    }
                }
            }
            return map0;
        }

        public FeedbackData createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new FeedbackData(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public FeedbackData[] newArray(int v) {
            return new FeedbackData[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    @c("custom_props")
    private final Map customProps;

    static {
        FeedbackData.CREATOR = new CREATOR(null);
    }

    public FeedbackData(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(CREATOR.access$buildTheMap(FeedbackData.CREATOR, parcel0));
    }

    public FeedbackData(Map map0) {
        A.checkNotNullParameter(map0, "customProps");
        super();
        this.customProps = map0;
    }

    public final Map component1() {
        return this.customProps;
    }

    public final FeedbackData copy(Map map0) {
        A.checkNotNullParameter(map0, "customProps");
        return new FeedbackData(map0);
    }

    public static FeedbackData copy$default(FeedbackData feedbackData0, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = feedbackData0.customProps;
        }
        return feedbackData0.copy(map0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof FeedbackData && A.areEqual(this.customProps, ((FeedbackData)object0).customProps);
    }

    public final Map getCustomProps() {
        return this.customProps;
    }

    @Override
    public int hashCode() {
        return this.customProps == null ? 0 : this.customProps.hashCode();
    }

    @Override
    public String toString() {
        return "FeedbackData(customProps=" + this.customProps + ")";
    }

    private final void writeToMap(Parcel parcel0) {
        parcel0.writeInt(this.customProps.size());
        for(Object object0: this.customProps.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            String s1 = (String)((Map.Entry)object0).getValue();
            parcel0.writeString(s);
            parcel0.writeString(s1);
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        this.writeToMap(parcel0);
    }
}

