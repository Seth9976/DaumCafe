package W1;

import android.content.Context;
import androidx.work.e;
import androidx.work.z;
import kotlin.jvm.internal.A;

public abstract class u {
    static {
        A.checkNotNullExpressionValue(z.tagWithPrefix("ProcessUtils"), "tagWithPrefix(\"ProcessUtils\")");
    }

    public static final boolean isDefaultProcess(Context context0, e e0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        String s = a.INSTANCE.getProcessName();
        String s1 = e0.getDefaultProcessName();
        return s1 == null || s1.length() == 0 ? A.areEqual(s, context0.getApplicationInfo().processName) : A.areEqual(s, e0.getDefaultProcessName());
    }
}

