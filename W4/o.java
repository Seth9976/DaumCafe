package w4;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import t4.q;
import u4.j;
import u4.y;

public final class o extends a {
    @Override  // com.google.android.gms.common.api.a
    public final h buildClient(Context context0, Looper looper0, j j0, Object object0, t4.h h0, q q0) {
        return new w4.q(context0, looper0, j0, ((y)object0), h0, q0);
    }
}

