package kotlinx.serialization.json.internal;

import U7.p;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.internal.B;

public final class JsonElementMarker {
    public final B a;
    public boolean b;

    public JsonElementMarker(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        super();
        this.a = new B(r0, new p() {
            {
                super(2, object0, JsonElementMarker.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
            }

            public final Boolean invoke(r r0, int v) {
                A.checkNotNullParameter(r0, "p0");
                return Boolean.valueOf(JsonElementMarker.access$readIfAbsent(((JsonElementMarker)this.receiver), r0, v));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((r)object0), ((Number)object1).intValue());
            }
        });
    }

    public static final boolean access$readIfAbsent(JsonElementMarker jsonElementMarker0, r r0, int v) {
        jsonElementMarker0.getClass();
        boolean z = !r0.isElementOptional(v) && r0.getElementDescriptor(v).isNullable();
        jsonElementMarker0.b = z;
        return z;
    }

    public final boolean isUnmarkedNull$kotlinx_serialization_json() {
        return this.b;
    }

    public final void mark$kotlinx_serialization_json(int v) {
        this.a.mark(v);
    }

    public final int nextUnmarkedIndex$kotlinx_serialization_json() {
        return this.a.nextUnmarkedIndex();
    }
}

