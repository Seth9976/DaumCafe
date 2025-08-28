package com.kakao.tv.common.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001A\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000F\u001A\u00020\u000E2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\bHÖ\u0001¢\u0006\u0004\b\u000F\u0010\u0010R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001A\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/common/model/KakaoLinkMeta;", "Landroid/os/Parcelable;", "", "templateId", "", "templateArgs", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTemplateId", "()Ljava/lang/String;", "Ljava/util/Map;", "getTemplateArgs", "()Ljava/util/Map;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoLinkMeta implements Parcelable {
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final KakaoLinkMeta createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "in");
            String s = parcel0.readString();
            int v = parcel0.readInt();
            LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
            while(v != 0) {
                linkedHashMap0.put(parcel0.readString(), parcel0.readString());
                --v;
            }
            return new KakaoLinkMeta(s, linkedHashMap0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final KakaoLinkMeta[] newArray(int v) {
            return new KakaoLinkMeta[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Map templateArgs;
    private final String templateId;

    static {
        KakaoLinkMeta.CREATOR = new Creator();
    }

    public KakaoLinkMeta(String s, Map map0) {
        A.checkNotNullParameter(s, "templateId");
        A.checkNotNullParameter(map0, "templateArgs");
        super();
        this.templateId = s;
        this.templateArgs = map0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Map getTemplateArgs() {
        return this.templateArgs;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.templateId);
        parcel0.writeInt(this.templateArgs.size());
        for(Object object0: this.templateArgs.entrySet()) {
            parcel0.writeString(((String)((Map.Entry)object0).getKey()));
            parcel0.writeString(((String)((Map.Entry)object0).getValue()));
        }
    }
}

