package androidx.compose.ui.text.input;

import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.A;

public final class d0 implements w {
    public final TextInputServiceAndroid a;

    public d0(TextInputServiceAndroid textInputServiceAndroid0) {
        super();
        this.a = textInputServiceAndroid0;
    }

    @Override  // androidx.compose.ui.text.input.w
    public void onConnectionClosed(T t0) {
        TextInputServiceAndroid textInputServiceAndroid0 = this.a;
        int v = textInputServiceAndroid0.i.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(A.areEqual(((WeakReference)textInputServiceAndroid0.i.get(v1)).get(), t0)) {
                textInputServiceAndroid0.i.remove(v1);
                return;
            }
        }
    }

    @Override  // androidx.compose.ui.text.input.w
    public void onEditCommands(List list0) {
        this.a.e.invoke(list0);
    }

    @Override  // androidx.compose.ui.text.input.w
    public void onImeAction-KlQnJC8(int v) {
        this.a.f.invoke(t.box-impl(v));
    }

    @Override  // androidx.compose.ui.text.input.w
    public void onKeyEvent(KeyEvent keyEvent0) {
        TextInputServiceAndroid.access$getBaseInputConnection(this.a).sendKeyEvent(keyEvent0);
    }

    @Override  // androidx.compose.ui.text.input.w
    public void onRequestCursorAnchorInfo(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a.l.requestUpdate(z, z1, z2, z3, z4, z5);
    }
}

