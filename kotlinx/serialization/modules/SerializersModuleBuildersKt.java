package kotlinx.serialization.modules;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public abstract class SerializersModuleBuildersKt {
    public static final f EmptySerializersModule() {
        return j.getEmptySerializersModule();
    }

    public static final f SerializersModule(l l0) {
        A.checkNotNullParameter(l0, "builderAction");
        g g0 = new g();
        l0.invoke(g0);
        return g0.build();
    }

    public static final void contextual(g g0, b b0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(b0, "serializer");
        A.reifiedOperationMarker(4, "T");
        g0.contextual(G.getOrCreateKotlinClass(Object.class), b0);
    }

    public static final void polymorphic(g g0, d d0, b b0, l l0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "builderAction");
        kotlinx.serialization.modules.d d1 = new kotlinx.serialization.modules.d(d0, b0);
        l0.invoke(d1);
        d1.buildTo(g0);
    }

    public static void polymorphic$default(g g0, d d0, b b0, l l0, int v, Object object0) {
        if((v & 2) != 0) {
            b0 = null;
        }
        if((v & 4) != 0) {
            l0 = kotlinx.serialization.modules.SerializersModuleBuildersKt.polymorphic.1.INSTANCE;
        }
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "builderAction");
        kotlinx.serialization.modules.d d1 = new kotlinx.serialization.modules.d(d0, b0);
        l0.invoke(d1);
        d1.buildTo(g0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Base", "Lkotlinx/serialization/modules/d;", "Lkotlin/L;", "invoke", "(Lkotlinx/serialization/modules/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class kotlinx.serialization.modules.SerializersModuleBuildersKt.polymorphic.1 extends Lambda implements l {
            public static final kotlinx.serialization.modules.SerializersModuleBuildersKt.polymorphic.1 INSTANCE;

            static {
                kotlinx.serialization.modules.SerializersModuleBuildersKt.polymorphic.1.INSTANCE = new kotlinx.serialization.modules.SerializersModuleBuildersKt.polymorphic.1();
            }

            public kotlinx.serialization.modules.SerializersModuleBuildersKt.polymorphic.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((kotlinx.serialization.modules.d)object0));
                return L.INSTANCE;
            }

            public final void invoke(kotlinx.serialization.modules.d d0) {
                A.checkNotNullParameter(d0, "$this$null");
            }
        }

    }

    public static final f serializersModuleOf(d d0, b b0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(b0, "serializer");
        g g0 = new g();
        g0.contextual(d0, b0);
        return g0.build();
    }

    public static final f serializersModuleOf(b b0) {
        A.checkNotNullParameter(b0, "serializer");
        A.reifiedOperationMarker(4, "T");
        return SerializersModuleBuildersKt.serializersModuleOf(G.getOrCreateKotlinClass(Object.class), b0);
    }
}

