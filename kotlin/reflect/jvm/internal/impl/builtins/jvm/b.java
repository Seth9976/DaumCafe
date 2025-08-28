package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class b extends GivenFunctionsMemberScope {
    public static final a Companion;
    public static final i d;

    static {
        b.Companion = new a(null);
        i i0 = i.identifier("clone");
        A.checkNotNullExpressionValue(i0, "identifier(\"clone\")");
        b.d = i0;
    }

    public b(E e0, f f0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(f0, "containingClass");
        super(e0, f0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    public final List a() {
        b0 b00 = b0.create(this.a, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), b.d, CallableMemberDescriptor.Kind.DECLARATION, o0.NO_SOURCE);
        b00.initialize(null, this.a.getThisAsReceiverParameter(), h0.emptyList(), h0.emptyList(), h0.emptyList(), DescriptorUtilsKt.getBuiltIns(this.a).getAnyType(), Modality.OPEN, F.PROTECTED);
        return f0.listOf(b00);
    }

    public static final i access$getCLONE_NAME$cp() {
        return b.d;
    }
}

