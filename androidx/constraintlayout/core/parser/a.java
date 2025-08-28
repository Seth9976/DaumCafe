package androidx.constraintlayout.core.parser;

public final class a extends b {
    public a(char[] arr_c) {
        super(arr_c);
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public static c allocate(char[] arr_c) {
        return new a(arr_c);
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toFormattedJSON(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = this.toJSON();
        if(v1 <= 0 && s.length() + v < 80) {
            stringBuilder0.append(s);
            return stringBuilder0.toString();
        }
        stringBuilder0.append("[\n");
        boolean z = true;
        for(Object object0: this.g) {
            if(z) {
                z = false;
            }
            else {
                stringBuilder0.append(",\n");
            }
            c.a(v + 2, stringBuilder0);
            stringBuilder0.append(((c)object0).toFormattedJSON(v + 2, v1 - 1));
        }
        stringBuilder0.append("\n");
        c.a(v, stringBuilder0);
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toJSON() {
        StringBuilder stringBuilder0 = new StringBuilder("[");
        boolean z = true;
        for(int v = 0; v < this.g.size(); ++v) {
            if(z) {
                z = false;
            }
            else {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(((c)this.g.get(v)).toJSON());
        }
        return stringBuilder0 + "]";
    }
}

