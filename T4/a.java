package t4;

import com.google.android.gms.common.api.Status;
import u4.b;

public final class a implements w {
    public a() {
        super();
    }

    @Override  // t4.w
    public final Exception getException(Status status0) {
        return b.fromStatus(status0);
    }
}

