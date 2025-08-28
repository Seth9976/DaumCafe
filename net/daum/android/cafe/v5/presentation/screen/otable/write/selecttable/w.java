package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.a2;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;

public final class w implements l {
    public final int b;
    public final p c;
    public final Object d;

    public w(int v, p p0, Object object0) {
        this.b = v;
        this.c = p0;
        this.d = object0;
        super();
    }

    public w(WriteSelectTableItem writeSelectTableItem0, p p0) {
        this.b = 0;
        super();
        this.d = writeSelectTableItem0;
        this.c = p0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
                WriteSelectTableItem writeSelectTableItem0 = (WriteSelectTableItem)this.d;
                List list0 = writeSelectTableItem0.getRecommendTables();
                p p0 = this.c;
                if(!list0.isEmpty()) {
                    y.b(((LazyListScope)object0), WriteSelectTableListType.Recommend, list0, false, p0);
                }
                List list1 = writeSelectTableItem0.getRecentVisitTables();
                if(!list1.isEmpty()) {
                    y.b(((LazyListScope)object0), WriteSelectTableListType.RecentlyVisited, list1, true, p0);
                }
                List list2 = writeSelectTableItem0.getFavoriteTables();
                if(!list2.isEmpty()) {
                    y.b(((LazyListScope)object0), WriteSelectTableListType.Favorite, list2, true, p0);
                }
                List list3 = writeSelectTableItem0.getCreatedTables();
                if(!list3.isEmpty()) {
                    y.b(((LazyListScope)object0), WriteSelectTableListType.CreatedTables, list3, true, p0);
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
                y.b(((LazyListScope)object0), null, ((List)((a2)this.d).getValue()), true, this.c);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((WriteSelectTableInfo)object0), "table");
                this.c.invoke(((WriteSelectTableListType)this.d), ((WriteSelectTableInfo)object0));
                return L.INSTANCE;
            }
        }
    }
}

