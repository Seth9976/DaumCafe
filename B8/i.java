package b8;

import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class i extends GivenFunctionsMemberScope {
    public i(E e0, e e1) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(e1, "containingClass");
        super(e0, e1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    public final List a() {
        f f0 = this.a;
        A.checkNotNull(f0, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        switch(h.$EnumSwitchMapping$0[((e)f0).getFunctionKind().ordinal()]) {
            case 1: {
                return f0.listOf(k.Factory.create(((e)f0), false));
            }
            case 2: {
                return f0.listOf(k.Factory.create(((e)f0), true));
            }
            default: {
                return h0.emptyList();
            }
        }
    }
}

