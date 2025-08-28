package kotlinx.serialization.json.internal;

import J8.b;
import kotlin.I;
import kotlin.jvm.internal.A;
import kotlin.v;
import kotlinx.serialization.json.u;
import kotlinx.serialization.modules.f;

public final class e extends b {
    public final f a;
    public final AbstractJsonTreeEncoder b;
    public final String c;

    public e(AbstractJsonTreeEncoder abstractJsonTreeEncoder0, String s) {
        this.b = abstractJsonTreeEncoder0;
        this.c = s;
        super();
        this.a = abstractJsonTreeEncoder0.getJson().getSerializersModule();
    }

    @Override  // J8.b
    public void encodeByte(byte b) {
        this.putUnquotedString(v.toString-impl(b));
    }

    @Override  // J8.b
    public void encodeInt(int v) {
        this.putUnquotedString(Integer.toUnsignedString(v));
    }

    @Override  // J8.b
    public void encodeLong(long v) {
        this.putUnquotedString(Long.toUnsignedString(v));
    }

    @Override  // J8.b
    public void encodeShort(short v) {
        this.putUnquotedString(I.toString-impl(v));
    }

    @Override  // J8.b
    public f getSerializersModule() {
        return this.a;
    }

    public final void putUnquotedString(String s) {
        A.checkNotNullParameter(s, "s");
        u u0 = new u(s, false, null, 4, null);
        this.b.putElement(this.c, u0);
    }
}

