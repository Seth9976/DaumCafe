package u4;

import java.util.ArrayList;

public final class q {
    public final ArrayList a;
    public final Object b;

    public q(Object object0) {
        super();
        s.checkNotNull(object0);
        this.b = object0;
        this.a = new ArrayList();
    }

    public q add(String s, Object object0) {
        s.checkNotNull(s);
        this.a.add(s + "=" + object0);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(100);
        stringBuilder0.append(this.b.getClass().getSimpleName());
        stringBuilder0.append('{');
        ArrayList arrayList0 = this.a;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append(((String)arrayList0.get(v1)));
            if(v1 < v - 1) {
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }
}

