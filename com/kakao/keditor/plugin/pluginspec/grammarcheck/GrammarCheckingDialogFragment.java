package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import Bb.h;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.v;
import com.kakao.keditor.R.id;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.R.style;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000E\u001A\u0004\u0018\u00010\r2\u0006\u0010\n\u001A\u00020\t2\b\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckingDialogFragment;", "Landroidx/fragment/app/v;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarCheckingDialogFragment extends v {
    public GrammarCheckingDialogFragment() {
        super();
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setStyle(1, style.KeditorDialog);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = layoutInflater0.inflate(layout.ke_dialog_grammar_checking, viewGroup0, false);
        view0.findViewById(id.ke_dialog_outside_click_area).setOnClickListener(new h(this, 16));
        return view0;
    }

    private static final void onCreateView$lambda$0(GrammarCheckingDialogFragment grammarCheckingDialogFragment0, View view0) {
        A.checkNotNullParameter(grammarCheckingDialogFragment0, "this$0");
        Dialog dialog0 = grammarCheckingDialogFragment0.getDialog();
        if(dialog0 != null) {
            dialog0.dismiss();
        }
    }
}

