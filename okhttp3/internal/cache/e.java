package okhttp3.internal.cache;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.D0;
import okhttp3.w0;

public final class e {
    public e(s s0) {
        super();
    }

    public final boolean isCacheable(D0 d00, w0 w00) {
        A.checkNotNullParameter(d00, "response");
        A.checkNotNullParameter(w00, "request");
        switch(d00.code()) {
            case 302: 
            case 307: {
                return D0.header$default(d00, "Expires", null, 2, null) != null || d00.cacheControl().maxAgeSeconds() != -1 || d00.cacheControl().isPublic() || d00.cacheControl().isPrivate() ? !d00.cacheControl().noStore() && !w00.cacheControl().noStore() : false;
            }
            case 200: 
            case 203: 
            case 204: 
            case 300: 
            case 301: 
            case 308: 
            case 404: 
            case 405: 
            case 410: 
            case 414: 
            case 501: {
                return !d00.cacheControl().noStore() && !w00.cacheControl().noStore();
            }
            default: {
                return false;
            }
        }
    }
}

