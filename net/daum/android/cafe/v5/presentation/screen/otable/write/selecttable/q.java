package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.ui.text.input.Y;
import kotlin.L;

public final class q implements a {
    public final int b;
    public final Object c;

    public q(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            Y y0 = new Y("", 0L, null, 6, null);
            ((D0)this.c).setValue(y0);
            return L.INSTANCE;
        }
        return net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.invokeSuspend$lambda$0(((OtableWriteSelectTableViewModel)this.c));
    }
}

