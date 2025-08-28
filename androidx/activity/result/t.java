package androidx.activity.result;

import j.f;
import j.j;
import kotlin.jvm.internal.A;

public abstract class t {
    public static final s PickVisualMediaRequest(j j0) {
        A.checkNotNullParameter(j0, "mediaType");
        return new r().setMediaType(j0).build();
    }

    public static s PickVisualMediaRequest$default(j j0, int v, Object object0) {
        if((v & 1) != 0) {
            j0 = f.INSTANCE;
        }
        return t.PickVisualMediaRequest(j0);
    }
}

