package e3;

import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public final class l extends v {
    public final List a;

    public l(List list0) {
        super();
        if(list0 == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.a = list0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof v) {
            List list0 = ((v)object0).getLogRequests();
            return this.a.equals(list0);
        }
        return false;
    }

    @Override  // e3.v
    public List getLogRequests() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("BatchedLogRequest{logRequests="), this.a, "}");
    }
}

