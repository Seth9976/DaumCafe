package androidx.compose.runtime.saveable;

import U7.l;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import java.util.Map;
import kotlin.text.c;

public abstract class h {
    public static final Z0 a;

    static {
        h.a = CompositionLocalKt.staticCompositionLocalOf(SaveableStateRegistryKt.LocalSaveableStateRegistry.1.INSTANCE);
    }

    public static final e SaveableStateRegistry(Map map0, l l0) {
        return new g(map0, l0);
    }

    public static final boolean access$fastIsBlank(CharSequence charSequence0) {
        int v = charSequence0.length();
        int v1 = 0;
        while(v1 < v) {
            if(c.isWhitespace(charSequence0.charAt(v1))) {
                ++v1;
                continue;
            }
            return false;
        }
        return true;
    }

    public static final Z0 getLocalSaveableStateRegistry() {
        return h.a;
    }
}

