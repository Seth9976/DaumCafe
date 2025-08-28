package net.daum.android.cafe.v5.domain.base;

import J8.h;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;

@g
public final class t extends B {
    public static final int $stable;
    public static final s Companion;
    public final j d;
    public final w e;

    static {
        t.Companion = new s(null);
        t.$stable = 8;
    }

    public t() {
        this(null, null, 3, null);
    }

    public t(int v, j j0, w w0, D0 d00) {
        super(null);
        if((v & 1) == 0) {
            j0 = j.Companion.getEMPTY();
        }
        this.d = j0;
        if((v & 2) == 0) {
            this.e = null;
            return;
        }
        this.e = w0;
    }

    public t(j j0, w w0) {
        A.checkNotNullParameter(j0, "apiError");
        super(null);
        this.d = j0;
        this.e = w0;
    }

    public t(j j0, w w0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            j0 = j.Companion.getEMPTY();
        }
        if((v & 2) != 0) {
            w0 = null;
        }
        this(j0, w0);
    }

    @Override  // net.daum.android.cafe.v5.domain.base.B
    public j getApiError() {
        return this.d;
    }

    @Override  // net.daum.android.cafe.v5.domain.base.B
    public w getExposedException() {
        return this.e;
    }

    public static final void write$Self$app_prodRelease(t t0, h h0, r r0) {
        if(h0.shouldEncodeElementDefault(r0, 0) || !A.areEqual(t0.getApiError(), j.Companion.getEMPTY())) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.domain.base.h.INSTANCE, t0.getApiError());
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || t0.getExposedException() != null) {
            h0.encodeNullableSerializableElement(r0, 1, u.INSTANCE, t0.getExposedException());
        }
    }
}

