package kotlinx.serialization.json;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.a;
import kotlinx.serialization.descriptors.r;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/serialization/descriptors/a;", "Lkotlin/L;", "invoke", "(Lkotlinx/serialization/descriptors/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class JsonElementSerializer.descriptor.1 extends Lambda implements l {
    public static final JsonElementSerializer.descriptor.1 INSTANCE;

    static {
        JsonElementSerializer.descriptor.1.INSTANCE = new JsonElementSerializer.descriptor.1();
    }

    public JsonElementSerializer.descriptor.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((a)object0));
        return L.INSTANCE;
    }

    public final void invoke(a a0) {
        A.checkNotNullParameter(a0, "$this$buildSerialDescriptor");
        a.element$default(a0, "JsonPrimitive", q.access$defer(kotlinx.serialization.json.JsonElementSerializer.descriptor.1.1.INSTANCE), null, false, 12, null);
        a.element$default(a0, "JsonNull", q.access$defer(kotlinx.serialization.json.JsonElementSerializer.descriptor.1.2.INSTANCE), null, false, 12, null);
        a.element$default(a0, "JsonLiteral", q.access$defer(kotlinx.serialization.json.JsonElementSerializer.descriptor.1.3.INSTANCE), null, false, 12, null);
        a.element$default(a0, "JsonObject", q.access$defer(kotlinx.serialization.json.JsonElementSerializer.descriptor.1.4.INSTANCE), null, false, 12, null);
        a.element$default(a0, "JsonArray", q.access$defer(kotlinx.serialization.json.JsonElementSerializer.descriptor.1.5.INSTANCE), null, false, 12, null);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/serialization/descriptors/r;", "invoke", "()Lkotlinx/serialization/descriptors/r;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.json.JsonElementSerializer.descriptor.1.1 extends Lambda implements U7.a {
            public static final kotlinx.serialization.json.JsonElementSerializer.descriptor.1.1 INSTANCE;

            static {
                kotlinx.serialization.json.JsonElementSerializer.descriptor.1.1.INSTANCE = new kotlinx.serialization.json.JsonElementSerializer.descriptor.1.1();
            }

            public kotlinx.serialization.json.JsonElementSerializer.descriptor.1.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                return I.INSTANCE.getDescriptor();
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/serialization/descriptors/r;", "invoke", "()Lkotlinx/serialization/descriptors/r;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.json.JsonElementSerializer.descriptor.1.2 extends Lambda implements U7.a {
            public static final kotlinx.serialization.json.JsonElementSerializer.descriptor.1.2 INSTANCE;

            static {
                kotlinx.serialization.json.JsonElementSerializer.descriptor.1.2.INSTANCE = new kotlinx.serialization.json.JsonElementSerializer.descriptor.1.2();
            }

            public kotlinx.serialization.json.JsonElementSerializer.descriptor.1.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                return C.INSTANCE.getDescriptor();
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/serialization/descriptors/r;", "invoke", "()Lkotlinx/serialization/descriptors/r;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.json.JsonElementSerializer.descriptor.1.3 extends Lambda implements U7.a {
            public static final kotlinx.serialization.json.JsonElementSerializer.descriptor.1.3 INSTANCE;

            static {
                kotlinx.serialization.json.JsonElementSerializer.descriptor.1.3.INSTANCE = new kotlinx.serialization.json.JsonElementSerializer.descriptor.1.3();
            }

            public kotlinx.serialization.json.JsonElementSerializer.descriptor.1.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                return v.INSTANCE.getDescriptor();
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/serialization/descriptors/r;", "invoke", "()Lkotlinx/serialization/descriptors/r;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.json.JsonElementSerializer.descriptor.1.4 extends Lambda implements U7.a {
            public static final kotlinx.serialization.json.JsonElementSerializer.descriptor.1.4 INSTANCE;

            static {
                kotlinx.serialization.json.JsonElementSerializer.descriptor.1.4.INSTANCE = new kotlinx.serialization.json.JsonElementSerializer.descriptor.1.4();
            }

            public kotlinx.serialization.json.JsonElementSerializer.descriptor.1.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                return F.INSTANCE.getDescriptor();
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/serialization/descriptors/r;", "invoke", "()Lkotlinx/serialization/descriptors/r;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.serialization.json.JsonElementSerializer.descriptor.1.5 extends Lambda implements U7.a {
            public static final kotlinx.serialization.json.JsonElementSerializer.descriptor.1.5 INSTANCE;

            static {
                kotlinx.serialization.json.JsonElementSerializer.descriptor.1.5.INSTANCE = new kotlinx.serialization.json.JsonElementSerializer.descriptor.1.5();
            }

            public kotlinx.serialization.json.JsonElementSerializer.descriptor.1.5() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                return f.INSTANCE.getDescriptor();
            }
        }

    }
}

