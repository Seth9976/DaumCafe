package V0;

import android.os.Build.VERSION;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.z;

public final class j extends s {
    public final k a;

    public j(k k0) {
        this.a = k0;
        super();
    }

    @Override  // V0.s
    public void onFailed(Throwable throwable0) {
        this.a.a.b(throwable0);
    }

    @Override  // V0.s
    public void onLoaded(U u0) {
        k k0 = this.a;
        if(u0 == null) {
            IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException("metadataRepo cannot be null");
            k0.a.b(illegalArgumentException0);
            return;
        }
        k0.c = u0;
        U u1 = k0.c;
        Set set0 = Build.VERSION.SDK_INT < 34 ? z.r() : A.a();
        k0.b = new G(u1, k0.a.g, k0.a.n, k0.a.i, k0.a.j, set0);
        u u2 = k0.a;
        u2.getClass();
        ArrayList arrayList0 = new ArrayList();
        u2.a.writeLock().lock();
        try {
            u2.c = 1;
            arrayList0.addAll(u2.b);
            u2.b.clear();
        }
        catch(Throwable throwable0) {
            u2.a.writeLock().unlock();
            throw throwable0;
        }
        u2.a.writeLock().unlock();
        q q0 = new q(arrayList0, u2.c, null);
        u2.d.post(q0);
    }
}

