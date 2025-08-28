package com.kakao.common.widget;

import U7.a;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import androidx.fragment.app.v;
import com.kakao.keditor.R.string;
import com.kakao.keditor.R.style;
import com.kakao.keditor.databinding.KeDialogAlertBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\t2\b\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ!\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\r2\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\bR\u0016\u0010\u0015\u001A\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00178\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/common/widget/KeditorAlertDialog;", "Landroidx/fragment/app/v;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "Lcom/kakao/keditor/databinding/KeDialogAlertBinding;", "binding", "Lcom/kakao/keditor/databinding/KeDialogAlertBinding;", "Lkotlin/Function0;", "confirmListener", "LU7/a;", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorAlertDialog extends v {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u000F\u001A\u00020\u000E2\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\n\u001A\u00020\t2\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/common/widget/KeditorAlertDialog$Companion;", "", "<init>", "()V", "", "titleRes", "contentRes", "confirmTextRes", "cancelTextRes", "", "isCancelable", "Lkotlin/Function0;", "Lkotlin/L;", "confirmListener", "Lcom/kakao/common/widget/KeditorAlertDialog;", "newInstance", "(Ljava/lang/Integer;Ljava/lang/Integer;IIZLU7/a;)Lcom/kakao/common/widget/KeditorAlertDialog;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final KeditorAlertDialog newInstance(Integer integer0, Integer integer1, int v, int v1, boolean z, a a0) {
            A.checkNotNullParameter(a0, "confirmListener");
            KeditorAlertDialog keditorAlertDialog0 = new KeditorAlertDialog();
            Bundle bundle0 = new Bundle();
            if(integer0 != null) {
                bundle0.putInt("titleRes", integer0.intValue());
            }
            if(integer1 != null) {
                bundle0.putInt("contentRes", integer1.intValue());
            }
            bundle0.putInt("confirmTextRes", v);
            bundle0.putInt("cancelTextRes", v1);
            bundle0.putBoolean("isCancelable", z);
            keditorAlertDialog0.setArguments(bundle0);
            keditorAlertDialog0.confirmListener = a0;
            return keditorAlertDialog0;
        }

        public static KeditorAlertDialog newInstance$default(Companion keditorAlertDialog$Companion0, Integer integer0, Integer integer1, int v, int v1, boolean z, a a0, int v2, Object object0) {
            Integer integer2 = (v2 & 1) == 0 ? integer0 : null;
            Integer integer3 = (v2 & 2) == 0 ? integer1 : null;
            int v3 = (v2 & 4) == 0 ? v : string.common_dialog_confirm;
            int v4 = (v2 & 8) == 0 ? v1 : string.common_dialog_cancel;
            return (v2 & 16) == 0 ? keditorAlertDialog$Companion0.newInstance(integer2, integer3, v3, v4, z, a0) : keditorAlertDialog$Companion0.newInstance(integer2, integer3, v3, v4, true, a0);
        }
    }

    public static final Companion Companion;
    private KeDialogAlertBinding binding;
    private a confirmListener;

    static {
        KeditorAlertDialog.Companion = new Companion(null);
    }

    public KeditorAlertDialog() {
        super();
    }

    @Override  // androidx.fragment.app.v
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        Dialog dialog0 = this.getDialog();
        if(dialog0 != null) {
            dialog0.setCanceledOnTouchOutside(true);
        }
        Dialog dialog1 = this.getDialog();
        if(dialog1 != null) {
            Window window0 = dialog1.getWindow();
            if(window0 != null) {
                window0.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setStyle(1, style.KeditorDialog);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        KeDialogAlertBinding keDialogAlertBinding0 = KeDialogAlertBinding.inflate(LayoutInflater.from(this.getContext()), viewGroup0, true);
        A.checkNotNullExpressionValue(keDialogAlertBinding0, "inflate(...)");
        this.binding = keDialogAlertBinding0;
        if(keDialogAlertBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding0 = null;
        }
        View view0 = keDialogAlertBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        Bundle bundle1 = this.getArguments();
        int v = bundle1 == null ? -1 : bundle1.getInt("titleRes", -1);
        Bundle bundle2 = this.getArguments();
        int v1 = bundle2 == null ? -1 : bundle2.getInt("contentRes", -1);
        Bundle bundle3 = this.getArguments();
        int v2 = bundle3 == null ? -1 : bundle3.getInt("confirmTextRes");
        Bundle bundle4 = this.getArguments();
        int v3 = bundle4 == null ? -1 : bundle4.getInt("cancelTextRes");
        Bundle bundle5 = this.getArguments();
        boolean z = true;
        boolean z1 = bundle5 == null ? true : bundle5.getBoolean("isCancelable");
        KeDialogAlertBinding keDialogAlertBinding0 = this.binding;
        KeDialogAlertBinding keDialogAlertBinding1 = null;
        if(keDialogAlertBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding0 = null;
        }
        if(v1 != -1) {
            z = false;
        }
        keDialogAlertBinding0.setIsTitleOnly(z);
        if(v != -1) {
            KeDialogAlertBinding keDialogAlertBinding2 = this.binding;
            if(keDialogAlertBinding2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                keDialogAlertBinding2 = null;
            }
            keDialogAlertBinding2.keDialogTitleTextView.setText(v);
        }
        if(v1 != -1) {
            KeDialogAlertBinding keDialogAlertBinding3 = this.binding;
            if(keDialogAlertBinding3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                keDialogAlertBinding3 = null;
            }
            keDialogAlertBinding3.keDialogContentTextView.setText(v1);
        }
        if(v2 != -1) {
            KeDialogAlertBinding keDialogAlertBinding4 = this.binding;
            if(keDialogAlertBinding4 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                keDialogAlertBinding4 = null;
            }
            keDialogAlertBinding4.keDialogConfirm.setText(v2);
        }
        if(v3 != -1) {
            KeDialogAlertBinding keDialogAlertBinding5 = this.binding;
            if(keDialogAlertBinding5 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                keDialogAlertBinding5 = null;
            }
            keDialogAlertBinding5.keDialogCancel.setText(v3);
        }
        KeDialogAlertBinding keDialogAlertBinding6 = this.binding;
        if(keDialogAlertBinding6 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding6 = null;
        }
        keDialogAlertBinding6.setIsCancelable(z1);
        KeDialogAlertBinding keDialogAlertBinding7 = this.binding;
        if(keDialogAlertBinding7 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding7 = null;
        }
        A.checkNotNullExpressionValue(keDialogAlertBinding7.keDialogCancel, "keDialogCancel");
        Class class0 = Button.class;
        d d0 = G.getOrCreateKotlinClass(class0);
        ContentDescriptionKt.applyAccessibilityInfo$default(keDialogAlertBinding7.keDialogCancel, d0, null, null, null, null, 30, null);
        KeDialogAlertBinding keDialogAlertBinding8 = this.binding;
        if(keDialogAlertBinding8 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding8 = null;
        }
        A.checkNotNullExpressionValue(keDialogAlertBinding8.keDialogConfirm, "keDialogConfirm");
        d d1 = G.getOrCreateKotlinClass(class0);
        ContentDescriptionKt.applyAccessibilityInfo$default(keDialogAlertBinding8.keDialogConfirm, d1, null, null, null, null, 30, null);
        KeDialogAlertBinding keDialogAlertBinding9 = this.binding;
        if(keDialogAlertBinding9 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding9 = null;
        }
        b b0 = new b(this, 0);
        keDialogAlertBinding9.keDialogCancel.setOnClickListener(b0);
        KeDialogAlertBinding keDialogAlertBinding10 = this.binding;
        if(keDialogAlertBinding10 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keDialogAlertBinding10 = null;
        }
        b b1 = new b(this, 1);
        keDialogAlertBinding10.keDialogConfirm.setOnClickListener(b1);
        KeDialogAlertBinding keDialogAlertBinding11 = this.binding;
        if(keDialogAlertBinding11 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            keDialogAlertBinding1 = keDialogAlertBinding11;
        }
        b b2 = new b(this, 2);
        keDialogAlertBinding1.keDialogOutsideClickArea.setOnClickListener(b2);
    }

    private static final void onViewCreated$lambda$0(KeditorAlertDialog keditorAlertDialog0, View view0) {
        A.checkNotNullParameter(keditorAlertDialog0, "this$0");
        Dialog dialog0 = keditorAlertDialog0.getDialog();
        if(dialog0 != null) {
            dialog0.dismiss();
        }
    }

    private static final void onViewCreated$lambda$1(KeditorAlertDialog keditorAlertDialog0, View view0) {
        A.checkNotNullParameter(keditorAlertDialog0, "this$0");
        Dialog dialog0 = keditorAlertDialog0.getDialog();
        if(dialog0 != null) {
            dialog0.dismiss();
        }
        a a0 = keditorAlertDialog0.confirmListener;
        if(a0 != null) {
            a0.invoke();
        }
    }

    private static final void onViewCreated$lambda$2(KeditorAlertDialog keditorAlertDialog0, View view0) {
        A.checkNotNullParameter(keditorAlertDialog0, "this$0");
        Dialog dialog0 = keditorAlertDialog0.getDialog();
        if(dialog0 != null) {
            dialog0.dismiss();
        }
    }
}

