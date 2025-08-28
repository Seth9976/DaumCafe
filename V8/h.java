package v8;

import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.g;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class h implements x0 {
    public final ErrorTypeKind a;
    public final String[] b;
    public final String c;

    public h(ErrorTypeKind errorTypeKind0, String[] arr_s) {
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        super();
        this.a = errorTypeKind0;
        this.b = arr_s;
        Object[] arr_object = Arrays.copyOf(arr_s, arr_s.length);
        Object[] arr_object1 = {j0.n(arr_object.length, errorTypeKind0.getDebugMessage(), "format(this, *args)", arr_object)};
        this.c = j0.n(1, ErrorEntity.ERROR_TYPE.getDebugText(), "format(this, *args)", arr_object1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public n getBuiltIns() {
        return g.Companion.getInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public kotlin.reflect.jvm.internal.impl.descriptors.h getDeclarationDescriptor() {
        return i.INSTANCE.getErrorClass();
    }

    public final ErrorTypeKind getKind() {
        return this.a;
    }

    public final String getParam(int v) {
        return this.b[v];
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public List getParameters() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public Collection getSupertypes() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public boolean isDenotable() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    public x0 refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }

    @Override
    public String toString() {
        return this.c;
    }
}

