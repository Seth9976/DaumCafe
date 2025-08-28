package com.kakao.tv.player.common.delegate;

import androidx.compose.ui.contentcapture.a;
import com.kakao.tv.player.utils.PlayerLog;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0004\u001A\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001A\u00020\u00052\b\u0010\t\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nJ-\u0010\u000E\u001A\u00020\u00052\u0006\u0010\u000B\u001A\u00020\b2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\u000E\u0010\u000FJ\r\u0010\u0010\u001A\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0003R\u0018\u0010\t\u001A\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/common/delegate/PctTrackingDelegate;", "", "<init>", "()V", "other", "Lkotlin/L;", "setUrl", "(Lcom/kakao/tv/player/common/delegate/PctTrackingDelegate;)V", "", "url", "(Ljava/lang/String;)V", "action", "value1", "value2", "send", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "clear", "Ljava/lang/String;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PctTrackingDelegate {
    private String url;

    public PctTrackingDelegate() {
        super();
    }

    public final void clear() {
        this.url = null;
    }

    public final void send(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "action");
        String s3 = this.url;
        if(s3 != null && s3.length() != 0) {
            StringBuilder stringBuilder0 = a.w("[PCT]: action=", s, ", value1=", s1, ", value2=");
            stringBuilder0.append(s2);
            PlayerLog.i(stringBuilder0.toString(), new Object[0]);
            PCT trackingEvent$PCT0 = new PCT(s3, s, s1, s2);
            Tracker.INSTANCE.send(trackingEvent$PCT0);
        }
    }

    public static void send$default(PctTrackingDelegate pctTrackingDelegate0, String s, String s1, String s2, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        pctTrackingDelegate0.send(s, s1, s2);
    }

    public final void setUrl(PctTrackingDelegate pctTrackingDelegate0) {
        A.checkNotNullParameter(pctTrackingDelegate0, "other");
        this.url = pctTrackingDelegate0.url;
    }

    public final void setUrl(String s) {
        this.url = s;
    }
}

