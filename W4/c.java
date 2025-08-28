package w4;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import u4.j;

public final class c extends a {
    @Override  // com.google.android.gms.common.api.a
    public final h buildClient(Context context0, Looper looper0, j j0, Object object0, p p0, q q0) {
        e e0 = (e)object0;
        return new i(context0, looper0, j0, p0, q0);
    }
}

