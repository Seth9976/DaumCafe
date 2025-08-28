package g3;

import B.e;
import com.google.android.datatransport.runtime.backends.BackendResponse.Status;

public final class c extends i {
    public final BackendResponse.Status a;
    public final long b;

    public c(BackendResponse.Status backendResponse$Status0, long v) {
        super();
        if(backendResponse$Status0 == null) {
            throw new NullPointerException("Null status");
        }
        this.a = backendResponse$Status0;
        this.b = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof i) {
            BackendResponse.Status backendResponse$Status0 = ((i)object0).getStatus();
            if(this.a.equals(backendResponse$Status0)) {
                long v = ((i)object0).getNextRequestWaitMillis();
                return this.b == v;
            }
            return false;
        }
        return false;
    }

    @Override  // g3.i
    public long getNextRequestWaitMillis() {
        return this.b;
    }

    @Override  // g3.i
    public BackendResponse.Status getStatus() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ ((int)(this.b >>> 0x20 ^ this.b));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BackendResponse{status=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", nextRequestWaitMillis=");
        return e.n(this.b, "}", stringBuilder0);
    }
}

