package androidx.compose.ui.platform;

import kotlin.jvm.internal.A;

public abstract class b implements k {
    public static final int $stable = 8;
    public String a;
    public final int[] b;

    public b() {
        super();
        this.b = new int[2];
    }

    public final int[] a(int v, int v1) {
        if(v >= 0 && v1 >= 0 && v != v1) {
            this.b[0] = v;
            this.b[1] = v1;
            return this.b;
        }
        return null;
    }

    public final String b() {
        String s = this.a;
        if(s != null) {
            return s;
        }
        A.throwUninitializedPropertyAccessException("text");
        return null;
    }

    @Override  // androidx.compose.ui.platform.k
    public abstract int[] following(int arg1);

    public void initialize(String s) {
        this.a = s;
    }

    @Override  // androidx.compose.ui.platform.k
    public abstract int[] preceding(int arg1);
}

