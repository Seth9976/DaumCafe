package me.saket.telephoto.subsamplingimage;

import android.content.Context;
import androidx.compose.ui.graphics.A0;
import java.io.Closeable;
import kotlin.coroutines.d;

public interface m extends Closeable {
    public static final l Companion;

    static {
        m.Companion = l.a;
    }

    @Override
    default void close() {
    }

    Object decoder(Context arg1, d arg2);

    A0 getPreview();
}

