package f3;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

public final class n extends E {
    public final String a;
    public final byte[] b;
    public final Priority c;

    public n(String s, byte[] arr_b, Priority priority0) {
        super();
        this.a = s;
        this.b = arr_b;
        this.c = priority0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof E) {
            String s = ((E)object0).getBackendName();
            if(this.a.equals(s)) {
                byte[] arr_b = ((E)object0) instanceof n ? ((n)(((E)object0))).b : ((E)object0).getExtras();
                if(Arrays.equals(this.b, arr_b)) {
                    Priority priority0 = ((E)object0).getPriority();
                    return this.c.equals(priority0);
                }
            }
            return false;
        }
        return false;
    }

    @Override  // f3.E
    public String getBackendName() {
        return this.a;
    }

    @Override  // f3.E
    public byte[] getExtras() {
        return this.b;
    }

    @Override  // f3.E
    public Priority getPriority() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.b);
        return ((this.a.hashCode() ^ 1000003) * 1000003 ^ v) * 1000003 ^ this.c.hashCode();
    }
}

