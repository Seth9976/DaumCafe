package D2;

import W2.r;
import androidx.compose.animation.j0;
import java.security.MessageDigest;

public final class q {
    public final Object a;
    public final p b;
    public final String c;
    public volatile byte[] d;
    public static final o e;

    static {
        q.e = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public q(String s, Object object0, p p0) {
        super();
        this.c = r.checkNotEmpty(s);
        this.a = object0;
        this.b = (p)r.checkNotNull(p0);
    }

    public static q disk(String s, p p0) {
        return new q(s, null, p0);
    }

    public static q disk(String s, Object object0, p p0) {
        return new q(s, object0, p0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof q ? this.c.equals(((q)object0).c) : false;
    }

    public Object getDefaultValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }

    public static q memory(String s) {
        return new q(s, null, q.e);
    }

    public static q memory(String s, Object object0) {
        return new q(s, object0, q.e);
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Option{key=\'"), this.c, "\'}");
    }

    public void update(Object object0, MessageDigest messageDigest0) {
        p p0 = this.b;
        if(this.d == null) {
            this.d = this.c.getBytes(m.CHARSET);
        }
        p0.update(this.d, object0, messageDigest0);
    }
}

