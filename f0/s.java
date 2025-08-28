package F0;

import java.util.Locale;

public final class s extends q {
    public static final s b;

    static {
        s.b = new s(null);  // 初始化器: LF0/q;-><init>(LF0/p;)V
    }

    @Override  // F0.q
    public final boolean a() {
        return u.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }
}

