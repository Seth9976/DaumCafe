package l8;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class b extends m8.b {
    public static final a Companion;
    public static final b INSTANCE;
    public static final b INVALID_VERSION;

    static {
        b.Companion = new a(null);
        b.INSTANCE = new b(new int[]{1, 0, 7});
        b.INVALID_VERSION = new b(new int[0]);
    }

    public b(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "numbers");
        super(Arrays.copyOf(arr_v, arr_v.length));
    }

    public boolean isCompatibleWithCurrentCompilerVersion() {
        A.checkNotNullParameter(b.INSTANCE, "ourVersion");
        return this.b == 0 ? b.INSTANCE.b == 0 && this.c == b.INSTANCE.c : this.b == b.INSTANCE.b && this.c <= b.INSTANCE.c;
    }
}

