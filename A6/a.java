package a6;

import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public final class a extends i {
    public final String a;
    public final List b;

    public a(String s, List list0) {
        super();
        if(s == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.a = s;
        if(list0 == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.b = list0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof i) {
            String s = ((i)object0).getUserAgent();
            if(this.a.equals(s)) {
                List list0 = ((i)object0).getUsedDates();
                return this.b.equals(list0);
            }
            return false;
        }
        return false;
    }

    @Override  // a6.i
    public List getUsedDates() {
        return this.b;
    }

    @Override  // a6.i
    public String getUserAgent() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HeartBeatResult{userAgent=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", usedDates=");
        return d.d(stringBuilder0, this.b, "}");
    }
}

