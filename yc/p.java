package yc;

import android.net.Uri;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p {
    public p(s s0) {
        super();
    }

    public final boolean isAcceptablePath(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        List list0 = uri0.getPathSegments();
        if(list0 == null) {
            return false;
        }
        Iterable iterable0 = r.access$getOCAFE_ACCEPTABLE_PATHS$p();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(list0.contains(((String)object0))) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return list0.isEmpty();
    }
}

