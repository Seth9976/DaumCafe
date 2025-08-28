package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import android.os.Build.VERSION;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.activity.G;
import androidx.activity.O;
import androidx.activity.t;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.v;
import androidx.compose.ui.B;
import androidx.compose.ui.platform.N1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.S1;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import g0.e;
import java.util.UUID;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public final class ModalBottomSheetDialogWrapper extends t implements N1 {
    public a e;
    public i1 f;
    public final View g;
    public final ModalBottomSheetDialogLayout h;

    public ModalBottomSheetDialogWrapper(a a0, i1 i10, View view0, LayoutDirection layoutDirection0, e e0, UUID uUID0, Animatable animatable0, V v0, boolean z) {
        super(new ContextThemeWrapper(view0.getContext(), H1.EdgeToEdgeFloatingDialogWindowTheme), 0, 2, null);
        this.e = a0;
        this.f = i10;
        this.g = view0;
        Window window0 = this.getWindow();
        if(window0 == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window0.requestFeature(1);
        window0.setBackgroundDrawableResource(0x106000D);
        androidx.core.view.i1.setDecorFitsSystemWindows(window0, false);
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout0 = new ModalBottomSheetDialogLayout(this.getContext(), window0, this.f.getShouldDismissOnBackPress(), this.e, animatable0, v0);
        modalBottomSheetDialogLayout0.setTag(B.compose_view_saveable_id_tag, "Dialog:" + uUID0);
        modalBottomSheetDialogLayout0.setClipChildren(false);
        modalBottomSheetDialogLayout0.setElevation(e0.toPx-0680j_4(8.0f));
        modalBottomSheetDialogLayout0.setOutlineProvider(new f1());  // 初始化器: Landroid/view/ViewOutlineProvider;-><init>()V
        this.h = modalBottomSheetDialogLayout0;
        this.setContentView(modalBottomSheetDialogLayout0);
        ViewTreeLifecycleOwner.set(modalBottomSheetDialogLayout0, ViewTreeLifecycleOwner.get(view0));
        ViewTreeViewModelStoreOwner.set(modalBottomSheetDialogLayout0, ViewTreeViewModelStoreOwner.get(view0));
        ViewTreeSavedStateRegistryOwner.set(modalBottomSheetDialogLayout0, ViewTreeSavedStateRegistryOwner.get(view0));
        this.updateParameters(this.e, this.f, layoutDirection0);
        S1 s10 = androidx.core.view.i1.getInsetsController(window0, window0.getDecorView());
        s10.setAppearanceLightStatusBars(!z);
        s10.setAppearanceLightNavigationBars(!z);
        O.addCallback$default(this.getOnBackPressedDispatcher(), this, false, new l() {
            {
                ModalBottomSheetDialogWrapper.this = modalBottomSheetDialogWrapper0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((G)object0));
                return L.INSTANCE;
            }

            public final void invoke(G g0) {
                if(ModalBottomSheetDialogWrapper.access$getProperties$p(ModalBottomSheetDialogWrapper.this).getShouldDismissOnBackPress()) {
                    ModalBottomSheetDialogWrapper.access$getOnDismissRequest$p(ModalBottomSheetDialogWrapper.this).invoke();
                }
            }
        }, 2, null);
    }

    public static final a access$getOnDismissRequest$p(ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper0) {
        return modalBottomSheetDialogWrapper0.e;
    }

    public static final i1 access$getProperties$p(ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper0) {
        return modalBottomSheetDialogWrapper0.f;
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
        if(z) {
            this.e.invoke();
        }
        return z;
    }

    public final void setContent(v v0, p p0) {
        this.h.setContent(v0, p0);
    }

    public final void updateParameters(a a0, i1 i10, LayoutDirection layoutDirection0) {
        this.e = a0;
        this.f = i10;
        boolean z = ModalBottomSheet_androidKt.access$shouldApplySecureFlag(i10.getSecurePolicy(), ModalBottomSheet_androidKt.isFlagSecureEnabled(this.g));
        Window window0 = this.getWindow();
        A.checkNotNull(window0);
        window0.setFlags((z ? 0x2000 : 0xFFFFDFFF), 0x2000);
        int v = g1.$EnumSwitchMapping$0[layoutDirection0.ordinal()];
        int v1 = 1;
        if(v == 1) {
            v1 = 0;
        }
        else if(v != 2) {
            throw new NoWhenBranchMatchedException();
        }
        this.h.setLayoutDirection(v1);
        Window window1 = this.getWindow();
        if(window1 != null) {
            window1.setLayout(-1, -1);
        }
        Window window2 = this.getWindow();
        if(window2 != null) {
            window2.setSoftInputMode((Build.VERSION.SDK_INT < 30 ? 16 : 0x30));
        }
    }
}

