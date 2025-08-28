package k6;

import V5.d;
import V5.e;
import V5.f;
import com.google.common.base.z;
import l6.b;

public final class a implements e {
    public static final a a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;
    public static final d k;
    public static final d l;
    public static final d m;
    public static final d n;
    public static final d o;
    public static final d p;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.b = z.f(1, d.builder("projectNumber"));
        a.c = z.f(2, d.builder("messageId"));
        a.d = z.f(3, d.builder("instanceId"));
        a.e = z.f(4, d.builder("messageType"));
        a.f = z.f(5, d.builder("sdkPlatform"));
        a.g = z.f(6, d.builder("packageName"));
        a.h = z.f(7, d.builder("collapseKey"));
        a.i = z.f(8, d.builder("priority"));
        a.j = z.f(9, d.builder("ttl"));
        a.k = z.f(10, d.builder("topic"));
        a.l = z.f(11, d.builder("bulkId"));
        a.m = z.f(12, d.builder("event"));
        a.n = z.f(13, d.builder("analyticsLabel"));
        a.o = z.f(14, d.builder("campaignId"));
        a.p = z.f(15, d.builder("composerLabel"));
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((b)object0), ((f)object1));
    }

    public void encode(b b0, f f0) {
        f0.add(a.b, b0.getProjectNumber());
        f0.add(a.c, b0.getMessageId());
        f0.add(a.d, b0.getInstanceId());
        f0.add(a.e, b0.getMessageType());
        f0.add(a.f, b0.getSdkPlatform());
        f0.add(a.g, b0.getPackageName());
        f0.add(a.h, b0.getCollapseKey());
        f0.add(a.i, b0.getPriority());
        f0.add(a.j, b0.getTtl());
        f0.add(a.k, b0.getTopic());
        f0.add(a.l, b0.getBulkId());
        f0.add(a.m, b0.getEvent());
        f0.add(a.n, b0.getAnalyticsLabel());
        f0.add(a.o, b0.getCampaignId());
        f0.add(a.p, b0.getComposerLabel());
    }
}

