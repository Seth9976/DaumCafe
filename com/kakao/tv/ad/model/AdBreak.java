package com.kakao.tv.ad.model;

import com.kakao.tv.ad.exception.KTVAdSourceException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0017\u001A\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0019\u0010\b\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000F¨\u0006!"}, d2 = {"Lcom/kakao/tv/ad/model/AdBreak;", "", "timeOffset", "", "breakType", "breakId", "adSource", "Lcom/kakao/tv/ad/model/AdSource;", "extensions", "", "Lcom/kakao/tv/ad/model/Extension;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/ad/model/AdSource;Ljava/util/List;)V", "getAdSource", "()Lcom/kakao/tv/ad/model/AdSource;", "getBreakId", "()Ljava/lang/String;", "getBreakType", "getExtensions", "()Ljava/util/List;", "getTimeOffset", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class AdBreak {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u001C\u001A\u0004\u0018\u00010\u0004J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\nJ\u000E\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\nJ\u0006\u0010\u001D\u001A\u00020\u001EJ\u0016\u0010\u0012\u001A\u00020\u00002\u000E\u0010\u001C\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\u000E\u0010\u0019\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\nR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001A\u0010\u000F\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000ER\"\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001A\u0010\u0019\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\f\"\u0004\b\u001B\u0010\u000E¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/ad/model/AdBreak$Builder;", "", "()V", "adSource", "Lcom/kakao/tv/ad/model/AdSource;", "getAdSource", "()Lcom/kakao/tv/ad/model/AdSource;", "setAdSource", "(Lcom/kakao/tv/ad/model/AdSource;)V", "breakId", "", "getBreakId", "()Ljava/lang/String;", "setBreakId", "(Ljava/lang/String;)V", "breakType", "getBreakType", "setBreakType", "extensions", "", "Lcom/kakao/tv/ad/model/Extension;", "getExtensions", "()Ljava/util/List;", "setExtensions", "(Ljava/util/List;)V", "timeOffset", "getTimeOffset", "setTimeOffset", "value", "build", "Lcom/kakao/tv/ad/model/AdBreak;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private AdSource adSource;
        private String breakId;
        private String breakType;
        private List extensions;
        private String timeOffset;

        public Builder() {
            super();
            this.timeOffset = "";
            this.breakType = "";
            this.breakId = "";
        }

        public final Builder adSource(AdSource adSource0) {
            this.adSource = adSource0;
            return this;
        }

        public final Builder breakId(String s) {
            A.checkNotNullParameter(s, "value");
            this.breakId = s;
            return this;
        }

        public final Builder breakType(String s) {
            A.checkNotNullParameter(s, "value");
            this.breakType = s;
            return this;
        }

        public final AdBreak build() {
            AdSource adSource0 = this.adSource;
            if(adSource0 == null) {
                throw new KTVAdSourceException("adSource must be not null!!");
            }
            return new AdBreak(this.timeOffset, this.breakType, this.breakId, adSource0, this.extensions);
        }

        public final Builder extensions(List list0) {
            this.extensions = list0;
            return this;
        }

        public final AdSource getAdSource() {
            return this.adSource;
        }

        public final String getBreakId() {
            return this.breakId;
        }

        public final String getBreakType() {
            return this.breakType;
        }

        public final List getExtensions() {
            return this.extensions;
        }

        public final String getTimeOffset() {
            return this.timeOffset;
        }

        public final void setAdSource(AdSource adSource0) {
            this.adSource = adSource0;
        }

        public final void setBreakId(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.breakId = s;
        }

        public final void setBreakType(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.breakType = s;
        }

        public final void setExtensions(List list0) {
            this.extensions = list0;
        }

        public final void setTimeOffset(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.timeOffset = s;
        }

        public final Builder timeOffset(String s) {
            A.checkNotNullParameter(s, "value");
            this.timeOffset = s;
            return this;
        }
    }

    private final AdSource adSource;
    private final String breakId;
    private final String breakType;
    private final List extensions;
    private final String timeOffset;

    public AdBreak(String s, String s1, String s2, AdSource adSource0, List list0) {
        A.checkNotNullParameter(s, "timeOffset");
        A.checkNotNullParameter(s1, "breakType");
        A.checkNotNullParameter(s2, "breakId");
        super();
        this.timeOffset = s;
        this.breakType = s1;
        this.breakId = s2;
        this.adSource = adSource0;
        this.extensions = list0;
    }

    public final String component1() {
        return this.timeOffset;
    }

    public final String component2() {
        return this.breakType;
    }

    public final String component3() {
        return this.breakId;
    }

    public final AdSource component4() {
        return this.adSource;
    }

    public final List component5() {
        return this.extensions;
    }

    public final AdBreak copy(String s, String s1, String s2, AdSource adSource0, List list0) {
        A.checkNotNullParameter(s, "timeOffset");
        A.checkNotNullParameter(s1, "breakType");
        A.checkNotNullParameter(s2, "breakId");
        return new AdBreak(s, s1, s2, adSource0, list0);
    }

    public static AdBreak copy$default(AdBreak adBreak0, String s, String s1, String s2, AdSource adSource0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = adBreak0.timeOffset;
        }
        if((v & 2) != 0) {
            s1 = adBreak0.breakType;
        }
        if((v & 4) != 0) {
            s2 = adBreak0.breakId;
        }
        if((v & 8) != 0) {
            adSource0 = adBreak0.adSource;
        }
        if((v & 16) != 0) {
            list0 = adBreak0.extensions;
        }
        return adBreak0.copy(s, s1, s2, adSource0, list0);
    }

    // 去混淆评级： 中等(60)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof AdBreak && A.areEqual(this.timeOffset, ((AdBreak)object0).timeOffset) && A.areEqual(this.breakType, ((AdBreak)object0).breakType) && A.areEqual(this.breakId, ((AdBreak)object0).breakId) && A.areEqual(this.adSource, ((AdBreak)object0).adSource) && A.areEqual(this.extensions, ((AdBreak)object0).extensions);
    }

    public final AdSource getAdSource() {
        return this.adSource;
    }

    public final String getBreakId() {
        return this.breakId;
    }

    public final String getBreakType() {
        return this.breakType;
    }

    public final List getExtensions() {
        return this.extensions;
    }

    public final String getTimeOffset() {
        return this.timeOffset;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.timeOffset == null ? 0 : this.timeOffset.hashCode();
        int v2 = this.breakType == null ? 0 : this.breakType.hashCode();
        int v3 = this.breakId == null ? 0 : this.breakId.hashCode();
        int v4 = this.adSource == null ? 0 : this.adSource.hashCode();
        List list0 = this.extensions;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AdBreak(timeOffset=");
        stringBuilder0.append(this.timeOffset);
        stringBuilder0.append(", breakType=");
        stringBuilder0.append(this.breakType);
        stringBuilder0.append(", breakId=");
        stringBuilder0.append(this.breakId);
        stringBuilder0.append(", adSource=");
        stringBuilder0.append(this.adSource);
        stringBuilder0.append(", extensions=");
        return d.d(stringBuilder0, this.extensions, ")");
    }
}

