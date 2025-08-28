package q2;

import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class e {
    public static final e COMPOSITION;
    public final List a;
    public f b;

    static {
        e.COMPOSITION = new e(new String[]{"COMPOSITION"});
    }

    public e(e e0) {
        super();
        this.a = new ArrayList(e0.a);
        this.b = e0.b;
    }

    public e(String[] arr_s) {
        super();
        this.a = Arrays.asList(arr_s);
    }

    public e addKey(String s) {
        e e0 = new e(this);
        e0.a.add(s);
        return e0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(e.class != class0 || !this.a.equals(((e)object0).a)) {
                return false;
            }
            f f0 = this.b;
            f f1 = ((e)object0).b;
            return f0 == null ? f1 == null : f0.equals(f1);
        }
        return false;
    }

    public boolean fullyResolvesTo(String s, int v) {
        List list0 = this.a;
        if(v >= list0.size()) {
            return false;
        }
        boolean z = v == list0.size() - 1;
        String s1 = (String)list0.get(v);
        if(!s1.equals("**")) {
            return (z || v == list0.size() - 2 && ((String)j0.l(1, list0)).equals("**")) && (s1.equals(s) || s1.equals("*"));
        }
        if(!z && ((String)list0.get(v + 1)).equals(s)) {
            return v == list0.size() - 2 || v == list0.size() - 3 && ((String)j0.l(1, list0)).equals("**");
        }
        if(z) {
            return true;
        }
        return v + 1 >= list0.size() - 1 ? ((String)list0.get(v + 1)).equals(s) : false;
    }

    public f getResolvedElement() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? v * 0x1F : v * 0x1F + this.b.hashCode();
    }

    public int incrementDepthBy(String s, int v) {
        if("__container".equals(s)) {
            return 0;
        }
        List list0 = this.a;
        if(!((String)list0.get(v)).equals("**")) {
            return 1;
        }
        if(v == list0.size() - 1) {
            return 0;
        }
        return ((String)list0.get(v + 1)).equals(s) ? 2 : 0;
    }

    public String keysToString() {
        return this.a.toString();
    }

    public boolean matches(String s, int v) {
        if("__container".equals(s)) {
            return true;
        }
        return v < this.a.size() ? ((String)this.a.get(v)).equals(s) || ((String)this.a.get(v)).equals("**") || ((String)this.a.get(v)).equals("*") : false;
    }

    // 去混淆评级： 低(30)
    public boolean propagateToChildren(String s, int v) {
        return "__container".equals(s) ? true : v < this.a.size() - 1 || ((String)this.a.get(v)).equals("**");
    }

    public e resolve(f f0) {
        e e0 = new e(this);
        e0.b = f0;
        return e0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KeyPath{keys=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(",resolved=");
        return this.b == null ? B.e.s(stringBuilder0, false, '}') : B.e.s(stringBuilder0, true, '}');
    }
}

