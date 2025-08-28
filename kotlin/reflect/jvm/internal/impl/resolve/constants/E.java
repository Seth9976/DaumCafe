package kotlin.reflect.jvm.internal.impl.resolve.constants;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class e extends s {
    public e(char c) {
        super(Character.valueOf(c));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        return this.getType(u0);
    }

    public T getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        T t0 = u0.getBuiltIns().getCharType();
        A.checkNotNullExpressionValue(t0, "module.builtIns.charType");
        return t0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public String toString() {
        Integer integer0 = (int)((Character)this.getValue()).charValue();
        int v = ((Character)this.getValue()).charValue();
        switch(v) {
            case 8: {
                return j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, "\\b"});
            }
            case 9: {
                return j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, "\\t"});
            }
            case 10: {
                return j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, "\\n"});
            }
            case 12: {
                return j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, "\\f"});
            }
            case 13: {
                return j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, "\\r"});
            }
            default: {
                int v1 = (byte)Character.getType(((char)v));
                return v1 == 0 || v1 == 13 || (v1 == 14 || v1 == 15 || v1 == 16 || v1 == 18 || v1 == 19) ? j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, "?"}) : j0.n(2, "\\u%04X (\'%s\')", "format(this, *args)", new Object[]{integer0, String.valueOf(((char)v))});
            }
        }
    }
}

