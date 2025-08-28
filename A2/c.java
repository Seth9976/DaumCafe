package a2;

import com.kakao.kandinsky.base.contract.DialogUiState;
import kotlin.jvm.internal.A;

public final class c extends d {
    public final DialogUiState a;

    static {
    }

    public c(DialogUiState dialogUiState0) {
        A.checkNotNullParameter(dialogUiState0, "dialogUiState");
        super(0);
        this.a = dialogUiState0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? A.areEqual(this.a, ((c)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "ShowDialog(dialogUiState=" + this.a + ")";
    }
}

