package g8;

import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;

public interface d {
    boolean getRequiresPosition();

    void record(String arg1, Position arg2, String arg3, ScopeKind arg4, String arg5);
}

