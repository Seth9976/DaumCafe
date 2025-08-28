package kotlinx.serialization.json.internal;

import J8.b;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.json.u;
import kotlinx.serialization.modules.f;

public final class d extends b {
    public final AbstractJsonTreeEncoder a;
    public final String b;
    public final r c;

    public d(AbstractJsonTreeEncoder abstractJsonTreeEncoder0, String s, r r0) {
        this.a = abstractJsonTreeEncoder0;
        this.b = s;
        this.c = r0;
        super();
    }

    @Override  // J8.b
    public void encodeString(String s) {
        A.checkNotNullParameter(s, "value");
        u u0 = new u(s, false, this.c);
        this.a.putElement(this.b, u0);
    }

    @Override  // J8.b
    public f getSerializersModule() {
        return this.a.getJson().getSerializersModule();
    }
}

