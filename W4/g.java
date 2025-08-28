package w4;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.v;

public abstract class g extends h {
    public g(r r0) {
        super(r0);
    }

    @Override  // com.google.android.gms.common.api.internal.BasePendingResult
    public final v createFailedResult(Status status0) {
        return status0;
    }
}

