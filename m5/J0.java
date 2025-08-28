package M5;

import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public final class j0 extends j1 {
    public final String a;
    public final int b;
    public final List c;

    public j0(String s, int v, List list0) {
        super();
        this.a = s;
        this.b = v;
        this.c = list0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof j1) {
            String s = ((j1)object0).getName();
            if(this.a.equals(s)) {
                int v = ((j1)object0).getImportance();
                if(this.b == v) {
                    List list0 = ((j1)object0).getFrames();
                    return this.c.equals(list0);
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.j1
    public List getFrames() {
        return this.c;
    }

    @Override  // M5.j1
    public int getImportance() {
        return this.b;
    }

    @Override  // M5.j1
    public String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b) * 1000003 ^ this.c.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Thread{name=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", importance=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", frames=");
        return d.d(stringBuilder0, this.c, "}");
    }
}

