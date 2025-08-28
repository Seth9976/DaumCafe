package androidx.compose.runtime.tooling;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;

public abstract class e {
    public static final Z0 a;

    static {
        e.a = CompositionLocalKt.staticCompositionLocalOf(InspectionTablesKt.LocalInspectionTables.1.INSTANCE);
    }

    public static final Z0 getLocalInspectionTables() {
        return e.a;
    }
}

