package Uc;

import U7.l;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.T;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.AdminDeletedTableAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.AdminDeletedTableItemAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.DeletedTableItemAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TableNotFound;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TemporaryRestrictedTableAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TemporaryRestrictedTableItemAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;

public final class b extends T {
    public static final int $stable;
    public static final a Companion;
    public static final List c;

    static {
        b.Companion = new a(null);
        b.c = h0.listOf(new OcafeErrorCode[]{TableNotFound.INSTANCE, TemporaryRestrictedTableAccess.INSTANCE, AdminDeletedTableAccess.INSTANCE, TemporaryRestrictedTableItemAccess.INSTANCE, AdminDeletedTableItemAccess.INSTANCE, DeletedTableItemAccess.INSTANCE});
    }

    public b(l l0) {
        A.checkNotNullParameter(l0, "onError");
        super(l0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.T
    public OcafeErrorCode findAcceptErrorType(Api ocafeError$Api0) {
        A.checkNotNullParameter(ocafeError$Api0, "error");
        for(Object object0: b.c) {
            if(A.areEqual(((OcafeErrorCode)object0), ocafeError$Api0.getErrorCode())) {
                return (OcafeErrorCode)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}

