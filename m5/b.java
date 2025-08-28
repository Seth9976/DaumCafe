package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class b implements e {
    public static final b a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;

    static {
        b.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        b.b = d.of("pid");
        b.c = d.of("processName");
        b.d = d.of("reasonCode");
        b.e = d.of("importance");
        b.f = d.of("pss");
        b.g = d.of("rss");
        b.h = d.of("timestamp");
        b.i = d.of("traceFile");
        b.j = d.of("buildIdMappingForArch");
    }

    public void encode(J0 j00, f f0) {
        int v = j00.getPid();
        f0.add(b.b, v);
        String s = j00.getProcessName();
        f0.add(b.c, s);
        int v1 = j00.getReasonCode();
        f0.add(b.d, v1);
        int v2 = j00.getImportance();
        f0.add(b.e, v2);
        long v3 = j00.getPss();
        f0.add(b.f, v3);
        long v4 = j00.getRss();
        f0.add(b.g, v4);
        long v5 = j00.getTimestamp();
        f0.add(b.h, v5);
        String s1 = j00.getTraceFile();
        f0.add(b.i, s1);
        List list0 = j00.getBuildIdMappingForArch();
        f0.add(b.j, list0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((J0)object0), ((f)object1));
    }
}

