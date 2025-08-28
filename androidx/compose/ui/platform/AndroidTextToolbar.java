package androidx.compose.ui.platform;

import O.l;
import U7.a;
import X.c;
import android.view.ActionMode;
import android.view.View;
import kotlin.L;

public final class AndroidTextToolbar implements s1 {
    public static final int $stable = 8;
    public final View a;
    public ActionMode b;
    public final c c;
    public TextToolbarStatus d;

    public AndroidTextToolbar(View view0) {
        super();
        this.a = view0;
        this.c = new c(new a() {
            {
                AndroidTextToolbar.this = androidTextToolbar0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                AndroidTextToolbar.access$setActionMode$p(AndroidTextToolbar.this, null);
            }
        }, null, null, null, null, null, 62, null);
        this.d = TextToolbarStatus.Hidden;
    }

    public static final void access$setActionMode$p(AndroidTextToolbar androidTextToolbar0, ActionMode actionMode0) {
        androidTextToolbar0.b = actionMode0;
    }

    @Override  // androidx.compose.ui.platform.s1
    public TextToolbarStatus getStatus() {
        return this.d;
    }

    @Override  // androidx.compose.ui.platform.s1
    public void hide() {
        this.d = TextToolbarStatus.Hidden;
        ActionMode actionMode0 = this.b;
        if(actionMode0 != null) {
            actionMode0.finish();
        }
        this.b = null;
    }

    @Override  // androidx.compose.ui.platform.s1
    public void showMenu(l l0, a a0, a a1, a a2, a a3) {
        c c0 = this.c;
        c0.setRect(l0);
        c0.setOnCopyRequested(a0);
        c0.setOnCutRequested(a2);
        c0.setOnPasteRequested(a1);
        c0.setOnSelectAllRequested(a3);
        ActionMode actionMode0 = this.b;
        if(actionMode0 == null) {
            this.d = TextToolbarStatus.Shown;
            X.a a4 = new X.a(c0);
            this.b = t1.INSTANCE.startActionMode(this.a, a4, 1);
            return;
        }
        if(actionMode0 != null) {
            actionMode0.invalidate();
        }
    }
}

