package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public final class g extends b implements Iterable {
    public g(char[] arr_c) {
        super(arr_c);
    }

    public static g allocate(char[] arr_c) {
        return new g(arr_c);
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public b clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public c clone() {
        return this.clone();
    }

    public g clone() {
        return (g)super.clone();
    }

    @Override  // androidx.constraintlayout.core.parser.b
    public Object clone() {
        return this.clone();
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        iterator0.c = 0;
        iterator0.b = this;
        return iterator0;
    }

    public String toFormattedJSON() {
        return this.toFormattedJSON(0, 0);
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder("");
        stringBuilder0.append("{\n");
        boolean z = true;
        for(Object object0: this.g) {
            if(z) {
                z = false;
            }
            else {
                stringBuilder0.append(",\n");
            }
            stringBuilder0.append(((c)object0).toFormattedJSON(v + 2, v1 - 1));
        }
        stringBuilder0.append("\n");
        c.a(v, stringBuilder0);
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        StringBuilder stringBuilder0 = new StringBuilder("{ ");
        boolean z = true;
        for(Object object0: this.g) {
            if(z) {
                z = false;
            }
            else {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(((c)object0).toJSON());
        }
        stringBuilder0.append(" }");
        return stringBuilder0.toString();
    }
}

