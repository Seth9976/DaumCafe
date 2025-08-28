package com.kakao.tv.ad.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b(\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016By\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0002\u0010\u0013J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u000FH\u00C6\u0003J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010\'\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\u000B\u0010(\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\u000B\u0010+\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\u000B\u0010,\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\t\u0010-\u001A\u00020\u0003H\u00C6\u0003J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010/\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\u000B\u00100\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\u0097\u0001\u00101\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u00032\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\bH\u00C6\u0001J\u0013\u00102\u001A\u00020\u00052\b\u00103\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u00104\u001A\u00020\u0003H\u00D6\u0001J\t\u00105\u001A\u00020\bH\u00D6\u0001R\u0013\u0010\t\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0015R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0018R\u0013\u0010\f\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0015R\u0013\u0010\u0012\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0015R\u0013\u0010\r\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010 R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0018\u00A8\u00067"}, d2 = {"Lcom/kakao/tv/ad/model/KTVAdControllerViewData;", "", "adStep", "", "isVisibleAdMoreButton", "", "hasTextBanner", "adSourceText", "", "adBannerText", "adPodSize", "adSequence", "adStrSequence", "advertiserInfo", "skipOfDuration", "", "skipOffsetSec", "adClickThroughUrl", "adTextBannerClickThroughUrl", "(IZZLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "getAdBannerText", "()Ljava/lang/String;", "getAdClickThroughUrl", "getAdPodSize", "()I", "getAdSequence", "getAdSourceText", "getAdStep", "getAdStrSequence", "getAdTextBannerClickThroughUrl", "getAdvertiserInfo", "getHasTextBanner", "()Z", "getSkipOfDuration", "()J", "getSkipOffsetSec", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdControllerViewData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/ad/model/KTVAdControllerViewData$Companion;", "", "()V", "STEP_MID", "", "STEP_POST", "STEP_PRE", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    public static final int STEP_MID = 1;
    public static final int STEP_POST = 2;
    public static final int STEP_PRE;
    private final String adBannerText;
    private final String adClickThroughUrl;
    private final int adPodSize;
    private final int adSequence;
    private final String adSourceText;
    private final int adStep;
    private final String adStrSequence;
    private final String adTextBannerClickThroughUrl;
    private final String advertiserInfo;
    private final boolean hasTextBanner;
    private final boolean isVisibleAdMoreButton;
    private final long skipOfDuration;
    private final int skipOffsetSec;

    static {
        KTVAdControllerViewData.Companion = new Companion(null);
    }

    public KTVAdControllerViewData(int v, boolean z, boolean z1, String s, String s1, int v1, int v2, String s2, String s3, long v3, int v4, String s4, String s5) {
        super();
        this.adStep = v;
        this.isVisibleAdMoreButton = z;
        this.hasTextBanner = z1;
        this.adSourceText = s;
        this.adBannerText = s1;
        this.adPodSize = v1;
        this.adSequence = v2;
        this.adStrSequence = s2;
        this.advertiserInfo = s3;
        this.skipOfDuration = v3;
        this.skipOffsetSec = v4;
        this.adClickThroughUrl = s4;
        this.adTextBannerClickThroughUrl = s5;
    }

    public final int component1() {
        return this.adStep;
    }

    public final long component10() {
        return this.skipOfDuration;
    }

    public final int component11() {
        return this.skipOffsetSec;
    }

    public final String component12() {
        return this.adClickThroughUrl;
    }

    public final String component13() {
        return this.adTextBannerClickThroughUrl;
    }

    public final boolean component2() {
        return this.isVisibleAdMoreButton;
    }

    public final boolean component3() {
        return this.hasTextBanner;
    }

    public final String component4() {
        return this.adSourceText;
    }

    public final String component5() {
        return this.adBannerText;
    }

    public final int component6() {
        return this.adPodSize;
    }

    public final int component7() {
        return this.adSequence;
    }

    public final String component8() {
        return this.adStrSequence;
    }

    public final String component9() {
        return this.advertiserInfo;
    }

    public final KTVAdControllerViewData copy(int v, boolean z, boolean z1, String s, String s1, int v1, int v2, String s2, String s3, long v3, int v4, String s4, String s5) {
        return new KTVAdControllerViewData(v, z, z1, s, s1, v1, v2, s2, s3, v3, v4, s4, s5);
    }

    public static KTVAdControllerViewData copy$default(KTVAdControllerViewData kTVAdControllerViewData0, int v, boolean z, boolean z1, String s, String s1, int v1, int v2, String s2, String s3, long v3, int v4, String s4, String s5, int v5, Object object0) {
        int v6 = (v5 & 1) == 0 ? v : kTVAdControllerViewData0.adStep;
        boolean z2 = (v5 & 2) == 0 ? z : kTVAdControllerViewData0.isVisibleAdMoreButton;
        boolean z3 = (v5 & 4) == 0 ? z1 : kTVAdControllerViewData0.hasTextBanner;
        String s6 = (v5 & 8) == 0 ? s : kTVAdControllerViewData0.adSourceText;
        String s7 = (v5 & 16) == 0 ? s1 : kTVAdControllerViewData0.adBannerText;
        int v7 = (v5 & 0x20) == 0 ? v1 : kTVAdControllerViewData0.adPodSize;
        int v8 = (v5 & 0x40) == 0 ? v2 : kTVAdControllerViewData0.adSequence;
        String s8 = (v5 & 0x80) == 0 ? s2 : kTVAdControllerViewData0.adStrSequence;
        String s9 = (v5 & 0x100) == 0 ? s3 : kTVAdControllerViewData0.advertiserInfo;
        long v9 = (v5 & 0x200) == 0 ? v3 : kTVAdControllerViewData0.skipOfDuration;
        int v10 = (v5 & 0x400) == 0 ? v4 : kTVAdControllerViewData0.skipOffsetSec;
        String s10 = (v5 & 0x800) == 0 ? s4 : kTVAdControllerViewData0.adClickThroughUrl;
        return (v5 & 0x1000) == 0 ? kTVAdControllerViewData0.copy(v6, z2, z3, s6, s7, v7, v8, s8, s9, v9, v10, s10, s5) : kTVAdControllerViewData0.copy(v6, z2, z3, s6, s7, v7, v8, s8, s9, v9, v10, s10, kTVAdControllerViewData0.adTextBannerClickThroughUrl);
    }

    // 去混淆评级： 中等(70)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KTVAdControllerViewData && this.adStep == ((KTVAdControllerViewData)object0).adStep && this.isVisibleAdMoreButton == ((KTVAdControllerViewData)object0).isVisibleAdMoreButton && this.hasTextBanner == ((KTVAdControllerViewData)object0).hasTextBanner && A.areEqual(this.adSourceText, ((KTVAdControllerViewData)object0).adSourceText) && A.areEqual(this.adBannerText, ((KTVAdControllerViewData)object0).adBannerText) && this.adPodSize == ((KTVAdControllerViewData)object0).adPodSize && this.adSequence == ((KTVAdControllerViewData)object0).adSequence && A.areEqual(this.adStrSequence, ((KTVAdControllerViewData)object0).adStrSequence) && A.areEqual(this.advertiserInfo, ((KTVAdControllerViewData)object0).advertiserInfo) && this.skipOfDuration == ((KTVAdControllerViewData)object0).skipOfDuration && this.skipOffsetSec == ((KTVAdControllerViewData)object0).skipOffsetSec && A.areEqual(this.adClickThroughUrl, ((KTVAdControllerViewData)object0).adClickThroughUrl) && A.areEqual(this.adTextBannerClickThroughUrl, ((KTVAdControllerViewData)object0).adTextBannerClickThroughUrl);
    }

    public final String getAdBannerText() {
        return this.adBannerText;
    }

    public final String getAdClickThroughUrl() {
        return this.adClickThroughUrl;
    }

    public final int getAdPodSize() {
        return this.adPodSize;
    }

    public final int getAdSequence() {
        return this.adSequence;
    }

    public final String getAdSourceText() {
        return this.adSourceText;
    }

    public final int getAdStep() {
        return this.adStep;
    }

    public final String getAdStrSequence() {
        return this.adStrSequence;
    }

    public final String getAdTextBannerClickThroughUrl() {
        return this.adTextBannerClickThroughUrl;
    }

    public final String getAdvertiserInfo() {
        return this.advertiserInfo;
    }

    public final boolean getHasTextBanner() {
        return this.hasTextBanner;
    }

    public final long getSkipOfDuration() {
        return this.skipOfDuration;
    }

    public final int getSkipOffsetSec() {
        return this.skipOffsetSec;
    }

    @Override
    public int hashCode() {
        int v = this.adStep;
        int v1 = this.isVisibleAdMoreButton;
        int v2 = 1;
        if(v1) {
            v1 = 1;
        }
        if(!this.hasTextBanner) {
            v2 = false;
        }
        int v3 = 0;
        int v4 = j0.c(this.skipOffsetSec, a.c(((j0.c(this.adSequence, j0.c(this.adPodSize, ((((v * 0x1F + v1) * 0x1F + v2) * 0x1F + (this.adSourceText == null ? 0 : this.adSourceText.hashCode())) * 0x1F + (this.adBannerText == null ? 0 : this.adBannerText.hashCode())) * 0x1F, 0x1F), 0x1F) + (this.adStrSequence == null ? 0 : this.adStrSequence.hashCode())) * 0x1F + (this.advertiserInfo == null ? 0 : this.advertiserInfo.hashCode())) * 0x1F, 0x1F, this.skipOfDuration), 0x1F);
        int v5 = this.adClickThroughUrl == null ? 0 : this.adClickThroughUrl.hashCode();
        String s = this.adTextBannerClickThroughUrl;
        if(s != null) {
            v3 = s.hashCode();
        }
        return (v4 + v5) * 0x1F + v3;
    }

    public final boolean isVisibleAdMoreButton() {
        return this.isVisibleAdMoreButton;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KTVAdControllerViewData(adStep=");
        stringBuilder0.append(this.adStep);
        stringBuilder0.append(", isVisibleAdMoreButton=");
        stringBuilder0.append(this.isVisibleAdMoreButton);
        stringBuilder0.append(", hasTextBanner=");
        stringBuilder0.append(this.hasTextBanner);
        stringBuilder0.append(", adSourceText=");
        stringBuilder0.append(this.adSourceText);
        stringBuilder0.append(", adBannerText=");
        stringBuilder0.append(this.adBannerText);
        stringBuilder0.append(", adPodSize=");
        stringBuilder0.append(this.adPodSize);
        stringBuilder0.append(", adSequence=");
        stringBuilder0.append(this.adSequence);
        stringBuilder0.append(", adStrSequence=");
        stringBuilder0.append(this.adStrSequence);
        stringBuilder0.append(", advertiserInfo=");
        stringBuilder0.append(this.advertiserInfo);
        stringBuilder0.append(", skipOfDuration=");
        stringBuilder0.append(this.skipOfDuration);
        stringBuilder0.append(", skipOffsetSec=");
        stringBuilder0.append(this.skipOffsetSec);
        stringBuilder0.append(", adClickThroughUrl=");
        stringBuilder0.append(this.adClickThroughUrl);
        stringBuilder0.append(", adTextBannerClickThroughUrl=");
        return j0.r(stringBuilder0, this.adTextBannerClickThroughUrl, ")");
    }
}

