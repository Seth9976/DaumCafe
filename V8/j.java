package v8;

import U7.l;
import androidx.compose.animation.j0;
import g8.b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;

public final class j extends f {
    public j(ErrorScopeKind errorScopeKind0, String[] arr_s) {
        A.checkNotNullParameter(errorScopeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        super(errorScopeKind0, ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    @Override  // v8.f
    public Set getClassifierNames() {
        throw new IllegalStateException();
    }

    @Override  // v8.f
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        throw new IllegalStateException(this.a + ", required name: " + i0);
    }

    @Override  // v8.f
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        throw new IllegalStateException(this.a);
    }

    @Override  // v8.f
    public Collection getContributedFunctions(i i0, b b0) {
        return this.getContributedFunctions(i0, b0);
    }

    @Override  // v8.f
    public Set getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        throw new IllegalStateException(this.a + ", required name: " + i0);
    }

    @Override  // v8.f
    public Collection getContributedVariables(i i0, b b0) {
        return this.getContributedVariables(i0, b0);
    }

    @Override  // v8.f
    public Set getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        throw new IllegalStateException(this.a + ", required name: " + i0);
    }

    @Override  // v8.f
    public Set getFunctionNames() {
        throw new IllegalStateException();
    }

    @Override  // v8.f
    public Set getVariableNames() {
        throw new IllegalStateException();
    }

    public Void recordLookup(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        throw new IllegalStateException();
    }

    @Override  // v8.f
    public void recordLookup(i i0, b b0) {
        this.recordLookup(i0, b0);
    }

    @Override  // v8.f
    public String toString() {
        return j0.q(new StringBuilder("ThrowingScope{"), this.a, '}');
    }
}

