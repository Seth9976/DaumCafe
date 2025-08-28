package net.daum.android.cafe.v5.presentation.screen.home.create;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class a implements c {
    public final int b;
    public final CreateGuideFragment c;

    public a(CreateGuideFragment createGuideFragment0, int v) {
        this.b = v;
        this.c = createGuideFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        CreateGuideFragment createGuideFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((ActivityResult)object0), "it");
            createGuideFragment0.p(((ActivityResult)object0), MainTab.OCAFE);
            return;
        }
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        createGuideFragment0.p(((ActivityResult)object0), MainTab.MY_CAFE);
    }
}

