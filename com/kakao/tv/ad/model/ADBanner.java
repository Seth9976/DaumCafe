package com.kakao.tv.ad.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u0003768B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0012\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0004\u0010\bJ\u000F\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\r\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001F\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0016\u0010\u000B\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001A\u0004\b\u001A\u0010\u000B\"\u0004\b\u001B\u0010\u0018R$\u0010\u001C\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u001C\u0010\u0015\u001A\u0004\b\u001D\u0010\u000B\"\u0004\b\u001E\u0010\u0018R$\u0010\u001F\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u001F\u0010\u0015\u001A\u0004\b \u0010\u000B\"\u0004\b!\u0010\u0018R$\u0010\"\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\"\u0010\u0015\u001A\u0004\b#\u0010\u000B\"\u0004\b$\u0010\u0018R*\u0010&\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010%8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010,\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010%8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b,\u0010\'\u001A\u0004\b-\u0010)\"\u0004\b.\u0010+R\"\u00100\u001A\u00020/8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b0\u00101\u001A\u0004\b2\u00103\"\u0004\b4\u00105\u00A8\u00069"}, d2 = {"Lcom/kakao/tv/ad/model/ADBanner;", "Landroid/os/Parcelable;", "Lcom/kakao/tv/ad/model/ADBanner$Builder;", "builder", "<init>", "(Lcom/kakao/tv/ad/model/ADBanner$Builder;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "toString", "()Ljava/lang/String;", "", "describeContents", "()I", "dest", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "title", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "bannerUrl", "getBannerUrl", "setBannerUrl", "clickThroughUrl", "getClickThroughUrl", "setClickThroughUrl", "duration", "getDuration", "setDuration", "displayPer", "getDisplayPer", "setDisplayPer", "", "impressionTrackingUrls", "Ljava/util/List;", "getImpressionTrackingUrls", "()Ljava/util/List;", "setImpressionTrackingUrls", "(Ljava/util/List;)V", "clickTrackingUrls", "getClickTrackingUrls", "setClickTrackingUrls", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "type", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "getType", "()Lcom/kakao/tv/ad/model/ADBanner$Type;", "setType", "(Lcom/kakao/tv/ad/model/ADBanner$Type;)V", "Companion", "Builder", "Type", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class ADBanner implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010$\u001A\u0004\u0018\u00010\u0004J\u0006\u0010%\u001A\u00020&J\u0010\u0010\t\u001A\u00020\u00002\b\u0010$\u001A\u0004\u0018\u00010\u0004J\u0016\u0010\f\u001A\u00020\u00002\u000E\u0010$\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rJ\u0010\u0010\u0012\u001A\u00020\u00002\b\u0010$\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\u0015\u001A\u00020\u00002\b\u0010$\u001A\u0004\u0018\u00010\u0004J\u0016\u0010\u0018\u001A\u00020\u00002\u000E\u0010$\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rJ\u0010\u0010\u001B\u001A\u00020\u00002\b\u0010$\u001A\u0004\u0018\u00010\u0004J\u000E\u0010\u001E\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\u001FR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\bR\"\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u001C\u0010\u0012\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001C\u0010\u0015\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\"\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u000F\"\u0004\b\u001A\u0010\u0011R\u001C\u0010\u001B\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u0006\"\u0004\b\u001D\u0010\bR\u001A\u0010\u001E\u001A\u00020\u001FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006\'"}, d2 = {"Lcom/kakao/tv/ad/model/ADBanner$Builder;", "", "()V", "bannerUrl", "", "getBannerUrl", "()Ljava/lang/String;", "setBannerUrl", "(Ljava/lang/String;)V", "clickThroughUrl", "getClickThroughUrl", "setClickThroughUrl", "clickTrackingUrls", "", "getClickTrackingUrls", "()Ljava/util/List;", "setClickTrackingUrls", "(Ljava/util/List;)V", "displayPer", "getDisplayPer", "setDisplayPer", "duration", "getDuration", "setDuration", "impressionTrackingUrls", "getImpressionTrackingUrls", "setImpressionTrackingUrls", "title", "getTitle", "setTitle", "type", "Lcom/kakao/tv/ad/model/ADBanner$Type;", "getType", "()Lcom/kakao/tv/ad/model/ADBanner$Type;", "setType", "(Lcom/kakao/tv/ad/model/ADBanner$Type;)V", "value", "build", "Lcom/kakao/tv/ad/model/ADBanner;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String bannerUrl;
        private String clickThroughUrl;
        private List clickTrackingUrls;
        private String displayPer;
        private String duration;
        private List impressionTrackingUrls;
        private String title;
        private Type type;

        public Builder() {
            super();
            this.type = Type.OTHER_BANNER;
        }

        public final Builder bannerUrl(String s) {
            this.bannerUrl = s;
            return this;
        }

        public final ADBanner build() {
            return new ADBanner(this);
        }

        public final Builder clickThroughUrl(String s) {
            this.clickThroughUrl = s;
            return this;
        }

        public final Builder clickTrackingUrls(List list0) {
            this.clickTrackingUrls = list0;
            return this;
        }

        public final Builder displayPer(String s) {
            this.displayPer = s;
            return this;
        }

        public final Builder duration(String s) {
            this.duration = s;
            return this;
        }

        public final String getBannerUrl() {
            return this.bannerUrl;
        }

        public final String getClickThroughUrl() {
            return this.clickThroughUrl;
        }

        public final List getClickTrackingUrls() {
            return this.clickTrackingUrls;
        }

        public final String getDisplayPer() {
            return this.displayPer;
        }

        public final String getDuration() {
            return this.duration;
        }

        public final List getImpressionTrackingUrls() {
            return this.impressionTrackingUrls;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Type getType() {
            return this.type;
        }

        public final Builder impressionTrackingUrls(List list0) {
            this.impressionTrackingUrls = list0;
            return this;
        }

        public final void setBannerUrl(String s) {
            this.bannerUrl = s;
        }

        public final void setClickThroughUrl(String s) {
            this.clickThroughUrl = s;
        }

        public final void setClickTrackingUrls(List list0) {
            this.clickTrackingUrls = list0;
        }

        public final void setDisplayPer(String s) {
            this.displayPer = s;
        }

        public final void setDuration(String s) {
            this.duration = s;
        }

        public final void setImpressionTrackingUrls(List list0) {
            this.impressionTrackingUrls = list0;
        }

        public final void setTitle(String s) {
            this.title = s;
        }

        public final void setType(Type aDBanner$Type0) {
            A.checkNotNullParameter(aDBanner$Type0, "<set-?>");
            this.type = aDBanner$Type0;
        }

        public final Builder title(String s) {
            this.title = s;
            return this;
        }

        public final Builder type(Type aDBanner$Type0) {
            A.checkNotNullParameter(aDBanner$Type0, "value");
            this.type = aDBanner$Type0;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001A\u00020\u0007H\u0007R\u0016\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/tv/ad/model/ADBanner$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/ad/model/ADBanner;", "builder", "Lcom/kakao/tv/ad/model/ADBanner$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/ad/model/ADBanner$Type;", "", "(Ljava/lang/String;I)V", "TEXT_BANNER", "MID_TEXT_BANNER", "REMIND_BANNER", "OTHER_BANNER", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type MID_TEXT_BANNER;
        public static final enum Type OTHER_BANNER;
        public static final enum Type REMIND_BANNER;
        public static final enum Type TEXT_BANNER;

        static {
            Type.TEXT_BANNER = new Type("TEXT_BANNER", 0);
            Type.MID_TEXT_BANNER = new Type("MID_TEXT_BANNER", 1);
            Type.REMIND_BANNER = new Type("REMIND_BANNER", 2);
            Type.OTHER_BANNER = new Type("OTHER_BANNER", 3);
            Type.$VALUES = new Type[]{Type.TEXT_BANNER, Type.MID_TEXT_BANNER, Type.REMIND_BANNER, Type.OTHER_BANNER};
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
    public static final Companion Companion;
    private String bannerUrl;
    private String clickThroughUrl;
    private List clickTrackingUrls;
    private String displayPer;
    private String duration;
    private List impressionTrackingUrls;
    private String title;
    private Type type;

    static {
        ADBanner.Companion = new Companion(null);
        ADBanner.CREATOR = new ADBanner.Companion.CREATOR.1();
    }

    private ADBanner(Parcel parcel0) {
        super();
        this.type = Type.OTHER_BANNER;
        this.title = parcel0.readString();
        this.bannerUrl = parcel0.readString();
        this.clickThroughUrl = parcel0.readString();
        this.duration = parcel0.readString();
        this.displayPer = parcel0.readString();
        this.impressionTrackingUrls = parcel0.createStringArrayList();
        this.clickTrackingUrls = parcel0.createStringArrayList();
        Type[] arr_aDBanner$Type = Type.values();
        this.type = arr_aDBanner$Type[parcel0.readInt()];
    }

    public ADBanner(Parcel parcel0, s s0) {
        this(parcel0);
    }

    public ADBanner(Builder aDBanner$Builder0) {
        A.checkNotNullParameter(aDBanner$Builder0, "builder");
        super();
        this.type = Type.OTHER_BANNER;
        this.title = aDBanner$Builder0.getTitle();
        this.bannerUrl = aDBanner$Builder0.getBannerUrl();
        this.clickThroughUrl = aDBanner$Builder0.getClickThroughUrl();
        this.duration = aDBanner$Builder0.getDuration();
        this.displayPer = aDBanner$Builder0.getDisplayPer();
        this.impressionTrackingUrls = aDBanner$Builder0.getImpressionTrackingUrls();
        this.clickTrackingUrls = aDBanner$Builder0.getClickTrackingUrls();
        this.type = aDBanner$Builder0.getType();
    }

    public static final Builder builder() {
        return ADBanner.Companion.builder();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public final String getClickThroughUrl() {
        return this.clickThroughUrl;
    }

    public final List getClickTrackingUrls() {
        return this.clickTrackingUrls;
    }

    public final String getDisplayPer() {
        return this.displayPer;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final List getImpressionTrackingUrls() {
        return this.impressionTrackingUrls;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Type getType() {
        return this.type;
    }

    public final void setBannerUrl(String s) {
        this.bannerUrl = s;
    }

    public final void setClickThroughUrl(String s) {
        this.clickThroughUrl = s;
    }

    public final void setClickTrackingUrls(List list0) {
        this.clickTrackingUrls = list0;
    }

    public final void setDisplayPer(String s) {
        this.displayPer = s;
    }

    public final void setDuration(String s) {
        this.duration = s;
    }

    public final void setImpressionTrackingUrls(List list0) {
        this.impressionTrackingUrls = list0;
    }

    public final void setTitle(String s) {
        this.title = s;
    }

    public final void setType(Type aDBanner$Type0) {
        A.checkNotNullParameter(aDBanner$Type0, "<set-?>");
        this.type = aDBanner$Type0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ADBanner [title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", bannerUrl=");
        stringBuilder0.append(this.bannerUrl);
        stringBuilder0.append(", clickThroughUrl=");
        stringBuilder0.append(this.clickThroughUrl);
        stringBuilder0.append(", duration=");
        stringBuilder0.append(this.duration);
        stringBuilder0.append(", displayPer=");
        return j0.q(stringBuilder0, this.displayPer, ']');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.title);
        parcel0.writeString(this.bannerUrl);
        parcel0.writeString(this.clickThroughUrl);
        parcel0.writeString(this.duration);
        parcel0.writeString(this.displayPer);
        parcel0.writeStringList(this.impressionTrackingUrls);
        parcel0.writeStringList(this.clickTrackingUrls);
        parcel0.writeInt(this.type.ordinal());
    }
}

