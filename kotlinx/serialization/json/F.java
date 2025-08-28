package kotlinx.serialization.json;

import I8.a;
import J8.j;
import J8.l;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class f implements b {
    public static final f INSTANCE;
    public static final e a;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.a = e.INSTANCE;
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public d deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        q.access$verify(j0);
        return new d(((List)a.ListSerializer(o.INSTANCE).deserialize(j0)));
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return f.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((d)object0));
    }

    public void serialize(l l0, d d0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(d0, "value");
        q.access$verify(l0);
        a.ListSerializer(o.INSTANCE).serialize(l0, d0);
    }
}

