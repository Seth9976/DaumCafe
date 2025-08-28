package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001A\u00020\u0003¢\u0006\u0002\u0010\u000BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0013\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzReady;", "", "linkId", "", "metaUrl", "uuid", "pit", "Lcom/kakao/tv/common/model/katz/KatzPit;", "pct", "Lcom/kakao/tv/common/model/katz/KatzPct;", "tid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/katz/KatzPit;Lcom/kakao/tv/common/model/katz/KatzPct;Ljava/lang/String;)V", "getLinkId", "()Ljava/lang/String;", "getMetaUrl", "getPct", "()Lcom/kakao/tv/common/model/katz/KatzPct;", "getPit", "()Lcom/kakao/tv/common/model/katz/KatzPit;", "getTid", "getUuid", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzReady {
    private final String linkId;
    private final String metaUrl;
    private final KatzPct pct;
    private final KatzPit pit;
    private final String tid;
    private final String uuid;

    public KatzReady() {
        this(null, null, null, null, null, null, 0x3F, null);
    }

    public KatzReady(String s, String s1, String s2, KatzPit katzPit0, KatzPct katzPct0, String s3) {
        A.checkNotNullParameter(s, "linkId");
        A.checkNotNullParameter(s1, "metaUrl");
        A.checkNotNullParameter(s2, "uuid");
        A.checkNotNullParameter(s3, "tid");
        super();
        this.linkId = s;
        this.metaUrl = s1;
        this.uuid = s2;
        this.pit = katzPit0;
        this.pct = katzPct0;
        this.tid = s3;
    }

    public KatzReady(String s, String s1, String s2, KatzPit katzPit0, KatzPct katzPct0, String s3, int v, s s4) {
        this(((v & 1) == 0 ? s : ""), ((v & 2) == 0 ? s1 : ""), ((v & 4) == 0 ? s2 : ""), ((v & 8) == 0 ? katzPit0 : null), ((v & 16) == 0 ? katzPct0 : null), ((v & 0x20) == 0 ? s3 : ""));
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

