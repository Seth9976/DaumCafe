package M5;

import V5.d;
import V5.f;
import java.util.List;

public final class e implements V5.e {
    public static final e a;
    public static final d b;
    public static final d c;

    static {
        e.a = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.b = d.of("files");
        e.c = d.of("orgId");
    }

    public void encode(Q0 q00, f f0) {
        List list0 = q00.getFiles();
        f0.add(e.b, list0);
        String s = q00.getOrgId();
        f0.add(e.c, s);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((Q0)object0), ((f)object1));
    }
}

