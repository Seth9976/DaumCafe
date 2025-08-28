package com.kakao.tv.player.access.provider;

import com.kakao.tv.player.access.HttpProvider;
import com.kakao.tv.player.network.request.http.HttpRequest.Builder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.N;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000B\u0010\nJ\u001D\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0004¢\u0006\u0004\b\t\u0010\rJ\u001D\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0004¢\u0006\u0004\b\u000B\u0010\rJ%\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u0004¢\u0006\u0004\b\u000B\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/player/access/provider/TrackingProvider;", "Lcom/kakao/tv/player/access/HttpProvider;", "<init>", "()V", "", "prefix", "", "list", "Lkotlin/L;", "sendAdTracking", "(Ljava/lang/String;Ljava/util/List;)V", "sendTracking", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class TrackingProvider extends HttpProvider {
    public TrackingProvider() {
        super();
    }

    public final void sendAdTracking(String s, String s1) {
        A.checkNotNullParameter(s, "prefix");
        A.checkNotNullParameter(s1, "url");
        this.sendTracking(s, "kakaotv/ad", s1);
    }

    public final void sendAdTracking(String s, List list0) {
        A.checkNotNullParameter(s, "prefix");
        if(list0 != null) {
            for(Object object0: list0) {
                this.sendAdTracking(s, ((String)object0));
            }
        }
    }

    public final void sendTracking(String s, String s1) {
        A.checkNotNullParameter(s, "prefix");
        A.checkNotNullParameter(s1, "url");
        this.sendTracking(s, "kakaotv/http", s1);
    }

    public final void sendTracking(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "prefix");
        A.checkNotNullParameter(s1, "type");
        A.checkNotNullParameter(s2, "url");
        if(s2.length() == 0) {
            return;
        }
        if(N.startsWith$default(s2, "http", false, 2, null) || N.startsWith$default(s2, "https", false, 2, null)) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("Logger-Type", s1);
            hashMap0.put("Logger-Prefix", s);
            this.execute(new Builder(s2).headers(hashMap0).build());
        }
    }

    public final void sendTracking(String s, List list0) {
        A.checkNotNullParameter(s, "prefix");
        if(list0 != null) {
            for(Object object0: list0) {
                this.sendTracking(s, ((String)object0));
            }
        }
    }
}

