package androidx.fragment.app.strictmode;

import androidx.fragment.app.J;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001A\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentReuseViolation;", "Landroidx/fragment/app/strictmode/Violation;", "Landroidx/fragment/app/J;", "fragment", "", "previousFragmentId", "<init>", "(Landroidx/fragment/app/J;Ljava/lang/String;)V", "Ljava/lang/String;", "getPreviousFragmentId", "()Ljava/lang/String;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class FragmentReuseViolation extends Violation {
    private final String previousFragmentId;

    public FragmentReuseViolation(J j0, String s) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(s, "previousFragmentId");
        super(j0, "Attempting to reuse fragment " + j0 + " with previous ID " + s);
        this.previousFragmentId = s;
    }

    public final String getPreviousFragmentId() {
        return this.previousFragmentId;
    }
}

