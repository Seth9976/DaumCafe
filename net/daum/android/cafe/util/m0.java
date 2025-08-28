package net.daum.android.cafe.util;

import N4.e;
import N4.j;
import U7.l;
import kotlin.jvm.internal.A;

public final class m0 implements e {
    public final l b;
    public final l c;

    public m0(l l0, l l1) {
        super();
        this.b = l0;
        this.c = l1;
    }

    @Override  // N4.e
    public final void onComplete(j j0) {
        A.checkNotNullParameter(j0, "it");
        boolean z = j0.isSuccessful();
        l l0 = this.b;
        if(!z) {
            l0.invoke(new Throwable("Fail to get token from Firebase"));
            return;
        }
        net.daum.android.cafe.util.PushManager.registerByFirebaseMessagingInstance.4.1 pushManager$registerByFirebaseMessagingInstance$4$10 = new net.daum.android.cafe.util.PushManager.registerByFirebaseMessagingInstance.4.1(((String)j0.getResult()), l0, this.c, null);
        kotlinx.coroutines.l.launch$default(PushManager.b, null, null, pushManager$registerByFirebaseMessagingInstance$4$10, 3, null);
    }
}

