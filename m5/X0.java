package M5;

import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public final class x0 extends y1 {
    public final List a;

    public x0(List list0) {
        super();
        this.a = list0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof y1) {
            List list0 = ((y1)object0).getRolloutAssignments();
            return this.a.equals(list0);
        }
        return false;
    }

    @Override  // M5.y1
    public List getRolloutAssignments() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("RolloutsState{rolloutAssignments="), this.a, "}");
    }
}

