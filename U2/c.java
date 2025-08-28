package u2;

import java.io.Closeable;
import java.io.InputStream;

public interface c extends Closeable {
    InputStream bodyByteStream();

    String contentType();

    String error();

    boolean isSuccessful();
}

