package androidx.constraintlayout.core.parser;

import java.util.ArrayList;
import java.util.Objects;

public final class d extends b {
    public static final ArrayList h;

    static {
        ArrayList arrayList0 = new ArrayList();
        d.h = arrayList0;
        arrayList0.add("ConstraintSets");
        arrayList0.add("Variables");
        arrayList0.add("Generate");
        arrayList0.add("Transitions");
        arrayList0.add("KeyFrames");
        arrayList0.add("KeyAttributes");
        arrayList0.add("KeyPositions");
        arrayList0.add("KeyCycles");
    }

    public d(char[] arr_c) {
        super(arr_c);
    }

    public static c allocate(String s, c c0) {
        c c1 = new d(s.toCharArray());
        c1.setStart(0L);
        c1.setEnd(((long)(s.length() - 1)));
        ((d)c1).set(c0);
        return c1;
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public static c allocate(char[] arr_c) {
        return new d(arr_c);
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof d) || Objects.equals(this.getName(), ((d)object0).getName()) ? super.equals(object0) : false;
    }

    public String getName() {
        return this.content();
    }

    public c getValue() {
        return this.g.size() <= 0 ? null : ((c)this.g.get(0));
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public int hashCode() {
        return super.hashCode();
    }

    public void set(c c0) {
        if(this.g.size() > 0) {
            this.g.set(0, c0);
            return;
        }
        this.g.add(c0);
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toFormattedJSON(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder("");
        c.a(v, stringBuilder0);
        String s = this.content();
        if(this.g.size() > 0) {
            stringBuilder0.append(s);
            stringBuilder0.append(": ");
            if(d.h.contains(s)) {
                v1 = 3;
            }
            if(v1 > 0) {
                stringBuilder0.append(((c)this.g.get(0)).toFormattedJSON(v, v1 - 1));
                return stringBuilder0.toString();
            }
            String s1 = ((c)this.g.get(0)).toJSON();
            if(s1.length() + v < 80) {
                stringBuilder0.append(s1);
                return stringBuilder0.toString();
            }
            stringBuilder0.append(((c)this.g.get(0)).toFormattedJSON(v, v1 - 1));
            return stringBuilder0.toString();
        }
        return s + ": <> ";
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toJSON() {
        return this.g.size() <= 0 ? "" + this.content() + ": <> " : "" + this.content() + ": " + ((c)this.g.get(0)).toJSON();
    }
}

