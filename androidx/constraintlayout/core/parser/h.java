package androidx.constraintlayout.core.parser;

public final class h extends c {
    public h(char[] arr_c) {
        super(arr_c);
    }

    public static c allocate(char[] arr_c) {
        return new h(arr_c);
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof h) || !this.content().equals(((h)object0).content()) ? super.equals(object0) : true;
    }

    public static h from(String s) {
        h h0 = new h(s.toCharArray());
        h0.setStart(0L);
        h0.setEnd(((long)(s.length() - 1)));
        return h0;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toFormattedJSON(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        c.a(v, stringBuilder0);
        stringBuilder0.append("\'");
        stringBuilder0.append(this.content());
        stringBuilder0.append("\'");
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toJSON() {
        return "\'" + this.content() + "\'";
    }
}

