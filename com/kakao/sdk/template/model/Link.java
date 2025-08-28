package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.kakao.sdk.common.json.MapToQueryAdapter;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.b;
import r6.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u00A2\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0012\u0010\f\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\f\u0010\u000BJ\u001E\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001E\u0010\u000F\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u000EJX\u0010\u0010\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H\u00C6\u0001\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u0012\u0010\u000BJ\u0010\u0010\u0014\u001A\u00020\u0013H\u00D6\u0001\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u00D6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0013H\u00D6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u0015J \u0010 \u001A\u00020\u001F2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001E\u001A\u00020\u0013H\u00D6\u0001\u00A2\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010\"\u001A\u0004\b#\u0010\u000BR\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010\"\u001A\u0004\b$\u0010\u000BR(\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0006\u0010%\u001A\u0004\b&\u0010\u000ER(\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0007\u0010%\u001A\u0004\b\'\u0010\u000E\u00A8\u0006("}, d2 = {"Lcom/kakao/sdk/template/model/Link;", "Landroid/os/Parcelable;", "", "webUrl", "mobileWebUrl", "", "androidExecutionParams", "iosExecutionParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Lcom/kakao/sdk/template/model/Link;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getWebUrl", "getMobileWebUrl", "Ljava/util/Map;", "getAndroidExecutionParams", "getIosExecutionParams", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Link implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final Link createFromParcel(Parcel parcel0) {
            LinkedHashMap linkedHashMap1;
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            LinkedHashMap linkedHashMap0 = null;
            if(parcel0.readInt() == 0) {
                linkedHashMap1 = null;
            }
            else {
                int v1 = parcel0.readInt();
                linkedHashMap1 = new LinkedHashMap(v1);
                for(int v2 = 0; v2 != v1; ++v2) {
                    linkedHashMap1.put(parcel0.readString(), parcel0.readString());
                }
            }
            if(parcel0.readInt() != 0) {
                int v3 = parcel0.readInt();
                linkedHashMap0 = new LinkedHashMap(v3);
                for(int v = 0; v != v3; ++v) {
                    linkedHashMap0.put(parcel0.readString(), parcel0.readString());
                }
            }
            return new Link(s, s1, linkedHashMap1, linkedHashMap0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final Link[] newArray(int v) {
            return new Link[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    @b(MapToQueryAdapter.class)
    @c("android_execution_params")
    private final Map androidExecutionParams;
    @b(MapToQueryAdapter.class)
    @c("ios_execution_params")
    private final Map iosExecutionParams;
    private final String mobileWebUrl;
    private final String webUrl;

    static {
        Link.CREATOR = new Creator();
    }

    public Link() {
        this(null, null, null, null, 15, null);
    }

    public Link(String s) {
        this(s, null, null, null, 14, null);
    }

    public Link(String s, String s1) {
        this(s, s1, null, null, 12, null);
    }

    public Link(String s, String s1, Map map0) {
        this(s, s1, map0, null, 8, null);
    }

    public Link(String s, String s1, Map map0, Map map1) {
        super();
        this.webUrl = s;
        this.mobileWebUrl = s1;
        this.androidExecutionParams = map0;
        this.iosExecutionParams = map1;
    }

    public Link(String s, String s1, Map map0, Map map1, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            map0 = null;
        }
        if((v & 8) != 0) {
            map1 = null;
        }
        this(s, s1, map0, map1);
    }

    public final String component1() {
        return this.webUrl;
    }

    public final String component2() {
        return this.mobileWebUrl;
    }

    public final Map component3() {
        return this.androidExecutionParams;
    }

    public final Map component4() {
        return this.iosExecutionParams;
    }

    public final Link copy(String s, String s1, Map map0, Map map1) {
        return new Link(s, s1, map0, map1);
    }

    public static Link copy$default(Link link0, String s, String s1, Map map0, Map map1, int v, Object object0) {
        if((v & 1) != 0) {
            s = link0.webUrl;
        }
        if((v & 2) != 0) {
            s1 = link0.mobileWebUrl;
        }
        if((v & 4) != 0) {
            map0 = link0.androidExecutionParams;
        }
        if((v & 8) != 0) {
            map1 = link0.iosExecutionParams;
        }
        return link0.copy(s, s1, map0, map1);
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
        if(!(object0 instanceof Link)) {
            return false;
        }
        if(!A.areEqual(this.webUrl, ((Link)object0).webUrl)) {
            return false;
        }
        if(!A.areEqual(this.mobileWebUrl, ((Link)object0).mobileWebUrl)) {
            return false;
        }
        return A.areEqual(this.androidExecutionParams, ((Link)object0).androidExecutionParams) ? A.areEqual(this.iosExecutionParams, ((Link)object0).iosExecutionParams) : false;
    }

    public final Map getAndroidExecutionParams() {
        return this.androidExecutionParams;
    }

    public final Map getIosExecutionParams() {
        return this.iosExecutionParams;
    }

    public final String getMobileWebUrl() {
        return this.mobileWebUrl;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.webUrl == null ? 0 : this.webUrl.hashCode();
        int v2 = this.mobileWebUrl == null ? 0 : this.mobileWebUrl.hashCode();
        int v3 = this.androidExecutionParams == null ? 0 : this.androidExecutionParams.hashCode();
        Map map0 = this.iosExecutionParams;
        if(map0 != null) {
            v = map0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "Link(webUrl=" + this.webUrl + ", mobileWebUrl=" + this.mobileWebUrl + ", androidExecutionParams=" + this.androidExecutionParams + ", iosExecutionParams=" + this.iosExecutionParams + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.webUrl);
        parcel0.writeString(this.mobileWebUrl);
        Map map0 = this.androidExecutionParams;
        if(map0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(map0.size());
            for(Object object0: map0.entrySet()) {
                parcel0.writeString(((String)((Map.Entry)object0).getKey()));
                parcel0.writeString(((String)((Map.Entry)object0).getValue()));
            }
        }
        Map map1 = this.iosExecutionParams;
        if(map1 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(map1.size());
        for(Object object1: map1.entrySet()) {
            parcel0.writeString(((String)((Map.Entry)object1).getKey()));
            parcel0.writeString(((String)((Map.Entry)object1).getValue()));
        }
    }
}

