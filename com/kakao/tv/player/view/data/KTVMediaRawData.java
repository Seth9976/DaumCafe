package com.kakao.tv.player.view.data;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.gson.i;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.common.model.katz.KatzPvt;
import com.kakao.tv.common.model.katz.VideoMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u001C\n\u0002\u0010\b\n\u0002\b\u001F\b\u0080\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001A\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0012\u0010\u001E\u001A\u0004\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0012\u0010 \u001A\u0004\u0018\u00010\u000BH\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b$\u0010#J\u0012\u0010%\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003\u00A2\u0006\u0004\b%\u0010&J\u0012\u0010\'\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010&J\u0012\u0010(\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003\u00A2\u0006\u0004\b(\u0010&J\u0012\u0010)\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010&J\u0098\u0001\u0010*\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u0010H\u00C6\u0001\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020\u0010H\u00D6\u0001\u00A2\u0006\u0004\b,\u0010&J\u0010\u0010.\u001A\u00020-H\u00D6\u0001\u00A2\u0006\u0004\b.\u0010/J\u001A\u00101\u001A\u00020\r2\b\u00100\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u00103\u001A\u0004\b4\u0010\u0018R\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u00103\u001A\u0004\b5\u0010\u0018R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00106\u001A\u0004\b7\u0010\u001BR\"\u0010\b\u001A\u00020\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\b\u00108\u001A\u0004\b9\u0010\u001D\"\u0004\b:\u0010;R\u0019\u0010\n\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010<\u001A\u0004\b=\u0010\u001FR\u0019\u0010\f\u001A\u0004\u0018\u00010\u000B8\u0006\u00A2\u0006\f\n\u0004\b\f\u0010>\u001A\u0004\b?\u0010!R\u0017\u0010\u000E\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010@\u001A\u0004\bA\u0010#R\u0017\u0010\u000F\u001A\u00020\r8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010@\u001A\u0004\bB\u0010#R\u0019\u0010\u0011\u001A\u0004\u0018\u00010\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010C\u001A\u0004\bD\u0010&R\u0019\u0010\u0012\u001A\u0004\u0018\u00010\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010C\u001A\u0004\bE\u0010&R\u0019\u0010\u0013\u001A\u0004\u0018\u00010\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0013\u0010C\u001A\u0004\bF\u0010&R\u0019\u0010\u0014\u001A\u0004\u0018\u00010\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010C\u001A\u0004\bG\u0010&R\u0011\u0010I\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\bH\u0010#R\u0011\u0010K\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\bJ\u0010#\u00A8\u0006L"}, d2 = {"Lcom/kakao/tv/player/view/data/KTVMediaRawData;", "", "Lcom/kakao/tv/common/model/katz/VideoMeta;", "videoMeta", "dashMeta", "Lcom/kakao/tv/common/model/VideoProfile;", "videoProfile", "", "resumeOffset", "Lcom/kakao/tv/common/model/katz/KatzPvt;", "pvt", "Lcom/google/gson/i;", "vmapReq", "", "skipOnErrorOfAdApi", "skipOnErrorOfAdContents", "", "seekUrl", "introUrl", "purchase", "guideMessage", "<init>", "(Lcom/kakao/tv/common/model/katz/VideoMeta;Lcom/kakao/tv/common/model/katz/VideoMeta;Lcom/kakao/tv/common/model/VideoProfile;JLcom/kakao/tv/common/model/katz/KatzPvt;Lcom/google/gson/i;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/kakao/tv/common/model/katz/VideoMeta;", "component2", "component3", "()Lcom/kakao/tv/common/model/VideoProfile;", "component4", "()J", "component5", "()Lcom/kakao/tv/common/model/katz/KatzPvt;", "component6", "()Lcom/google/gson/i;", "component7", "()Z", "component8", "component9", "()Ljava/lang/String;", "component10", "component11", "component12", "copy", "(Lcom/kakao/tv/common/model/katz/VideoMeta;Lcom/kakao/tv/common/model/katz/VideoMeta;Lcom/kakao/tv/common/model/VideoProfile;JLcom/kakao/tv/common/model/katz/KatzPvt;Lcom/google/gson/i;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/tv/player/view/data/KTVMediaRawData;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/tv/common/model/katz/VideoMeta;", "getVideoMeta", "getDashMeta", "Lcom/kakao/tv/common/model/VideoProfile;", "getVideoProfile", "J", "getResumeOffset", "setResumeOffset", "(J)V", "Lcom/kakao/tv/common/model/katz/KatzPvt;", "getPvt", "Lcom/google/gson/i;", "getVmapReq", "Z", "getSkipOnErrorOfAdApi", "getSkipOnErrorOfAdContents", "Ljava/lang/String;", "getSeekUrl", "getIntroUrl", "getPurchase", "getGuideMessage", "getHasPurchase", "hasPurchase", "getHasIntro", "hasIntro", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVMediaRawData {
    private final VideoMeta dashMeta;
    private final String guideMessage;
    private final String introUrl;
    private final String purchase;
    private final KatzPvt pvt;
    private long resumeOffset;
    private final String seekUrl;
    private final boolean skipOnErrorOfAdApi;
    private final boolean skipOnErrorOfAdContents;
    private final VideoMeta videoMeta;
    private final VideoProfile videoProfile;
    private final i vmapReq;

    public KTVMediaRawData(VideoMeta videoMeta0, VideoMeta videoMeta1, VideoProfile videoProfile0, long v, KatzPvt katzPvt0, i i0, boolean z, boolean z1, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(videoMeta0, "videoMeta");
        super();
        this.videoMeta = videoMeta0;
        this.dashMeta = videoMeta1;
        this.videoProfile = videoProfile0;
        this.resumeOffset = v;
        this.pvt = katzPvt0;
        this.vmapReq = i0;
        this.skipOnErrorOfAdApi = z;
        this.skipOnErrorOfAdContents = z1;
        this.seekUrl = s;
        this.introUrl = s1;
        this.purchase = s2;
        this.guideMessage = s3;
    }

    public final VideoMeta component1() {
        return this.videoMeta;
    }

    public final String component10() {
        return this.introUrl;
    }

    public final String component11() {
        return this.purchase;
    }

    public final String component12() {
        return this.guideMessage;
    }

    public final VideoMeta component2() {
        return this.dashMeta;
    }

    public final VideoProfile component3() {
        return this.videoProfile;
    }

    public final long component4() {
        return this.resumeOffset;
    }

    public final KatzPvt component5() {
        return this.pvt;
    }

    public final i component6() {
        return this.vmapReq;
    }

    public final boolean component7() {
        return this.skipOnErrorOfAdApi;
    }

    public final boolean component8() {
        return this.skipOnErrorOfAdContents;
    }

    public final String component9() {
        return this.seekUrl;
    }

    public final KTVMediaRawData copy(VideoMeta videoMeta0, VideoMeta videoMeta1, VideoProfile videoProfile0, long v, KatzPvt katzPvt0, i i0, boolean z, boolean z1, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(videoMeta0, "videoMeta");
        return new KTVMediaRawData(videoMeta0, videoMeta1, videoProfile0, v, katzPvt0, i0, z, z1, s, s1, s2, s3);
    }

    public static KTVMediaRawData copy$default(KTVMediaRawData kTVMediaRawData0, VideoMeta videoMeta0, VideoMeta videoMeta1, VideoProfile videoProfile0, long v, KatzPvt katzPvt0, i i0, boolean z, boolean z1, String s, String s1, String s2, String s3, int v1, Object object0) {
        VideoMeta videoMeta2 = (v1 & 1) == 0 ? videoMeta0 : kTVMediaRawData0.videoMeta;
        VideoMeta videoMeta3 = (v1 & 2) == 0 ? videoMeta1 : kTVMediaRawData0.dashMeta;
        VideoProfile videoProfile1 = (v1 & 4) == 0 ? videoProfile0 : kTVMediaRawData0.videoProfile;
        long v2 = (v1 & 8) == 0 ? v : kTVMediaRawData0.resumeOffset;
        KatzPvt katzPvt1 = (v1 & 16) == 0 ? katzPvt0 : kTVMediaRawData0.pvt;
        i i1 = (v1 & 0x20) == 0 ? i0 : kTVMediaRawData0.vmapReq;
        boolean z2 = (v1 & 0x40) == 0 ? z : kTVMediaRawData0.skipOnErrorOfAdApi;
        boolean z3 = (v1 & 0x80) == 0 ? z1 : kTVMediaRawData0.skipOnErrorOfAdContents;
        String s4 = (v1 & 0x100) == 0 ? s : kTVMediaRawData0.seekUrl;
        String s5 = (v1 & 0x200) == 0 ? s1 : kTVMediaRawData0.introUrl;
        String s6 = (v1 & 0x400) == 0 ? s2 : kTVMediaRawData0.purchase;
        return (v1 & 0x800) == 0 ? kTVMediaRawData0.copy(videoMeta2, videoMeta3, videoProfile1, v2, katzPvt1, i1, z2, z3, s4, s5, s6, s3) : kTVMediaRawData0.copy(videoMeta2, videoMeta3, videoProfile1, v2, katzPvt1, i1, z2, z3, s4, s5, s6, kTVMediaRawData0.guideMessage);
    }

    // 去混淆评级： 中等(100)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KTVMediaRawData && A.areEqual(this.videoMeta, ((KTVMediaRawData)object0).videoMeta) && A.areEqual(this.dashMeta, ((KTVMediaRawData)object0).dashMeta) && A.areEqual(this.videoProfile, ((KTVMediaRawData)object0).videoProfile) && this.resumeOffset == ((KTVMediaRawData)object0).resumeOffset && A.areEqual(this.pvt, ((KTVMediaRawData)object0).pvt) && A.areEqual(this.vmapReq, ((KTVMediaRawData)object0).vmapReq) && this.skipOnErrorOfAdApi == ((KTVMediaRawData)object0).skipOnErrorOfAdApi && this.skipOnErrorOfAdContents == ((KTVMediaRawData)object0).skipOnErrorOfAdContents && A.areEqual(this.seekUrl, ((KTVMediaRawData)object0).seekUrl) && A.areEqual(this.introUrl, ((KTVMediaRawData)object0).introUrl) && A.areEqual(this.purchase, ((KTVMediaRawData)object0).purchase) && A.areEqual(this.guideMessage, ((KTVMediaRawData)object0).guideMessage);
    }

    public final VideoMeta getDashMeta() {
        return this.dashMeta;
    }

    public final String getGuideMessage() {
        return this.guideMessage;
    }

    public final boolean getHasIntro() {
        return this.introUrl == null || T.isBlank(this.introUrl) ? 0 : 1;
    }

    public final boolean getHasPurchase() {
        return this.purchase == null || T.isBlank(this.purchase) ? 0 : 1;
    }

    public final String getIntroUrl() {
        return this.introUrl;
    }

    public final String getPurchase() {
        return this.purchase;
    }

    public final KatzPvt getPvt() {
        return this.pvt;
    }

    public final long getResumeOffset() {
        return this.resumeOffset;
    }

    public final String getSeekUrl() {
        return this.seekUrl;
    }

    public final boolean getSkipOnErrorOfAdApi() {
        return this.skipOnErrorOfAdApi;
    }

    public final boolean getSkipOnErrorOfAdContents() {
        return this.skipOnErrorOfAdContents;
    }

    public final VideoMeta getVideoMeta() {
        return this.videoMeta;
    }

    public final VideoProfile getVideoProfile() {
        return this.videoProfile;
    }

    public final i getVmapReq() {
        return this.vmapReq;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = a.c((((this.videoMeta == null ? 0 : this.videoMeta.hashCode()) * 0x1F + (this.dashMeta == null ? 0 : this.dashMeta.hashCode())) * 0x1F + (this.videoProfile == null ? 0 : this.videoProfile.hashCode())) * 0x1F, 0x1F, this.resumeOffset);
        int v2 = this.pvt == null ? 0 : this.pvt.hashCode();
        int v3 = this.vmapReq == null ? 0 : this.vmapReq.hashCode();
        int v4 = this.skipOnErrorOfAdApi;
        int v5 = 1;
        if(v4) {
            v4 = 1;
        }
        if(!this.skipOnErrorOfAdContents) {
            v5 = false;
        }
        int v6 = this.seekUrl == null ? 0 : this.seekUrl.hashCode();
        int v7 = this.introUrl == null ? 0 : this.introUrl.hashCode();
        int v8 = this.purchase == null ? 0 : this.purchase.hashCode();
        String s = this.guideMessage;
        if(s != null) {
            v = s.hashCode();
        }
        return (((((((v1 + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v;
    }

    public final void setResumeOffset(long v) {
        this.resumeOffset = v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KTVMediaRawData(videoMeta=");
        stringBuilder0.append(this.videoMeta);
        stringBuilder0.append(", dashMeta=");
        stringBuilder0.append(this.dashMeta);
        stringBuilder0.append(", videoProfile=");
        stringBuilder0.append(this.videoProfile);
        stringBuilder0.append(", resumeOffset=");
        stringBuilder0.append(this.resumeOffset);
        stringBuilder0.append(", pvt=");
        stringBuilder0.append(this.pvt);
        stringBuilder0.append(", vmapReq=");
        stringBuilder0.append(this.vmapReq);
        stringBuilder0.append(", skipOnErrorOfAdApi=");
        stringBuilder0.append(this.skipOnErrorOfAdApi);
        stringBuilder0.append(", skipOnErrorOfAdContents=");
        stringBuilder0.append(this.skipOnErrorOfAdContents);
        stringBuilder0.append(", seekUrl=");
        stringBuilder0.append(this.seekUrl);
        stringBuilder0.append(", introUrl=");
        stringBuilder0.append(this.introUrl);
        stringBuilder0.append(", purchase=");
        stringBuilder0.append(this.purchase);
        stringBuilder0.append(", guideMessage=");
        return j0.r(stringBuilder0, this.guideMessage, ")");
    }
}

