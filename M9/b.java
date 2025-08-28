package m9;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.v;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l9.f;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u00072\b\u0010\b\u001A\u0004\u0018\u00010\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\u001A\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u00052\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\u0012\u0010\u000F\u001A\u00020\r2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\b\u0010\u0010\u001A\u00020\rH\u0002¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/view/tutorial/MemoLongPressDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onActivityCreated", "closeFragment", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class b extends v {
    public static final int $stable;
    public static final a Companion;
    public static final String b;

    static {
        b.Companion = new a(null);
        b.$stable = 8;
        String s = b.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        b.b = s;
    }

    public b() {
        super();
    }

    public static final String access$getTAG$cp() {
        return b.b;
    }

    @Override  // androidx.fragment.app.v
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        Dialog dialog0 = this.getDialog();
        A.checkNotNull(dialog0);
        Window window0 = dialog0.getWindow();
        A.checkNotNull(window0);
        window0.setBackgroundDrawable(new ColorDrawable(0));
        window0.setLayout(-1, -1);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        Dialog dialog0 = this.getDialog();
        A.checkNotNull(dialog0);
        Window window0 = dialog0.getWindow();
        A.checkNotNull(window0);
        window0.requestFeature(1);
        Dialog dialog1 = this.getDialog();
        A.checkNotNull(dialog1);
        Window window1 = dialog1.getWindow();
        A.checkNotNull(window1);
        window1.setBackgroundDrawable(new ColorDrawable(0));
        Dialog dialog2 = this.getDialog();
        A.checkNotNull(dialog2);
        dialog2.setCanceledOnTouchOutside(true);
        return layoutInflater0.inflate(V0.fragment_dialog_memo_board_tutorial, viewGroup0);
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        view0.findViewById(T0.dialog_memo_board_tutorial).setOnClickListener(new f(this, 4));
    }
}

