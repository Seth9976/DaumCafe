package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.t;

public final class j extends g {
    public final c b;
    public final i c;

    public j(c c0, i i0) {
        A.checkNotNullParameter(c0, "enumClassId");
        A.checkNotNullParameter(i0, "enumEntryName");
        super(t.to(c0, i0));
        this.b = c0;
        this.c = i0;
    }

    public final i getEnumEntryName() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        c c0 = this.b;
        f f0 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, c0);
        L l0 = null;
        if(f0 != null) {
            if(!kotlin.reflect.jvm.internal.impl.resolve.f.isEnumClass(f0)) {
                f0 = null;
            }
            if(f0 != null) {
                l0 = f0.getDefaultType();
            }
        }
        if(l0 == null) {
            String s = c0.toString();
            A.checkNotNullExpressionValue(s, "enumClassId.toString()");
            String s1 = this.c.toString();
            A.checkNotNullExpressionValue(s1, "enumEntryName.toString()");
            return v8.i.createErrorType(ErrorTypeKind.ERROR_ENUM_TYPE, new String[]{s, s1});
        }
        return l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public String toString() {
        return this.b.getShortClassName() + '.' + this.c;
    }
}

