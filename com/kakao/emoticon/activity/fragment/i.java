package com.kakao.emoticon.activity.fragment;

import O6.f;
import androidx.recyclerview.widget.S0;
import kotlin.jvm.internal.A;

public final class i extends S0 {
    public final EmoticonEditFragment a;

    public i(EmoticonEditFragment emoticonEditFragment0) {
        this.a = emoticonEditFragment0;
        super();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onChanged() {
        super.onChanged();
        EmoticonEditFragment emoticonEditFragment0 = this.a;
        if(EmoticonEditFragment.access$getAdapter$p(emoticonEditFragment0).getItemCount() == 0) {
            f f0 = EmoticonEditFragment.access$getBinding$p(emoticonEditFragment0);
            A.checkNotNullExpressionValue(f0.emoticonEditEmpty, "binding.emoticonEditEmpty");
            if(f0.emoticonEditEmpty.getVisibility() != 0) {
                f f1 = EmoticonEditFragment.access$getBinding$p(emoticonEditFragment0);
                A.checkNotNullExpressionValue(f1.emoticonEditEmpty, "binding.emoticonEditEmpty");
                f1.emoticonEditEmpty.setVisibility(0);
                return;
            }
        }
        f f2 = EmoticonEditFragment.access$getBinding$p(emoticonEditFragment0);
        A.checkNotNullExpressionValue(f2.emoticonEditEmpty, "binding.emoticonEditEmpty");
        if(8 != f2.emoticonEditEmpty.getVisibility()) {
            f f3 = EmoticonEditFragment.access$getBinding$p(emoticonEditFragment0);
            A.checkNotNullExpressionValue(f3.emoticonEditEmpty, "binding.emoticonEditEmpty");
            f3.emoticonEditEmpty.setVisibility(8);
        }
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeChanged(int v, int v1) {
        super.onItemRangeChanged(v, v1);
        this.a.f();
    }
}

