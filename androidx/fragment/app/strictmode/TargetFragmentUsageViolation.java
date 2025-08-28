package androidx.fragment.app.strictmode;

import androidx.fragment.app.J;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001D\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/fragment/app/strictmode/TargetFragmentUsageViolation;", "Landroidx/fragment/app/strictmode/Violation;", "Landroidx/fragment/app/J;", "fragment", "", "message", "<init>", "(Landroidx/fragment/app/J;Ljava/lang/String;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public abstract class TargetFragmentUsageViolation extends Violation {
    public TargetFragmentUsageViolation(J j0, String s) {
        A.checkNotNullParameter(j0, "fragment");
        super(j0, s);
    }

    public TargetFragmentUsageViolation(J j0, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(j0, s);
    }
}

