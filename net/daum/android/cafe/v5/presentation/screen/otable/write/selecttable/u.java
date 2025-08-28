package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import U7.l;
import androidx.compose.runtime.a2;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;

public final class u implements a {
    public final int b;
    public final Object c;
    public final Object d;

    public u(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            String s = (String)((a2)this.d).getValue();
            return ((WriteSelectTableItem)this.c).getSearchResultTables(s);
        }
        ((l)this.c).invoke(((WriteSelectTableInfo)this.d));
        return L.INSTANCE;
    }
}

