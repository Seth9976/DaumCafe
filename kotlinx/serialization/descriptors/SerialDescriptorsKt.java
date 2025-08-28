package kotlinx.serialization.descriptors;

import B.e;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.T;
import kotlinx.serialization.internal.A0;
import kotlinx.serialization.internal.C0;
import kotlinx.serialization.internal.I;
import kotlinx.serialization.internal.K;
import kotlinx.serialization.j;

public abstract class SerialDescriptorsKt {
    public static final r PrimitiveSerialDescriptor(String s, p p0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(p0, "kind");
        if(T.isBlank(s)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return A0.PrimitiveDescriptorSafe(s, p0);
    }

    public static final r SerialDescriptor(String s, r r0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(r0, "original");
        if(T.isBlank(s)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if(r0.getKind() instanceof p) {
            throw new IllegalArgumentException("For primitive descriptors please use \'PrimitiveSerialDescriptor\' instead");
        }
        if(!A.areEqual(s, r0.getSerialName())) {
            return new F(s, r0);
        }
        StringBuilder stringBuilder0 = e.y("The name of the wrapped descriptor (", s, ") cannot be the same as the name of the original descriptor (");
        stringBuilder0.append(r0.getSerialName());
        stringBuilder0.append(')');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static final r buildClassSerialDescriptor(String s, r[] arr_r, l l0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(arr_r, "typeParameters");
        A.checkNotNullParameter(l0, "builderAction");
        if(T.isBlank(s)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a a0 = new a(s);
        l0.invoke(a0);
        List list0 = b0.toList(arr_r);
        return new SerialDescriptorImpl(s, kotlinx.serialization.descriptors.A.INSTANCE, a0.getElementNames$kotlinx_serialization_core().size(), list0, a0);
    }

    public static r buildClassSerialDescriptor$default(String s, r[] arr_r, l l0, int v, Object object0) {
        if((v & 4) != 0) {
            l0 = kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor.1.INSTANCE;
        }
        return SerialDescriptorsKt.buildClassSerialDescriptor(s, arr_r, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/serialization/descriptors/a;", "Lkotlin/L;", "invoke", "(Lkotlinx/serialization/descriptors/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor.1 extends Lambda implements l {
            public static final kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor.1 INSTANCE;

            static {
                kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor.1.INSTANCE = new kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor.1();
            }

            public kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                A.checkNotNullParameter(a0, "$this$null");
            }
        }

    }

    public static final r buildSerialDescriptor(String s, z z0, r[] arr_r, l l0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(z0, "kind");
        A.checkNotNullParameter(arr_r, "typeParameters");
        A.checkNotNullParameter(l0, "builder");
        if(T.isBlank(s)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if(A.areEqual(z0, kotlinx.serialization.descriptors.A.INSTANCE)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use \'buildClassSerialDescriptor\' instead");
        }
        a a0 = new a(s);
        l0.invoke(a0);
        return new SerialDescriptorImpl(s, z0, a0.getElementNames$kotlinx_serialization_core().size(), b0.toList(arr_r), a0);
    }

    public static r buildSerialDescriptor$default(String s, z z0, r[] arr_r, l l0, int v, Object object0) {
        if((v & 8) != 0) {
            l0 = kotlinx.serialization.descriptors.SerialDescriptorsKt.buildSerialDescriptor.1.INSTANCE;
        }
        return SerialDescriptorsKt.buildSerialDescriptor(s, z0, arr_r, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/serialization/descriptors/a;", "Lkotlin/L;", "invoke", "(Lkotlinx/serialization/descriptors/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.descriptors.SerialDescriptorsKt.buildSerialDescriptor.1 extends Lambda implements l {
            public static final kotlinx.serialization.descriptors.SerialDescriptorsKt.buildSerialDescriptor.1 INSTANCE;

            static {
                kotlinx.serialization.descriptors.SerialDescriptorsKt.buildSerialDescriptor.1.INSTANCE = new kotlinx.serialization.descriptors.SerialDescriptorsKt.buildSerialDescriptor.1();
            }

            public kotlinx.serialization.descriptors.SerialDescriptorsKt.buildSerialDescriptor.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                A.checkNotNullParameter(a0, "$this$null");
            }
        }

    }

    public static final void element(a a0, String s, List list0, boolean z) {
        A.checkNotNullParameter(a0, "<this>");
        A.checkNotNullParameter(s, "elementName");
        A.checkNotNullParameter(list0, "annotations");
        A.reifiedOperationMarker(6, "T");
        a0.element(s, j.serializer(null).getDescriptor(), list0, z);
    }

    public static void element$default(a a0, String s, List list0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 4) != 0) {
            z = false;
        }
        A.checkNotNullParameter(a0, "<this>");
        A.checkNotNullParameter(s, "elementName");
        A.checkNotNullParameter(list0, "annotations");
        A.reifiedOperationMarker(6, "T");
        a0.element(s, j.serializer(null).getDescriptor(), list0, z);
    }

    public static final r getNullable(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        return r0.isNullable() ? r0 : new C0(r0);
    }

    public static void getNullable$annotations(r r0) {
    }

    public static final r listSerialDescriptor() {
        A.reifiedOperationMarker(6, "T");
        return SerialDescriptorsKt.listSerialDescriptor(j.serializer(null).getDescriptor());
    }

    public static final r listSerialDescriptor(r r0) {
        A.checkNotNullParameter(r0, "elementDescriptor");
        return new kotlinx.serialization.internal.e(r0);
    }

    public static final r mapSerialDescriptor() {
        A.reifiedOperationMarker(6, "K");
        r r0 = j.serializer(null).getDescriptor();
        A.reifiedOperationMarker(6, "V");
        return SerialDescriptorsKt.mapSerialDescriptor(r0, j.serializer(null).getDescriptor());
    }

    public static final r mapSerialDescriptor(r r0, r r1) {
        A.checkNotNullParameter(r0, "keyDescriptor");
        A.checkNotNullParameter(r1, "valueDescriptor");
        return new I(r0, r1);
    }

    public static final r serialDescriptor() {
        A.reifiedOperationMarker(6, "T");
        return j.serializer(null).getDescriptor();
    }

    public static final r serialDescriptor(kotlin.reflect.A a0) {
        A.checkNotNullParameter(a0, "type");
        return j.serializer(a0).getDescriptor();
    }

    public static final r setSerialDescriptor() {
        A.reifiedOperationMarker(6, "T");
        return SerialDescriptorsKt.setSerialDescriptor(j.serializer(null).getDescriptor());
    }

    public static final r setSerialDescriptor(r r0) {
        A.checkNotNullParameter(r0, "elementDescriptor");
        return new K(r0);
    }
}

