package androidx.compose.material3;

import kotlin.jvm.internal.A;

public final class t2 implements u2 {
    public final String a;
    public final String b;
    public final boolean c;
    public final SnackbarDuration d;

    public t2(String s, String s1, boolean z, SnackbarDuration snackbarDuration0) {
        super();
        this.a = s;
        this.b = s1;
        this.c = z;
        this.d = snackbarDuration0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(t2.class != class0 || !A.areEqual(this.getMessage(), ((t2)object0).getMessage())) {
                return false;
            }
            if(!A.areEqual(this.getActionLabel(), ((t2)object0).getActionLabel())) {
                return false;
            }
            return this.getWithDismissAction() == ((t2)object0).getWithDismissAction() ? this.getDuration() == ((t2)object0).getDuration() : false;
        }
        return false;
    }

    @Override  // androidx.compose.material3.u2
    public String getActionLabel() {
        return this.b;
    }

    @Override  // androidx.compose.material3.u2
    public SnackbarDuration getDuration() {
        return this.d;
    }

    @Override  // androidx.compose.material3.u2
    public String getMessage() {
        return this.a;
    }

    @Override  // androidx.compose.material3.u2
    public boolean getWithDismissAction() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = this.getMessage().hashCode();
        String s = this.getActionLabel();
        return s == null ? this.getDuration().hashCode() + (Boolean.hashCode(this.getWithDismissAction()) + v * 961) * 0x1F : this.getDuration().hashCode() + (Boolean.hashCode(this.getWithDismissAction()) + (v * 0x1F + s.hashCode()) * 0x1F) * 0x1F;
    }
}

