package net.daum.android.cafe.v5.domain.base;

import J8.h;
import kotlin.jvm.internal.s;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.model.OcafeProfileDTO;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;

@g
public final class net.daum.android.cafe.v5.domain.base.g extends B {
    public static final int $stable;
    public static final f Companion;
    public final j d;
    public final w e;
    public final A f;

    static {
        net.daum.android.cafe.v5.domain.base.g.Companion = new f(null);
        net.daum.android.cafe.v5.domain.base.g.$stable = 8;
    }

    public net.daum.android.cafe.v5.domain.base.g(int v, j j0, w w0, A a0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, e.INSTANCE.getDescriptor());
        }
        super(null);
        this.d = j0;
        this.e = (v & 2) == 0 ? null : w0;
        if((v & 4) == 0) {
            this.f = A.Companion.empty();
            return;
        }
        this.f = a0;
    }

    public net.daum.android.cafe.v5.domain.base.g(j j0, w w0, A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(j0, "apiError");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "response");
        super(null);
        this.d = j0;
        this.e = w0;
        this.f = a0;
    }

    public net.daum.android.cafe.v5.domain.base.g(j j0, w w0, A a0, int v, s s0) {
        if((v & 2) != 0) {
            w0 = null;
        }
        if((v & 4) != 0) {
            a0 = A.Companion.empty();
        }
        this(j0, w0, a0);
    }

    @Override  // net.daum.android.cafe.v5.domain.base.B
    public j getApiError() {
        return this.d;
    }

    @Override  // net.daum.android.cafe.v5.domain.base.B
    public w getExposedException() {
        return this.e;
    }

    public final OcafeProfileModel getProfile() {
        OcafeProfileDTO ocafeProfileDTO0 = this.f.getProfile();
        return ocafeProfileDTO0 == null ? null : ocafeProfileDTO0.toModel();
    }

    public final A getResponse() {
        return this.f;
    }

    public static final void write$Self$app_prodRelease(net.daum.android.cafe.v5.domain.base.g g0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.domain.base.h.INSTANCE, g0.getApiError());
        if(h0.shouldEncodeElementDefault(r0, 1) || g0.getExposedException() != null) {
            h0.encodeNullableSerializableElement(r0, 1, u.INSTANCE, g0.getExposedException());
        }
        boolean z = h0.shouldEncodeElementDefault(r0, 2);
        A a0 = g0.f;
        if(z || !kotlin.jvm.internal.A.areEqual(a0, A.Companion.empty())) {
            h0.encodeSerializableElement(r0, 2, y.INSTANCE, a0);
        }
    }
}

