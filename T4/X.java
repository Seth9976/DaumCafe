package t4;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.v;

public final class x extends BasePendingResult {
    @Deprecated
    public x(Looper looper0) {
        super(looper0);
    }

    public x(r r0) {
        super(r0);
    }

    @Override  // com.google.android.gms.common.api.internal.BasePendingResult
    public final v createFailedResult(Status status0) {
        return status0;
    }
}

