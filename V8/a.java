package v8;

import kotlin.collections.S0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.n;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.p;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.types.K0;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

public final class a extends p {
    public a(i i0) {
        A.checkNotNullParameter(i0, "name");
        super(v8.i.INSTANCE.getErrorModule(), i0, Modality.OPEN, ClassKind.CLASS, h0.emptyList(), o0.NO_SOURCE, false, v.NO_LOCKS);
        n n0 = n.create(this, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), true, o0.NO_SOURCE);
        n0.initialize(h0.emptyList(), F.INTERNAL);
        A.checkNotNullExpressionValue(n0, "create(this, Annotations…          )\n            }");
        String s = n0.getName().toString();
        A.checkNotNullExpressionValue(s, "errorConstructor.name.toString()");
        f f0 = v8.i.createErrorScope(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, new String[]{s, ""});
        n0.setReturnType(new g(v8.i.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.ERROR_CLASS, new String[0]), f0, ErrorTypeKind.ERROR_CLASS, null, false, new String[0], 24, null));
        this.initialize(f0, S0.setOf(n0), n0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public o getMemberScope(K0 k00, k k0) {
        A.checkNotNullParameter(k00, "typeSubstitution");
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        String s = this.getName().toString();
        A.checkNotNullExpressionValue(s, "name.toString()");
        return v8.i.createErrorScope(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, new String[]{s, k00.toString()});
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.descriptors.f substitute(O0 o00) {
        A.checkNotNullParameter(o00, "substitutor");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.descriptors.n substitute(O0 o00) {
        return this.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.p
    public String toString() {
        String s = this.getName().asString();
        A.checkNotNullExpressionValue(s, "name.asString()");
        return s;
    }
}

