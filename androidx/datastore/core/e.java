package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.coroutines.d;

public interface E {
    Object getDefaultValue();

    Object readFrom(InputStream arg1, d arg2);

    Object writeTo(Object arg1, OutputStream arg2, d arg3);
}

