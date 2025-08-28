package com.kakao.tv.player.utils;

import com.kakao.tv.player.external.ExternalTiaraTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\r\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u00042\u0016\b\u0002\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000EJ\u007F\u0010\u0015\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u00042\u0006\u0010\u000F\u001A\u00020\u00042\b\u0010\u0010\u001A\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016Je\u0010\u001A\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042.\u0010\u0019\u001A*\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n0\u0017j\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n`\u00182\u0016\b\u0002\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\u001A\u0010\u001BJ;\u0010\u001D\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00042\u0006\u0010\u001C\u001A\u00020\u00042\u0014\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\u001D\u0010\u000ER\u001D\u0010#\u001A\u0004\u0018\u00010\u001E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/kakao/tv/player/utils/TiaraUtils;", "", "<init>", "()V", "", "getUUID", "()Ljava/lang/String;", "section", "pageName", "actionName", "", "customProps", "Lkotlin/L;", "pageView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "layer1", "ordNum", "name", "provider", "providerType", "id", "click", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "viewImpContents", "viewImp", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;)V", "duration", "usage", "Lcom/kakao/tv/player/external/ExternalTiaraTracker;", "tracker$delegate", "Lkotlin/l;", "getTracker", "()Lcom/kakao/tv/player/external/ExternalTiaraTracker;", "tracker", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class TiaraUtils {
    public static final TiaraUtils INSTANCE;
    private static final l tracker$delegate;

    static {
        TiaraUtils.INSTANCE = new TiaraUtils();
        TiaraUtils.tracker$delegate = n.lazy(TiaraUtils.tracker.2.INSTANCE);
    }

    private TiaraUtils() {
        super();
    }

    public final void click(String s, String s1, String s2, String s3, String s4, Map map0, String s5, String s6, String s7, String s8) {
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "pageName");
        A.checkNotNullParameter(s2, "actionName");
        A.checkNotNullParameter(s3, "layer1");
        HashMap hashMap0 = new HashMap();
        if(s5 != null) {
            hashMap0.put("name", s5);
        }
        if(s6 != null) {
            hashMap0.put("provider", s6);
        }
        if(s7 != null) {
            hashMap0.put("providerType", s7);
        }
        if(s8 != null) {
            hashMap0.put("id", s8);
        }
        ExternalTiaraTracker externalTiaraTracker0 = this.getTracker();
        if(externalTiaraTracker0 != null) {
            externalTiaraTracker0.click(s2, s, s1, s3, s4, map0, (hashMap0.isEmpty() ? null : hashMap0));
        }
    }

    public static void click$default(TiaraUtils tiaraUtils0, String s, String s1, String s2, String s3, String s4, Map map0, String s5, String s6, String s7, String s8, int v, Object object0) {
        tiaraUtils0.click(s, s1, s2, s3, s4, ((v & 0x20) == 0 ? map0 : null), ((v & 0x40) == 0 ? s5 : null), ((v & 0x80) == 0 ? s6 : null), ((v & 0x100) == 0 ? s7 : null), ((v & 0x200) == 0 ? s8 : null));
    }

    private final ExternalTiaraTracker getTracker() {
        return (ExternalTiaraTracker)TiaraUtils.tracker$delegate.getValue();
    }

    public final String getUUID() {
        ExternalTiaraTracker externalTiaraTracker0 = this.getTracker();
        return externalTiaraTracker0 == null ? null : externalTiaraTracker0.getUUID();
    }

    public final void pageView(String s, String s1, String s2, Map map0) {
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "pageName");
        A.checkNotNullParameter(s2, "actionName");
        ExternalTiaraTracker externalTiaraTracker0 = this.getTracker();
        if(externalTiaraTracker0 != null) {
            externalTiaraTracker0.pageView(s2, s, s1, map0);
        }
    }

    public static void pageView$default(TiaraUtils tiaraUtils0, String s, String s1, String s2, Map map0, int v, Object object0) {
        if((v & 8) != 0) {
            map0 = null;
        }
        tiaraUtils0.pageView(s, s1, s2, map0);
    }

    public final void usage(String s, String s1, String s2, Map map0) {
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "pageName");
        A.checkNotNullParameter(s2, "duration");
        ExternalTiaraTracker externalTiaraTracker0 = this.getTracker();
        if(externalTiaraTracker0 != null) {
            externalTiaraTracker0.usage(s, s1, s2, map0);
        }
    }

    public final void viewImp(String s, String s1, ArrayList arrayList0, Map map0) {
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "pageName");
        A.checkNotNullParameter(arrayList0, "viewImpContents");
        ExternalTiaraTracker externalTiaraTracker0 = this.getTracker();
        if(externalTiaraTracker0 != null) {
            externalTiaraTracker0.viewImp(s, s1, arrayList0, map0);
        }
    }

    public static void viewImp$default(TiaraUtils tiaraUtils0, String s, String s1, ArrayList arrayList0, Map map0, int v, Object object0) {
        if((v & 8) != 0) {
            map0 = null;
        }
        tiaraUtils0.viewImp(s, s1, arrayList0, map0);
    }
}

