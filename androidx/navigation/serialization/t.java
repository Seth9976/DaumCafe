package androidx.navigation.serialization;

import J8.b;
import J8.l;
import androidx.navigation.t0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.h;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.f;

public final class t extends b {
    public final kotlinx.serialization.b a;
    public final Map b;
    public final f c;
    public final LinkedHashMap d;
    public int e;

    public t(kotlinx.serialization.b b0, Map map0) {
        A.checkNotNullParameter(b0, "serializer");
        A.checkNotNullParameter(map0, "typeMap");
        super();
        this.a = b0;
        this.b = map0;
        this.c = SerializersModuleBuildersKt.EmptySerializersModule();
        this.d = new LinkedHashMap();
        this.e = -1;
    }

    public final void a(Object object0) {
        String s = this.a.getDescriptor().getElementName(this.e);
        t0 t00 = (t0)this.b.get(s);
        if(t00 == null) {
            throw new IllegalStateException(("Cannot find NavType for argument " + s + ". Please provide NavType through typeMap.").toString());
        }
        List list0 = t00 instanceof androidx.navigation.f ? ((androidx.navigation.f)t00).serializeAsValues(object0) : f0.listOf(t00.serializeAsValue(object0));
        this.d.put(s, list0);
    }

    @Override  // J8.b
    public boolean encodeElement(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        this.e = v;
        return true;
    }

    @Override  // J8.b
    public l encodeInline(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        if(RouteSerializerKt.isValueClass(r0)) {
            this.e = 0;
        }
        return super.encodeInline(r0);
    }

    @Override  // J8.b
    public void encodeNull() {
        this.a(null);
    }

    @Override  // J8.b
    public void encodeSerializableValue(h h0, Object object0) {
        A.checkNotNullParameter(h0, "serializer");
        this.a(object0);
    }

    public final Map encodeToArgMap(Object object0) {
        A.checkNotNullParameter(object0, "value");
        super.encodeSerializableValue(this.a, object0);
        return G0.toMap(this.d);
    }

    @Override  // J8.b
    public void encodeValue(Object object0) {
        A.checkNotNullParameter(object0, "value");
        this.a(object0);
    }

    @Override  // J8.b
    public f getSerializersModule() {
        return this.c;
    }
}

