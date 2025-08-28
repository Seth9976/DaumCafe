package androidx.compose.ui.window;

import U7.a;
import U7.l;
import U7.p;
import android.os.Build.VERSION;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.G;
import androidx.activity.O;
import androidx.activity.t;
import androidx.compose.runtime.v;
import androidx.compose.ui.B;
import androidx.compose.ui.D;
import androidx.compose.ui.platform.N1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.i1;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import g0.e;
import java.util.UUID;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class DialogWrapper extends t implements N1 {
    public a e;
    public i f;
    public final View g;
    public final DialogLayout h;
    public final int i;

    public DialogWrapper(a a0, i i0, View view0, LayoutDirection layoutDirection0, e e0, UUID uUID0) {
        ViewGroup viewGroup0 = null;
        super(new ContextThemeWrapper(view0.getContext(), (Build.VERSION.SDK_INT >= 0x1F || i0.getDecorFitsSystemWindows() ? D.DialogWindowTheme : D.FloatingDialogWindowTheme)), 0, 2, null);
        this.e = a0;
        this.f = i0;
        this.g = view0;
        Window window0 = this.getWindow();
        if(window0 == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.i = window0.getAttributes().softInputMode & 0xF0;
        window0.requestFeature(1);
        window0.setBackgroundDrawableResource(0x106000D);
        i1.setDecorFitsSystemWindows(window0, this.f.getDecorFitsSystemWindows());
        DialogLayout dialogLayout0 = new DialogLayout(this.getContext(), window0);
        dialogLayout0.setTag(B.compose_view_saveable_id_tag, "Dialog:" + uUID0);
        dialogLayout0.setClipChildren(false);
        dialogLayout0.setElevation(e0.toPx-0680j_4(8.0f));
        dialogLayout0.setOutlineProvider(new k());  // 初始化器: Landroid/view/ViewOutlineProvider;-><init>()V
        this.h = dialogLayout0;
        View view1 = window0.getDecorView();
        if(view1 instanceof ViewGroup) {
            viewGroup0 = (ViewGroup)view1;
        }
        if(viewGroup0 != null) {
            DialogWrapper.c(viewGroup0);
        }
        this.setContentView(dialogLayout0);
        ViewTreeLifecycleOwner.set(dialogLayout0, ViewTreeLifecycleOwner.get(view0));
        ViewTreeViewModelStoreOwner.set(dialogLayout0, ViewTreeViewModelStoreOwner.get(view0));
        ViewTreeSavedStateRegistryOwner.set(dialogLayout0, ViewTreeSavedStateRegistryOwner.get(view0));
        this.updateParameters(this.e, this.f, layoutDirection0);
        O.addCallback$default(this.getOnBackPressedDispatcher(), this, false, new l() {
            {
                DialogWrapper.this = dialogWrapper0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((G)object0));
                return L.INSTANCE;
            }

            public final void invoke(G g0) {
                if(DialogWrapper.access$getProperties$p(DialogWrapper.this).getDismissOnBackPress()) {
                    DialogWrapper.access$getOnDismissRequest$p(DialogWrapper.this).invoke();
                }
            }
        }, 2, null);
    }

    public static final a access$getOnDismissRequest$p(DialogWrapper dialogWrapper0) {
        return dialogWrapper0.e;
    }

    public static final i access$getProperties$p(DialogWrapper dialogWrapper0) {
        return dialogWrapper0.f;
    }

    public static final void c(ViewGroup viewGroup0) {
        viewGroup0.setClipChildren(false);
        if(viewGroup0 instanceof DialogLayout) {
            return;
        }
        int v1 = viewGroup0.getChildCount();
        for(int v = 0; v < v1; ++v) {
            View view0 = viewGroup0.getChildAt(v);
            ViewGroup viewGroup1 = view0 instanceof ViewGroup ? ((ViewGroup)view0) : null;
            if(viewGroup1 != null) {
                DialogWrapper.c(viewGroup1);
            }
        }
    }

    @Override  // android.app.Dialog
    public void cancel() {
    }

    public final void disposeComposition() {
        this.h.disposeComposition();
    }

    @Override  // androidx.compose.ui.platform.N1
    public androidx.compose.ui.platform.a getSubCompositionView() {
        return this.h;
    }

    @Override  // androidx.compose.ui.platform.N1
    public View getViewRoot() {
        return N1.super.getViewRoot();
    }

    @Override  // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z = super.onTouchEvent(motionEvent0);
        if(z && this.f.getDismissOnClickOutside()) {
            this.e.invoke();
        }
        return z;
    }

    public final void setContent(v v0, p p0) {
        this.h.setContent(v0, p0);
    }

    public final void updateParameters(a a0, i i0, LayoutDirection layoutDirection0) {
        this.e = a0;
        this.f = i0;
        boolean z = w.shouldApplySecureFlag(i0.getSecurePolicy(), AndroidPopup_androidKt.isFlagSecureEnabled(this.g));
        Window window0 = this.getWindow();
        A.checkNotNull(window0);
        window0.setFlags((z ? 0x2000 : 0xFFFFDFFF), 0x2000);
        int v = androidx.compose.ui.window.l.$EnumSwitchMapping$0[layoutDirection0.ordinal()];
        int v1 = 1;
        if(v == 1) {
            v1 = 0;
        }
        else if(v != 2) {
            throw new NoWhenBranchMatchedException();
        }
        DialogLayout dialogLayout0 = this.h;
        dialogLayout0.setLayoutDirection(v1);
        if(i0.getUsePlatformDefaultWidth() && !dialogLayout0.getUsePlatformDefaultWidth()) {
            Window window1 = this.getWindow();
            if(window1 != null) {
                window1.setLayout(-2, -2);
            }
        }
        dialogLayout0.setUsePlatformDefaultWidth(i0.getUsePlatformDefaultWidth());
        if(Build.VERSION.SDK_INT < 0x1F) {
            if(i0.getDecorFitsSystemWindows()) {
                Window window2 = this.getWindow();
                if(window2 != null) {
                    window2.setSoftInputMode(this.i);
                }
            }
            else {
                Window window3 = this.getWindow();
                if(window3 != null) {
                    window3.setSoftInputMode(16);
                }
            }
        }
    }
}

