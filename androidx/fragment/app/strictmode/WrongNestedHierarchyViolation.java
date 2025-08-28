package androidx.fragment.app.strictmode;

import B.e;
import androidx.fragment.app.J;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001A\u0004\b\n\u0010\u000BR\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001A\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Landroidx/fragment/app/strictmode/WrongNestedHierarchyViolation;", "Landroidx/fragment/app/strictmode/Violation;", "Landroidx/fragment/app/J;", "fragment", "expectedParentFragment", "", "containerId", "<init>", "(Landroidx/fragment/app/J;Landroidx/fragment/app/J;I)V", "Landroidx/fragment/app/J;", "getExpectedParentFragment", "()Landroidx/fragment/app/J;", "I", "getContainerId", "()I", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class WrongNestedHierarchyViolation extends Violation {
    private final int containerId;
    private final J expectedParentFragment;

    public WrongNestedHierarchyViolation(J j0, J j1, int v) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(j1, "expectedParentFragment");
        StringBuilder stringBuilder0 = new StringBuilder("Attempting to nest fragment ");
        stringBuilder0.append(j0);
        stringBuilder0.append(" within the view of parent fragment ");
        stringBuilder0.append(j1);
        stringBuilder0.append(" via container with ID ");
        super(j0, e.l(v, " without using parent\'s childFragmentManager", stringBuilder0));
        this.expectedParentFragment = j1;
        this.containerId = v;
    }

    public final int getContainerId() {
        return this.containerId;
    }

    public final J getExpectedParentFragment() {
        return this.expectedParentFragment;
    }
}

