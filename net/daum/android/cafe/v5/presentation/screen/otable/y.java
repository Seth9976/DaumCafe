package net.daum.android.cafe.v5.presentation.screen.otable;

import Ib.B0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import ud.i;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0016J\r\u0010\u0012\u001A\u00020\u0013H\'¢\u0006\u0002\u0010\u0014R\u001A\u0010\u0004\u001A\u00020\u0005X\u0084.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseComposeFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/FragmentOtableComposeBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableComposeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableComposeBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class y extends c {
    public static final int $stable = 8;
    public B0 r;

    public y() {
        super();
    }

    public abstract void ComposeView(o arg1, int arg2);

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        B0 b00 = B0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(b00, "inflate(...)");
        A.checkNotNullParameter(b00, "<set-?>");
        this.r = b00;
        B0 b01 = null;
        if(b00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b00 = null;
        }
        View view0 = b00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        B0 b02 = this.r;
        if(b02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            b01 = b02;
        }
        A.checkNotNullExpressionValue(b01.composeView, "composeView");
        a a0 = b.composableLambdaInstance(2105607825, true, new x(this));
        i.setComposeContent(b01.composeView, this.i(), a0);
        return view0;
    }
}

