package U3;

import B.e;
import android.net.Uri;
import j4.T;

public final class i {
    public final String a;
    public int b;
    public final long length;
    public final long start;

    public i(String s, long v, long v1) {
        super();
        if(s == null) {
            s = "";
        }
        this.a = s;
        this.start = v;
        this.length = v1;
    }

    public i attemptMerge(i i0, String s) {
        String s1 = this.resolveUriString(s);
        if(i0 != null && s1.equals(i0.resolveUriString(s))) {
            long v = this.length;
            long v1 = -1L;
            if(v != -1L) {
                long v2 = this.start;
                if(v2 + v == i0.start) {
                    long v3 = i0.length;
                    if(v3 != -1L) {
                        v1 = v + v3;
                    }
                    return new i(s1, v2, v1);
                }
            }
            long v4 = i0.length;
            if(v4 != -1L) {
                long v5 = i0.start;
                if(v5 + v4 == this.start) {
                    if(v != -1L) {
                        v1 = v4 + v;
                    }
                    return new i(s1, v5, v1);
                }
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return i.class == class0 && (this.start == ((i)object0).start && this.length == ((i)object0).length && this.a.equals(((i)object0).a));
        }
        return false;
    }

    @Override
    public int hashCode() {
        if(this.b == 0) {
            this.b = this.a.hashCode() + ((0x20F + ((int)this.start)) * 0x1F + ((int)this.length)) * 0x1F;
        }
        return this.b;
    }

    public Uri resolveUri(String s) {
        return T.resolveToUri(s, this.a);
    }

    public String resolveUriString(String s) {
        return T.resolve(s, this.a);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RangedUri(referenceUri=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", start=");
        stringBuilder0.append(this.start);
        stringBuilder0.append(", length=");
        return e.n(this.length, ")", stringBuilder0);
    }
}

