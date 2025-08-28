package androidx.compose.runtime.saveable;

import U7.a;
import java.util.Map;

public interface e {
    boolean canBeSaved(Object arg1);

    Object consumeRestored(String arg1);

    Map performSave();

    d registerProvider(String arg1, a arg2);
}

