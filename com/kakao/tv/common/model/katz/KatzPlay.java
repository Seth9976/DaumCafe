package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import com.google.gson.i;
import com.kakao.tv.common.model.ContentType;
import com.kakao.tv.common.model.VideoLocation;
import com.kakao.tv.common.model.qoe.Qoe;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u00AD\u0001\u0012\u0010\b\u0002\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0011\u001A\u00020\u000F\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001A\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u001B\u0010\u001CR\u001F\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010 \u001A\u0004\b!\u0010\"R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010#\u001A\u0004\b$\u0010%R\u0019\u0010\n\u001A\u0004\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010&\u001A\u0004\b\'\u0010(R\u0019\u0010\f\u001A\u0004\u0018\u00010\u000B8\u0006\u00A2\u0006\f\n\u0004\b\f\u0010)\u001A\u0004\b*\u0010+R\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010,\u001A\u0004\b-\u0010.R\u0017\u0010\u0010\u001A\u00020\u000F8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010/\u001A\u0004\b0\u00101R\u0017\u0010\u0011\u001A\u00020\u000F8\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010/\u001A\u0004\b2\u00101R\u001A\u0010\u0013\u001A\u00020\u00128\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0013\u00103\u001A\u0004\b4\u00105R\u0019\u0010\u0015\u001A\u0004\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\b\u0015\u00106\u001A\u0004\b7\u00108R\u0019\u0010\u0016\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010,\u001A\u0004\b9\u0010.R\u0019\u0010\u0017\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u0017\u0010,\u001A\u0004\b:\u0010.R\u0019\u0010\u0018\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010,\u001A\u0004\b;\u0010.R\u0013\u0010=\u001A\u0004\u0018\u00010\r8F\u00A2\u0006\u0006\u001A\u0004\b<\u0010.R\u0013\u0010?\u001A\u0004\u0018\u00010\r8F\u00A2\u0006\u0006\u001A\u0004\b>\u0010.R\u0013\u0010B\u001A\u0004\u0018\u00010\u00038F\u00A2\u0006\u0006\u001A\u0004\b@\u0010AR\u0013\u0010F\u001A\u0004\u0018\u00010C8F\u00A2\u0006\u0006\u001A\u0004\bD\u0010ER\u0013\u0010H\u001A\u0004\u0018\u00010C8F\u00A2\u0006\u0006\u001A\u0004\bG\u0010E\u00A8\u0006I"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPlay;", "Lcom/kakao/tv/common/model/katz/Purchasable;", "", "Lcom/kakao/tv/common/model/katz/KatzAbrVideoLocation;", "abrVideoLocationList", "Lcom/kakao/tv/common/model/VideoLocation;", "videoLocation", "Lcom/google/gson/i;", "vmapReq", "Lcom/kakao/tv/common/model/katz/KatzPvt;", "pvt", "Lcom/kakao/tv/common/model/qoe/Qoe;", "qoe", "", "seekUrl", "", "skipOnErrorOfAdApi", "skipOnErrorOfAdContents", "", "resumeOffsetSec", "Lcom/kakao/tv/common/model/katz/KatzActionRequest;", "actionReq", "intro", "licenseUrl", "certUrl", "Lcom/kakao/tv/common/model/katz/PurchaseData;", "purchase", "<init>", "(Ljava/util/List;Lcom/kakao/tv/common/model/VideoLocation;Lcom/google/gson/i;Lcom/kakao/tv/common/model/katz/KatzPvt;Lcom/kakao/tv/common/model/qoe/Qoe;Ljava/lang/String;ZZJLcom/kakao/tv/common/model/katz/KatzActionRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/katz/PurchaseData;)V", "Ljava/util/List;", "getAbrVideoLocationList", "()Ljava/util/List;", "Lcom/kakao/tv/common/model/VideoLocation;", "getVideoLocation", "()Lcom/kakao/tv/common/model/VideoLocation;", "Lcom/google/gson/i;", "getVmapReq", "()Lcom/google/gson/i;", "Lcom/kakao/tv/common/model/katz/KatzPvt;", "getPvt", "()Lcom/kakao/tv/common/model/katz/KatzPvt;", "Lcom/kakao/tv/common/model/qoe/Qoe;", "getQoe", "()Lcom/kakao/tv/common/model/qoe/Qoe;", "Ljava/lang/String;", "getSeekUrl", "()Ljava/lang/String;", "Z", "getSkipOnErrorOfAdApi", "()Z", "getSkipOnErrorOfAdContents", "J", "getResumeOffsetSec", "()J", "Lcom/kakao/tv/common/model/katz/KatzActionRequest;", "getActionReq", "()Lcom/kakao/tv/common/model/katz/KatzActionRequest;", "getIntro", "getLicenseUrl", "getCertUrl", "getVideoUrl", "videoUrl", "getDashVideoUrl", "dashVideoUrl", "getDashVideoLocation", "()Lcom/kakao/tv/common/model/katz/KatzAbrVideoLocation;", "dashVideoLocation", "Lcom/kakao/tv/common/model/katz/VideoMeta;", "getVideoMeta", "()Lcom/kakao/tv/common/model/katz/VideoMeta;", "videoMeta", "getDashMeta", "dashMeta", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public class KatzPlay extends Purchasable {
    private final List abrVideoLocationList;
    private final KatzActionRequest actionReq;
    private final String certUrl;
    private final String intro;
    private final String licenseUrl;
    private final KatzPvt pvt;
    private final Qoe qoe;
    @c("resumeOffset")
    private final long resumeOffsetSec;
    private final String seekUrl;
    private final boolean skipOnErrorOfAdApi;
    private final boolean skipOnErrorOfAdContents;
    private final VideoLocation videoLocation;
    private final i vmapReq;

    public KatzPlay(List list0, VideoLocation videoLocation0, i i0, KatzPvt katzPvt0, Qoe qoe0, String s, boolean z, boolean z1, long v, KatzActionRequest katzActionRequest0, String s1, String s2, String s3, PurchaseData purchaseData0) {
        super(purchaseData0);
        this.abrVideoLocationList = list0;
        this.videoLocation = videoLocation0;
        this.vmapReq = i0;
        this.pvt = katzPvt0;
        this.qoe = qoe0;
        this.seekUrl = s;
        this.skipOnErrorOfAdApi = z;
        this.skipOnErrorOfAdContents = z1;
        this.resumeOffsetSec = v;
        this.actionReq = katzActionRequest0;
        this.intro = s1;
        this.licenseUrl = s2;
        this.certUrl = s3;
    }

    public KatzPlay(List list0, VideoLocation videoLocation0, i i0, KatzPvt katzPvt0, Qoe qoe0, String s, boolean z, boolean z1, long v, KatzActionRequest katzActionRequest0, String s1, String s2, String s3, PurchaseData purchaseData0, int v1, s s4) {
        this(((v1 & 1) == 0 ? list0 : null), ((v1 & 2) == 0 ? videoLocation0 : null), ((v1 & 4) == 0 ? i0 : null), ((v1 & 8) == 0 ? katzPvt0 : null), ((v1 & 16) == 0 ? qoe0 : null), ((v1 & 0x20) == 0 ? s : null), ((v1 & 0x40) == 0 ? z : false), ((v1 & 0x80) == 0 ? z1 : false), v, ((v1 & 0x200) == 0 ? katzActionRequest0 : null), ((v1 & 0x400) == 0 ? s1 : null), ((v1 & 0x800) == 0 ? s2 : null), ((v1 & 0x1000) == 0 ? s3 : null), ((v1 & 0x2000) == 0 ? purchaseData0 : null));
    }

    public final List getAbrVideoLocationList() {
        return this.abrVideoLocationList;
    }

    public final KatzActionRequest getActionReq() {
        return this.actionReq;
    }

    public final String getCertUrl() {
        return this.certUrl;
    }

    public final VideoMeta getDashMeta() {
        KatzAbrVideoLocation katzAbrVideoLocation0 = this.getDashVideoLocation();
        return katzAbrVideoLocation0 == null ? null : katzAbrVideoLocation0.toVideoMeta(this.licenseUrl);
    }

    public final KatzAbrVideoLocation getDashVideoLocation() {
        List list0 = this.abrVideoLocationList;
        if(list0 != null) {
            for(Object object0: list0) {
                KatzAbrVideoLocation katzAbrVideoLocation0 = (KatzAbrVideoLocation)object0;
                if(katzAbrVideoLocation0.getType() == ContentType.DASH) {
                    String s = katzAbrVideoLocation0.getParams();
                    if(s == null || s.length() == 0) {
                        return object0;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    public final String getDashVideoUrl() {
        KatzAbrVideoLocation katzAbrVideoLocation0 = this.getDashVideoLocation();
        return katzAbrVideoLocation0 == null ? null : katzAbrVideoLocation0.getUrl();
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getLicenseUrl() {
        return this.licenseUrl;
    }

    public final KatzPvt getPvt() {
        return this.pvt;
    }

    public final Qoe getQoe() {
        return this.qoe;
    }

    public final long getResumeOffsetSec() {
        return this.resumeOffsetSec;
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

    public final VideoLocation getVideoLocation() {
        return this.videoLocation;
    }

    public final VideoMeta getVideoMeta() {
        return this.videoLocation == null ? null : this.videoLocation.toVideoMeta(this.licenseUrl);
    }

    public final String getVideoUrl() {
        return this.videoLocation == null ? null : this.videoLocation.getUrl();
    }

    public final i getVmapReq() {
        return this.vmapReq;
    }
}

