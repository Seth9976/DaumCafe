package v8;

import U7.l;
import androidx.compose.animation.j0;
import g8.b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;

public class f implements o {
    public final String a;

    public f(ErrorScopeKind errorScopeKind0, String[] arr_s) {
        A.checkNotNullParameter(errorScopeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        super();
        Object[] arr_object = Arrays.copyOf(arr_s, arr_s.length);
        this.a = j0.n(arr_object.length, errorScopeKind0.getDebugMessage(), "format(this, *args)", arr_object);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getClassifierNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        Object[] arr_object = Arrays.copyOf(new Object[]{i0}, 1);
        String s = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), arr_object);
        A.checkNotNullExpressionValue(s, "format(this, *args)");
        i i1 = i.special(s);
        A.checkNotNullExpressionValue(i1, "special(ErrorEntity.ERRO…S.debugText.format(name))");
        return new a(i1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedFunctions(i i0, b b0) {
        return this.getContributedFunctions(i0, b0);
    }

    public Set getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return S0.setOf(new c(v8.i.INSTANCE.getErrorClass()));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedVariables(i i0, b b0) {
        return this.getContributedVariables(i0, b0);
    }

    public Set getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return v8.i.INSTANCE.getErrorPropertyGroup();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getFunctionNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getVariableNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public void recordLookup(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("ErrorScope{"), this.a, '}');
    }
}

