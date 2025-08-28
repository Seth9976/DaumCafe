package coil.disk;

import java.io.Closeable;
import kotlin.f;
import okio.V;

public interface c extends Closeable {
    @Override
    void close();

    @f
    b closeAndEdit();

    b closeAndOpenEditor();

    V getData();

    V getMetadata();
}

