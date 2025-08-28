package androidx.room.driver;

import C1.l;
import C1.m;
import kotlin.jvm.internal.A;

public final class i implements m {
    public final j b;

    public i(j j0) {
        super();
        this.b = j0;
    }

    @Override  // C1.m
    public void bindTo(l l0) {
        A.checkNotNullParameter(l0, "statement");
        j j0 = this.b;
        int[] arr_v = j.access$getBindingTypes$p(j0);
        for(int v = 1; v < arr_v.length; ++v) {
            switch(j.access$getBindingTypes$p(j0)[v]) {
                case 1: {
                    l0.bindLong(v, j.access$getLongBindings$p(j0)[v]);
                    break;
                }
                case 2: {
                    l0.bindDouble(v, j.access$getDoubleBindings$p(j0)[v]);
                    break;
                }
                case 3: {
                    String s = j.access$getStringBindings$p(j0)[v];
                    A.checkNotNull(s);
                    l0.bindString(v, s);
                    break;
                }
                case 4: {
                    byte[] arr_b = j.access$getBlobBindings$p(j0)[v];
                    A.checkNotNull(arr_b);
                    l0.bindBlob(v, arr_b);
                    break;
                }
                case 5: {
                    l0.bindNull(v);
                }
            }
        }
    }

    @Override  // C1.m
    public int getArgCount() {
        return j.access$getBindingTypes$p(this.b).length;
    }

    @Override  // C1.m
    public String getSql() {
        return this.b.c;
    }
}

