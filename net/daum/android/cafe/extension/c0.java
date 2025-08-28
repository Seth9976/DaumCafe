package net.daum.android.cafe.extension;

import android.os.Bundle;
import androidx.lifecycle.r0;
import java.util.Set;
import kotlin.jvm.internal.A;

public abstract class c0 {
    public static final void updateHandleToBundle(Q q0, Bundle bundle0) {
        A.checkNotNullParameter(q0, "<this>");
        if(bundle0 != null) {
            Set set0 = bundle0.keySet();
            if(set0 != null) {
                for(Object object0: set0) {
                    Object object1 = bundle0.get(((String)object0));
                    r0 r00 = q0.getHandle();
                    A.checkNotNull(((String)object0));
                    r00.set(((String)object0), object1);
                }
            }
        }
    }
}

