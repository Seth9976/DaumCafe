package androidx.compose.material3;

import androidx.compose.runtime.Y;

public final class j1 implements Y {
    public final ModalBottomSheetDialogWrapper a;

    public j1(ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper0) {
        this.a = modalBottomSheetDialogWrapper0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.dismiss();
        this.a.disposeComposition();
    }
}

