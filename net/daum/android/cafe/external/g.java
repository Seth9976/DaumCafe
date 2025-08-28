package net.daum.android.cafe.external;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

public final class g {
    public g(s s0) {
        super();
    }

    public final i from(Api ocafeError$Api0) {
        A.checkNotNullParameter(ocafeError$Api0, "error");
        Throwable throwable0 = ocafeError$Api0.getCause();
        return throwable0 instanceof NestedCafeException && A.areEqual(((NestedCafeException)throwable0).getInternalResultCode(), "90106") ? h.INSTANCE : f.INSTANCE;
    }
}

