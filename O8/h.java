package o8;

import java.util.Arrays;
import kotlin.jvm.internal.A;
import m8.b;

public final class h extends b {
    public static final g Companion;
    public static final h INSTANCE;
    public static final h INSTANCE_NEXT;
    public static final h INVALID_VERSION;
    public final boolean f;

    static {
        h.Companion = new g(null);
        h h0 = new h(new int[]{1, 8, 0});
        h.INSTANCE = h0;
        h.INSTANCE_NEXT = h0.next();
        h.INVALID_VERSION = new h(new int[0]);
    }

    public h(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "numbers");
        this(arr_v, false);
    }

    public h(int[] arr_v, boolean z) {
        A.checkNotNullParameter(arr_v, "versionArray");
        super(Arrays.copyOf(arr_v, arr_v.length));
        this.f = z;
    }

    public final boolean a(h h0) {
        if(this.getMajor() <= h0.getMajor()) {
            return this.getMajor() >= h0.getMajor() ? this.getMinor() > h0.getMinor() : false;
        }
        return true;
    }

    public final boolean isCompatible(h h0) {
        A.checkNotNullParameter(h0, "metadataVersionFromLanguageVersion");
        if(this.getMajor() == 2 && this.getMinor() == 0 && (h.INSTANCE.getMajor() == 1 && h.INSTANCE.getMinor() == 8)) {
            return true;
        }
        return this.getMajor() == 1 && this.getMinor() == 0 || this.getMajor() == 0 ? false : !this.a(h0.lastSupportedVersionWithThisLanguageVersion(this.f));
    }

    public final boolean isStrictSemantics() {
        return this.f;
    }

    public final h lastSupportedVersionWithThisLanguageVersion(boolean z) {
        h h0 = z ? h.INSTANCE : h.INSTANCE_NEXT;
        return h0.a(this) ? h0 : this;
    }

    public final h next() {
        return this.getMajor() != 1 || this.getMinor() != 9 ? new h(new int[]{this.getMajor(), this.getMinor() + 1, 0}) : new h(new int[]{2, 0, 0});
    }
}

