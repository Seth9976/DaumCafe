package g8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;

public final class c implements d {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // g8.d
    public boolean getRequiresPosition() {
        return false;
    }

    @Override  // g8.d
    public void record(String s, Position position0, String s1, ScopeKind scopeKind0, String s2) {
        A.checkNotNullParameter(s, "filePath");
        A.checkNotNullParameter(position0, "position");
        A.checkNotNullParameter(s1, "scopeFqName");
        A.checkNotNullParameter(scopeKind0, "scopeKind");
        A.checkNotNullParameter(s2, "name");
    }
}

