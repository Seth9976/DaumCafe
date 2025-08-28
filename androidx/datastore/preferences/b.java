package androidx.datastore.preferences;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final g readFrom(InputStream inputStream0) {
        A.checkNotNullParameter(inputStream0, "input");
        try {
            g g0 = g.parseFrom(inputStream0);
            A.checkNotNullExpressionValue(g0, "{\n                Prefer…From(input)\n            }");
            return g0;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw new CorruptionException("Unable to parse preferences proto.", invalidProtocolBufferException0);
        }
    }
}

