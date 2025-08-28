package androidx.compose.material3;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.r;

public final class s2 implements p2 {
    public final u2 a;
    public final r b;

    public s2(u2 u20, r r0) {
        super();
        this.a = u20;
        this.b = r0;
    }

    @Override  // androidx.compose.material3.p2
    public void dismiss() {
        r r0 = this.b;
        if(r0.isActive()) {
            r0.resumeWith(SnackbarResult.Dismissed);
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return s2.class == class0 && A.areEqual(this.getVisuals(), ((s2)object0).getVisuals()) ? A.areEqual(this.b, ((s2)object0).b) : false;
        }
        return false;
    }

    @Override  // androidx.compose.material3.p2
    public u2 getVisuals() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.getVisuals().hashCode() * 0x1F;
    }

    @Override  // androidx.compose.material3.p2
    public void performAction() {
        r r0 = this.b;
        if(r0.isActive()) {
            r0.resumeWith(SnackbarResult.ActionPerformed);
        }
    }
}

