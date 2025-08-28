package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import com.google.gson.i;
import com.kakao.tv.common.model.VideoLocation;
import com.kakao.tv.common.model.qoe.Qoe;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u00ED\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001A\u00020\u0002\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\u0010\b\u0002\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001A\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0018\u001A\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001A\u00020\u0017\u0012\u0006\u0010\u001B\u001A\u00020\u001A\u0012\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001C\u0012\n\b\u0002\u0010\u001E\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001F\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001A\u0004\u0018\u00010!\u00A2\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010%\u001A\u0004\b&\u0010\'R\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010%\u001A\u0004\b(\u0010\'R\u0017\u0010\u0005\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010%\u001A\u0004\b)\u0010\'R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010*\u001A\u0004\b+\u0010,R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u0010-\u001A\u0004\b.\u0010/R\u0017\u0010\n\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\n\u0010%\u001A\u0004\b0\u0010\'\u00A8\u00061"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzReadyNPlay;", "Lcom/kakao/tv/common/model/katz/KatzPlay;", "", "linkId", "metaUrl", "uuid", "Lcom/kakao/tv/common/model/katz/KatzPit;", "pit", "Lcom/kakao/tv/common/model/katz/KatzPct;", "pct", "tid", "Lcom/kakao/tv/common/model/qoe/Qoe;", "qoe", "", "Lcom/kakao/tv/common/model/katz/KatzAbrVideoLocation;", "abrVideoLocationList", "Lcom/kakao/tv/common/model/VideoLocation;", "videoLocation", "Lcom/google/gson/i;", "vmapReq", "Lcom/kakao/tv/common/model/katz/KatzPvt;", "pvt", "seekUrl", "", "skipOnErrorOfAdApi", "skipOnErrorOfAdContents", "", "resumeOffsetSec", "Lcom/kakao/tv/common/model/katz/KatzActionRequest;", "actionReq", "intro", "licenseUrl", "certUrl", "Lcom/kakao/tv/common/model/katz/PurchaseData;", "purchase", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/katz/KatzPit;Lcom/kakao/tv/common/model/katz/KatzPct;Ljava/lang/String;Lcom/kakao/tv/common/model/qoe/Qoe;Ljava/util/List;Lcom/kakao/tv/common/model/VideoLocation;Lcom/google/gson/i;Lcom/kakao/tv/common/model/katz/KatzPvt;Ljava/lang/String;ZZJLcom/kakao/tv/common/model/katz/KatzActionRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/katz/PurchaseData;)V", "Ljava/lang/String;", "getLinkId", "()Ljava/lang/String;", "getMetaUrl", "getUuid", "Lcom/kakao/tv/common/model/katz/KatzPit;", "getPit", "()Lcom/kakao/tv/common/model/katz/KatzPit;", "Lcom/kakao/tv/common/model/katz/KatzPct;", "getPct", "()Lcom/kakao/tv/common/model/katz/KatzPct;", "getTid", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzReadyNPlay extends KatzPlay {
    private final String linkId;
    private final String metaUrl;
    private final KatzPct pct;
    private final KatzPit pit;
    private final String tid;
    private final String uuid;

    public KatzReadyNPlay(String s, String s1, String s2, KatzPit katzPit0, KatzPct katzPct0, String s3, Qoe qoe0, List list0, VideoLocation videoLocation0, i i0, KatzPvt katzPvt0, String s4, boolean z, boolean z1, long v, KatzActionRequest katzActionRequest0, String s5, String s6, String s7, PurchaseData purchaseData0) {
        A.checkNotNullParameter(s, "linkId");
        A.checkNotNullParameter(s1, "metaUrl");
        A.checkNotNullParameter(s2, "uuid");
        A.checkNotNullParameter(s3, "tid");
        super(list0, videoLocation0, i0, katzPvt0, qoe0, s4, z, z1, v, katzActionRequest0, s5, s6, s7, purchaseData0);
        this.linkId = s;
        this.metaUrl = s1;
        this.uuid = s2;
        this.pit = katzPit0;
        this.pct = katzPct0;
        this.tid = s3;
    }

    public KatzReadyNPlay(String s, String s1, String s2, KatzPit katzPit0, KatzPct katzPct0, String s3, Qoe qoe0, List list0, VideoLocation videoLocation0, i i0, KatzPvt katzPvt0, String s4, boolean z, boolean z1, long v, KatzActionRequest katzActionRequest0, String s5, String s6, String s7, PurchaseData purchaseData0, int v1, s s8) {
        this(((v1 & 1) == 0 ? s : ""), ((v1 & 2) == 0 ? s1 : ""), ((v1 & 4) == 0 ? s2 : ""), ((v1 & 8) == 0 ? katzPit0 : null), ((v1 & 16) == 0 ? katzPct0 : null), ((v1 & 0x20) == 0 ? s3 : ""), ((v1 & 0x40) == 0 ? qoe0 : null), ((v1 & 0x80) == 0 ? list0 : null), ((v1 & 0x100) == 0 ? videoLocation0 : null), ((v1 & 0x200) == 0 ? i0 : null), ((v1 & 0x400) == 0 ? katzPvt0 : null), ((v1 & 0x800) == 0 ? s4 : null), ((v1 & 0x1000) == 0 ? z : false), ((v1 & 0x2000) == 0 ? z1 : false), v, ((0x8000 & v1) == 0 ? katzActionRequest0 : null), ((0x10000 & v1) == 0 ? s5 : null), ((0x20000 & v1) == 0 ? s6 : null), ((0x40000 & v1) == 0 ? s7 : null), ((v1 & 0x80000) == 0 ? purchaseData0 : null));
    }

    public final String getLinkId() {
        return this.linkId;
    }

    public final String getMetaUrl() {
        return this.metaUrl;
    }

    public final KatzPct getPct() {
        return this.pct;
    }

    public final KatzPit getPit() {
        return this.pit;
    }

    public final String getTid() {
        return this.tid;
    }

    public final String getUuid() {
        return this.uuid;
    }
}

