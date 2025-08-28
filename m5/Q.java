package M5;

import V5.d;
import V5.e;
import V5.f;

public final class q implements e {
    public static final q a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;

    static {
        q.a = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
        q.b = d.of("pc");
        q.c = d.of("symbol");
        q.d = d.of("file");
        q.e = d.of("offset");
        q.f = d.of("importance");
    }

    public void encode(i1 i10, f f0) {
        long v = i10.getPc();
        f0.add(q.b, v);
        String s = i10.getSymbol();
        f0.add(q.c, s);
        String s1 = i10.getFile();
        f0.add(q.d, s1);
        long v1 = i10.getOffset();
        f0.add(q.e, v1);
        int v2 = i10.getImportance();
        f0.add(q.f, v2);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((i1)object0), ((f)object1));
    }
}

