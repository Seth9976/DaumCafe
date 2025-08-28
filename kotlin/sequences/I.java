package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.u0;

public final class i implements f, t {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public i drop(int v) {
        return i.INSTANCE;
    }

    @Override  // kotlin.sequences.f
    public t drop(int v) {
        return this.drop(v);
    }

    @Override  // kotlin.sequences.t, kotlin.sequences.f
    public Iterator iterator() {
        return u0.INSTANCE;
    }

    public i take(int v) {
        return i.INSTANCE;
    }

    @Override  // kotlin.sequences.f
    public t take(int v) {
        return this.take(v);
    }
}

