package kotlinx.serialization.json;

import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.h;
import kotlinx.serialization.j;
import kotlinx.serialization.json.internal.G;
import kotlinx.serialization.json.internal.H;
import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import kotlinx.serialization.json.internal.W;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.internal.c0;
import kotlinx.serialization.json.internal.s;
import kotlinx.serialization.m;
import kotlinx.serialization.modules.f;

public abstract class b implements m {
    public static final a Default;
    public final i a;
    public final f b;
    public final s c;

    static {
        b.Default = new a(null);
    }

    public b(i i0, f f0, kotlin.jvm.internal.s s0) {
        super();
        this.a = i0;
        this.b = f0;
        this.c = new s();
    }

    public final Object decodeFromJsonElement(kotlinx.serialization.a a0, kotlinx.serialization.json.m m0) {
        A.checkNotNullParameter(a0, "deserializer");
        A.checkNotNullParameter(m0, "element");
        return c0.readJson(this, m0, a0);
    }

    public final Object decodeFromString(String s) {
        A.checkNotNullParameter(s, "string");
        A.reifiedOperationMarker(6, "T");
        return this.decodeFromString(j.serializer(this.getSerializersModule(), null), s);
    }

    @Override  // kotlinx.serialization.m
    public final Object decodeFromString(kotlinx.serialization.a a0, String s) {
        A.checkNotNullParameter(a0, "deserializer");
        A.checkNotNullParameter(s, "string");
        a0 a00 = new a0(s);
        r r0 = a0.getDescriptor();
        Object object0 = new W(this, WriteMode.OBJ, a00, r0, null).decodeSerializableValue(a0);
        a00.expectEof();
        return object0;
    }

    public final kotlinx.serialization.json.m encodeToJsonElement(h h0, Object object0) {
        A.checkNotNullParameter(h0, "serializer");
        return TreeJsonEncoderKt.writeJson(this, object0, h0);
    }

    @Override  // kotlinx.serialization.m
    public final String encodeToString(h h0, Object object0) {
        A.checkNotNullParameter(h0, "serializer");
        H h1 = new H();
        try {
            G.encodeByWriter(this, h1, h0, object0);
        }
        catch(Throwable throwable0) {
            h1.release();
            throw throwable0;
        }
        h1.release();
        return h1.toString();
    }

    public final i getConfiguration() {
        return this.a;
    }

    @Override  // kotlinx.serialization.m
    public f getSerializersModule() {
        return this.b;
    }

    public final s get_schemaCache$kotlinx_serialization_json() {
        return this.c;
    }

    @kotlin.f
    public static void get_schemaCache$kotlinx_serialization_json$annotations() {
    }

    public final kotlinx.serialization.json.m parseToJsonElement(String s) {
        A.checkNotNullParameter(s, "string");
        return (kotlinx.serialization.json.m)this.decodeFromString(o.INSTANCE, s);
    }
}

