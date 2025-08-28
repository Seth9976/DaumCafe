package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import U7.l;
import Yb.g;
import androidx.compose.ui.text.input.Y;
import hd.i;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class h implements l {
    public final int b;
    public final Object c;

    public h(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Y)object0), "it");
                ((i)object1).setQuery(((Y)object0));
                return L.INSTANCE;
            }
            case 1: {
                ((i)object1).setHasFocus(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            default: {
                return OcafeSearchShotFragment.initView.3.invokeSuspend$lambda$0(((OcafeSearchShotFragment)object1), ((g)object0));
            }
        }
    }
}

