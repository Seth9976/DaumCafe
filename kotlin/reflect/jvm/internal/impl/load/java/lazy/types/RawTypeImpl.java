package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.checker.h;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.checker.q;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class RawTypeImpl extends E implements S {
    public RawTypeImpl(T t0, T t1) {
        A.checkNotNullParameter(t0, "lowerBound");
        A.checkNotNullParameter(t1, "upperBound");
        super(t0, t1);
        ((q)h.DEFAULT).isSubtypeOf(t0, t1);
    }

    public static final ArrayList a(i i0, T t0) {
        Iterable iterable0 = t0.getArguments();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(i0.renderTypeProjection(((E0)object0)));
        }
        return arrayList0;
    }

    public static final String b(String s, String s1) {
        return kotlin.text.T.contains$default(s, '<', false, 2, null) ? kotlin.text.T.substringBefore$default(s, '<', null, 2, null) + '<' + s1 + '>' + kotlin.text.T.substringAfterLast$default(s, '>', null, 2, null) : s;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public T getDelegate() {
        return this.getLowerBound();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public o getMemberScope() {
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = this.getConstructor().getDeclarationDescriptor();
        f f0 = h0 instanceof f ? ((f)h0) : null;
        if(f0 == null) {
            throw new IllegalStateException(("Incorrect classifier: " + this.getConstructor().getDeclarationDescriptor()).toString());
        }
        o o0 = f0.getMemberScope(new kotlin.reflect.jvm.internal.impl.load.java.lazy.types.h(null, 1, null));
        A.checkNotNullExpressionValue(o0, "classDescriptor.getMemberScope(RawSubstitution())");
        return o0;
    }

    public RawTypeImpl makeNullableAsSpecified(boolean z) {
        return new RawTypeImpl(this.getLowerBound().makeNullableAsSpecified(z), this.getUpperBound().makeNullableAsSpecified(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    public E refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        L l0 = k0.refineType(this.getLowerBound());
        A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        L l1 = k0.refineType(this.getUpperBound());
        A.checkNotNull(l1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawTypeImpl(((T)l0), ((T)l1));  // 初始化器: Lkotlin/reflect/jvm/internal/impl/types/E;-><init>(Lkotlin/reflect/jvm/internal/impl/types/T;Lkotlin/reflect/jvm/internal/impl/types/T;)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public String render(i i0, kotlin.reflect.jvm.internal.impl.renderer.o o0) {
        A.checkNotNullParameter(i0, "renderer");
        A.checkNotNullParameter(o0, "options");
        String s = i0.renderType(this.getLowerBound());
        String s1 = i0.renderType(this.getUpperBound());
        if(o0.getDebugMode()) {
            return "raw (" + s + ".." + s1 + ')';
        }
        if(this.getUpperBound().getArguments().isEmpty()) {
            return i0.renderFlexibleType(s, s1, TypeUtilsKt.getBuiltIns(this));
        }
        ArrayList arrayList0 = RawTypeImpl.a(i0, this.getLowerBound());
        ArrayList arrayList1 = RawTypeImpl.a(i0, this.getUpperBound());
        String s2 = s0.joinToString$default(arrayList0, ", ", null, null, 0, null, kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl.render.newArgs.1.INSTANCE, 30, null);
        Iterable iterable0 = s0.zip(arrayList0, arrayList1);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                String s3 = (String)((Pair)object0).getSecond();
                if(!A.areEqual(((String)((Pair)object0).getFirst()), kotlin.text.T.removePrefix(s3, "out ")) && !A.areEqual(s3, "*")) {
                    goto label_20;
                }
            }
        }
        s1 = RawTypeImpl.b(s1, s2);
    label_20:
        String s4 = RawTypeImpl.b(s, s2);
        return A.areEqual(s4, s1) ? s4 : i0.renderFlexibleType(s4, s1, TypeUtilsKt.getBuiltIns(this));

        final class kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl.render.newArgs.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl.render.newArgs.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl.render.newArgs.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl.render.newArgs.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl.render.newArgs.1() {
                super(1);
            }

            public final CharSequence invoke(String s) {
                A.checkNotNullParameter(s, "it");
                return "(raw) " + s;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((String)object0));
            }
        }

    }

    public RawTypeImpl replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new RawTypeImpl(this.getLowerBound().replaceAttributes(m00), this.getUpperBound().replaceAttributes(m00));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }
}

