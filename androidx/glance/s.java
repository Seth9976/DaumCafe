package androidx.glance;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s0;
import kotlin.text.G;

public abstract class s implements n {
    public static final int $stable = 8;
    public int a;
    public final boolean b;
    public final ArrayList c;

    public s() {
        this(0, false, 3, null);
    }

    public s(int v, boolean z) {
        super();
        this.a = v;
        this.b = z;
        this.c = new ArrayList();
    }

    public s(int v, boolean z, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 1) != 0) {
            v = 0x7FFFFFFF;
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        this(v, z);
    }

    public final String a() {
        return G.prependIndent(s0.joinToString$default(this.c, ",\n", null, null, 0, null, null, 62, null), "  ");
    }

    @Override  // androidx.glance.n
    public abstract n copy();

    public final List getChildren() {
        return this.c;
    }

    public final int getMaxDepth$glance_release() {
        return this.a;
    }

    @Override  // androidx.glance.n
    public abstract y getModifier();

    public final boolean getResetsDepthForChildren$glance_release() {
        return this.b;
    }

    public final void setMaxDepth$glance_release(int v) {
        this.a = v;
    }

    @Override  // androidx.glance.n
    public abstract void setModifier(y arg1);
}

