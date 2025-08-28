package com.kakao.sdk.share.model;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u001C\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001C\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000E\u0010\rJF\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0011\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001B\u0010\u0015J \u0010 \u001A\u00020\u001F2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001E\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001A\u0004\b#\u0010\u000BR#\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001A\u0004\b%\u0010\rR#\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001A\u0004\b&\u0010\r¨\u0006\'"}, d2 = {"Lcom/kakao/sdk/share/model/SharingResult;", "Landroid/os/Parcelable;", "Landroid/content/Intent;", "intent", "", "", "warningMsg", "argumentMsg", "<init>", "(Landroid/content/Intent;Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Landroid/content/Intent;", "component2", "()Ljava/util/Map;", "component3", "copy", "(Landroid/content/Intent;Ljava/util/Map;Ljava/util/Map;)Lcom/kakao/sdk/share/model/SharingResult;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/content/Intent;", "getIntent", "Ljava/util/Map;", "getWarningMsg", "getArgumentMsg", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class SharingResult implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final SharingResult createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Intent intent0 = (Intent)parcel0.readParcelable(SharingResult.class.getClassLoader());
            int v = parcel0.readInt();
            LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
            for(int v2 = 0; v2 != v; ++v2) {
                linkedHashMap0.put(parcel0.readString(), parcel0.readString());
            }
            int v3 = parcel0.readInt();
            LinkedHashMap linkedHashMap1 = new LinkedHashMap(v3);
            for(int v1 = 0; v1 != v3; ++v1) {
                linkedHashMap1.put(parcel0.readString(), parcel0.readString());
            }
            return new SharingResult(intent0, linkedHashMap0, linkedHashMap1);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final SharingResult[] newArray(int v) {
            return new SharingResult[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Map argumentMsg;
    private final Intent intent;
    private final Map warningMsg;

    static {
        SharingResult.CREATOR = new Creator();
    }

    public SharingResult(Intent intent0, Map map0, Map map1) {
        A.checkNotNullParameter(intent0, "intent");
        A.checkNotNullParameter(map0, "warningMsg");
        A.checkNotNullParameter(map1, "argumentMsg");
        super();
        this.intent = intent0;
        this.warningMsg = map0;
        this.argumentMsg = map1;
    }

    public final Intent component1() {
        return this.intent;
    }

    public final Map component2() {
        return this.warningMsg;
    }

    public final Map component3() {
        return this.argumentMsg;
    }

    public final SharingResult copy(Intent intent0, Map map0, Map map1) {
        A.checkNotNullParameter(intent0, "intent");
        A.checkNotNullParameter(map0, "warningMsg");
        A.checkNotNullParameter(map1, "argumentMsg");
        return new SharingResult(intent0, map0, map1);
    }

    public static SharingResult copy$default(SharingResult sharingResult0, Intent intent0, Map map0, Map map1, int v, Object object0) {
        if((v & 1) != 0) {
            intent0 = sharingResult0.intent;
        }
        if((v & 2) != 0) {
            map0 = sharingResult0.warningMsg;
        }
        if((v & 4) != 0) {
            map1 = sharingResult0.argumentMsg;
        }
        return sharingResult0.copy(intent0, map0, map1);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SharingResult)) {
            return false;
        }
        if(!A.areEqual(this.intent, ((SharingResult)object0).intent)) {
            return false;
        }
        return A.areEqual(this.warningMsg, ((SharingResult)object0).warningMsg) ? A.areEqual(this.argumentMsg, ((SharingResult)object0).argumentMsg) : false;
    }

    public final Map getArgumentMsg() {
        return this.argumentMsg;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final Map getWarningMsg() {
        return this.warningMsg;
    }

    @Override
    public int hashCode() {
        return this.argumentMsg.hashCode() + (this.warningMsg.hashCode() + this.intent.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "SharingResult(intent=" + this.intent + ", warningMsg=" + this.warningMsg + ", argumentMsg=" + this.argumentMsg + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeParcelable(this.intent, v);
        parcel0.writeInt(this.warningMsg.size());
        for(Object object0: this.warningMsg.entrySet()) {
            parcel0.writeString(((String)((Map.Entry)object0).getKey()));
            parcel0.writeString(((String)((Map.Entry)object0).getValue()));
        }
        parcel0.writeInt(this.argumentMsg.size());
        for(Object object1: this.argumentMsg.entrySet()) {
            parcel0.writeString(((String)((Map.Entry)object1).getKey()));
            parcel0.writeString(((String)((Map.Entry)object1).getValue()));
        }
    }
}

