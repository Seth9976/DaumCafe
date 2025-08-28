package androidx.compose.foundation.lazy;

public interface k {
    default Object getContentType() {
        return null;
    }

    int getIndex();

    Object getKey();

    int getOffset();

    int getSize();
}

