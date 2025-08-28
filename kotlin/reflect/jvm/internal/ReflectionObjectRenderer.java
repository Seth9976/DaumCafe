package kotlin.reflect.jvm.internal;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class ReflectionObjectRenderer {
    public static final ReflectionObjectRenderer INSTANCE;
    public static final i a;

    static {
        ReflectionObjectRenderer.INSTANCE = new ReflectionObjectRenderer();  // 初始化器: Ljava/lang/Object;-><init>()V
        ReflectionObjectRenderer.a = i.FQ_NAMES_IN_TYPES;
    }

    public final void a(StringBuilder stringBuilder0, c c0) {
        k0 k00 = Z.getInstanceReceiverParameter(c0);
        k0 k01 = c0.getExtensionReceiverParameter();
        if(k00 != null) {
            L l0 = ((g)k00).getType();
            A.checkNotNullExpressionValue(l0, "receiver.type");
            stringBuilder0.append(this.renderType(l0));
            stringBuilder0.append(".");
        }
        boolean z = k00 != null && k01 != null;
        if(z) {
            stringBuilder0.append("(");
        }
        if(k01 != null) {
            L l1 = ((g)k01).getType();
            A.checkNotNullExpressionValue(l1, "receiver.type");
            stringBuilder0.append(this.renderType(l1));
            stringBuilder0.append(".");
        }
        if(z) {
            stringBuilder0.append(")");
        }
    }

    public final String renderFunction(kotlin.reflect.jvm.internal.impl.descriptors.L l0) {
        A.checkNotNullParameter(l0, "descriptor");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("fun ");
        ReflectionObjectRenderer.INSTANCE.a(stringBuilder0, l0);
        kotlin.reflect.jvm.internal.impl.name.i i0 = ((r)l0).getName();
        A.checkNotNullExpressionValue(i0, "descriptor.name");
        stringBuilder0.append(ReflectionObjectRenderer.a.renderName(i0, true));
        List list0 = l0.getValueParameters();
        A.checkNotNullExpressionValue(list0, "descriptor.valueParameters");
        s0.joinTo$default(list0, stringBuilder0, ", ", "(", ")", 0, null, kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderFunction.1.1.INSTANCE, 0x30, null);
        stringBuilder0.append(": ");
        L l1 = l0.getReturnType();
        A.checkNotNull(l1);
        stringBuilder0.append(ReflectionObjectRenderer.INSTANCE.renderType(l1));
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/z0;", "kotlin.jvm.PlatformType", "it", "", "invoke", "(Lkotlin/reflect/jvm/internal/impl/descriptors/z0;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderFunction.1.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderFunction.1.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderFunction.1.1.INSTANCE = new kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderFunction.1.1();
            }

            public kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderFunction.1.1() {
                super(1);
            }

            public final CharSequence invoke(z0 z00) {
                L l0 = ((j0)z00).getType();
                A.checkNotNullExpressionValue(l0, "it.type");
                return ReflectionObjectRenderer.INSTANCE.renderType(l0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((z0)object0));
            }
        }

    }

    public final String renderLambda(kotlin.reflect.jvm.internal.impl.descriptors.L l0) {
        A.checkNotNullParameter(l0, "invoke");
        StringBuilder stringBuilder0 = new StringBuilder();
        ReflectionObjectRenderer.INSTANCE.a(stringBuilder0, l0);
        List list0 = l0.getValueParameters();
        A.checkNotNullExpressionValue(list0, "invoke.valueParameters");
        s0.joinTo$default(list0, stringBuilder0, ", ", "(", ")", 0, null, kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderLambda.1.1.INSTANCE, 0x30, null);
        stringBuilder0.append(" -> ");
        L l1 = l0.getReturnType();
        A.checkNotNull(l1);
        stringBuilder0.append(ReflectionObjectRenderer.INSTANCE.renderType(l1));
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/z0;", "kotlin.jvm.PlatformType", "it", "", "invoke", "(Lkotlin/reflect/jvm/internal/impl/descriptors/z0;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderLambda.1.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderLambda.1.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderLambda.1.1.INSTANCE = new kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderLambda.1.1();
            }

            public kotlin.reflect.jvm.internal.ReflectionObjectRenderer.renderLambda.1.1() {
                super(1);
            }

            public final CharSequence invoke(z0 z00) {
                L l0 = ((j0)z00).getType();
                A.checkNotNullExpressionValue(l0, "it.type");
                return ReflectionObjectRenderer.INSTANCE.renderType(l0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((z0)object0));
            }
        }

    }

    public final String renderParameter(KParameterImpl kParameterImpl0) {
        String s;
        A.checkNotNullParameter(kParameterImpl0, "parameter");
        StringBuilder stringBuilder0 = new StringBuilder();
        switch(T.$EnumSwitchMapping$0[kParameterImpl0.getKind().ordinal()]) {
            case 1: {
                stringBuilder0.append("extension receiver parameter");
                break;
            }
            case 2: {
                stringBuilder0.append("instance parameter");
                break;
            }
            case 3: {
                stringBuilder0.append("parameter #" + kParameterImpl0.getIndex() + ' ' + kParameterImpl0.getName());
            }
        }
        stringBuilder0.append(" of ");
        ReflectionObjectRenderer reflectionObjectRenderer0 = ReflectionObjectRenderer.INSTANCE;
        c c0 = kParameterImpl0.getCallable().getDescriptor();
        reflectionObjectRenderer0.getClass();
        if(c0 instanceof h0) {
            s = reflectionObjectRenderer0.renderProperty(((h0)c0));
        }
        else if(c0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L) {
            s = reflectionObjectRenderer0.renderFunction(((kotlin.reflect.jvm.internal.impl.descriptors.L)c0));
        }
        else {
            throw new IllegalStateException(("Illegal callable: " + c0).toString());
        }
        stringBuilder0.append(s);
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }

    public final String renderProperty(h0 h00) {
        A.checkNotNullParameter(h00, "descriptor");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append((h00.isVar() ? "var " : "val "));
        ReflectionObjectRenderer.INSTANCE.a(stringBuilder0, h00);
        kotlin.reflect.jvm.internal.impl.name.i i0 = h00.getName();
        A.checkNotNullExpressionValue(i0, "descriptor.name");
        stringBuilder0.append(ReflectionObjectRenderer.a.renderName(i0, true));
        stringBuilder0.append(": ");
        L l0 = h00.getType();
        A.checkNotNullExpressionValue(l0, "descriptor.type");
        stringBuilder0.append(ReflectionObjectRenderer.INSTANCE.renderType(l0));
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final String renderType(L l0) {
        A.checkNotNullParameter(l0, "type");
        return ReflectionObjectRenderer.a.renderType(l0);
    }
}

