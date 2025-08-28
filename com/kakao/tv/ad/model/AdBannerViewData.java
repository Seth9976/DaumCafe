package com.kakao.tv.ad.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0007\u0010\u000BJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\fH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J.\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001A\u0010\u0016J\u0010\u0010\u001B\u001A\u00020\fHÖ\u0001¢\u0006\u0004\b\u001B\u0010\u0012J\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CHÖ\u0003¢\u0006\u0004\b\u001F\u0010 R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001A\u0004\b\"\u0010\u0014R\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001A\u0004\b$\u0010\u0016R\u0017\u0010\u0006\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001A\u0004\b%\u0010\u0016¨\u0006\'"}, d2 = {"Lcom/kakao/tv/ad/model/AdBannerViewData;", "Landroid/os/Parcelable;", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "type", "", "title", "imageUrl", "<init>", "(Lcom/kakao/tv/ad/model/ADBanner$Type;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/kakao/tv/ad/model/ADBanner$Type;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/kakao/tv/ad/model/ADBanner$Type;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/tv/ad/model/AdBannerViewData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "getType", "Ljava/lang/String;", "getTitle", "getImageUrl", "CREATOR", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class AdBannerViewData implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/ad/model/AdBannerViewData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/ad/model/AdBannerViewData;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/ad/model/AdBannerViewData;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public AdBannerViewData createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new AdBannerViewData(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public AdBannerViewData[] newArray(int v) {
            return new AdBannerViewData[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final String imageUrl;
    private final String title;
    private final Type type;

    static {
        AdBannerViewData.CREATOR = new CREATOR(null);
    }

    public AdBannerViewData(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        Type[] arr_aDBanner$Type = Type.values();
        Type aDBanner$Type0 = arr_aDBanner$Type[parcel0.readInt()];
        String s = parcel0.readString();
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = parcel0.readString();
        if(s2 != null) {
            s1 = s2;
        }
        this(aDBanner$Type0, s, s1);
    }

    public AdBannerViewData(Type aDBanner$Type0, String s, String s1) {
        A.checkNotNullParameter(aDBanner$Type0, "type");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "imageUrl");
        super();
        this.type = aDBanner$Type0;
        this.title = s;
        this.imageUrl = s1;
    }

    public final Type component1() {
        return this.type;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final AdBannerViewData copy(Type aDBanner$Type0, String s, String s1) {
        A.checkNotNullParameter(aDBanner$Type0, "type");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "imageUrl");
        return new AdBannerViewData(aDBanner$Type0, s, s1);
    }

    public static AdBannerViewData copy$default(AdBannerViewData adBannerViewData0, Type aDBanner$Type0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            aDBanner$Type0 = adBannerViewData0.type;
        }
        if((v & 2) != 0) {
            s = adBannerViewData0.title;
        }
        if((v & 4) != 0) {
            s1 = adBannerViewData0.imageUrl;
        }
        return adBannerViewData0.copy(aDBanner$Type0, s, s1);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof AdBannerViewData && A.areEqual(this.type, ((AdBannerViewData)object0).type) && A.areEqual(this.title, ((AdBannerViewData)object0).title) && A.areEqual(this.imageUrl, ((AdBannerViewData)object0).imageUrl);
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Type getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.type == null ? 0 : this.type.hashCode();
        int v2 = this.title == null ? 0 : this.title.hashCode();
        String s = this.imageUrl;
        if(s != null) {
            v = s.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AdBannerViewData(type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", imageUrl=");
        return j0.r(stringBuilder0, this.imageUrl, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeInt(this.type.ordinal());
        parcel0.writeString(this.title);
        parcel0.writeString(this.imageUrl);
    }
}

