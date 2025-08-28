package b1;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.E;
import androidx.glance.appwidget.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class w implements E {
    public static final w INSTANCE;
    public static final i a;

    static {
        w.INSTANCE = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
        i i0 = i.getDefaultInstance();
        A.checkNotNullExpressionValue(i0, "getDefaultInstance()");
        w.a = i0;
    }

    public i getDefaultValue() {
        return w.a;
    }

    @Override  // androidx.datastore.core.E
    public Object getDefaultValue() {
        return this.getDefaultValue();
    }

    @Override  // androidx.datastore.core.E
    public Object readFrom(InputStream inputStream0, d d0) {
        try {
            Object object0 = i.parseFrom(inputStream0);
            A.checkNotNullExpressionValue(object0, "parseFrom(input)");
            return object0;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw new CorruptionException("Cannot read proto.", invalidProtocolBufferException0);
        }
    }

    public Object writeTo(i i0, OutputStream outputStream0, d d0) {
        i0.writeTo(outputStream0);
        return L.INSTANCE;
    }

    @Override  // androidx.datastore.core.E
    public Object writeTo(Object object0, OutputStream outputStream0, d d0) {
        return this.writeTo(((i)object0), outputStream0, d0);
    }
}

