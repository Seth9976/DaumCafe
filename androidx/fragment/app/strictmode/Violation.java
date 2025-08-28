package androidx.fragment.app.strictmode;

import androidx.fragment.app.J;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b&\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001D\b\u0000\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Landroidx/fragment/app/strictmode/Violation;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/fragment/app/J;", "fragment", "", "violationMessage", "<init>", "(Landroidx/fragment/app/J;Ljava/lang/String;)V", "Landroidx/fragment/app/J;", "getFragment", "()Landroidx/fragment/app/J;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public abstract class Violation extends RuntimeException {
    private final J fragment;

    public Violation(J j0, String s) {
        A.checkNotNullParameter(j0, "fragment");
        super(s);
        this.fragment = j0;
    }

    public Violation(J j0, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(j0, s);
    }

    public final J getFragment() {
        return this.fragment;
    }
}

