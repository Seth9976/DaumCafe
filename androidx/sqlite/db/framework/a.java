package androidx.sqlite.db.framework;

import U7.r;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.main.l;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.n0;

public final class a implements r {
    public final int b;
    public final Object c;

    public a(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        switch(this.b) {
            case 0: {
                SQLiteDatabase sQLiteDatabase0 = (SQLiteDatabase)object0;
                A.checkNotNull(((SQLiteQuery)object3));
                m m0 = new m(((SQLiteQuery)object3));
                ((C1.m)this.c).bindTo(m0);
                return new SQLiteCursor(((SQLiteCursorDriver)object1), ((String)object2), ((SQLiteQuery)object3));
            }
            case 1: {
                ((Integer)object0).getClass();
                int v3 = (int)(((Integer)object3));
                A.checkNotNullParameter(((String)object1), "item");
                if((v3 & 0x30) == 0) {
                    v3 |= (((s)(((o)object2))).changed(((String)object1)) ? 0x20 : 16);
                }
                if((v3 & 0x91) == 0x90 && ((s)(((o)object2))).getSkipping()) {
                    ((s)(((o)object2))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((androidx.compose.runtime.internal.a)this.c).invoke(((String)object1), ((o)object2), ((int)(v3 >> 3 & 14 | 0x30)));
                return L.INSTANCE;
            }
            default: {
                int v = (int)(((Integer)object0));
                int v1 = (int)(((Integer)object3));
                A.checkNotNullParameter(((Keyword)object1), "item");
                int v2 = (v1 & 6) == 0 ? (((s)(((o)object2))).changed(v) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)(((o)object2))).changed(((Keyword)object1)) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)(((o)object2))).getSkipping()) {
                    ((s)(((o)object2))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                l.TrendKeywordListItem(SizeKt.height-3ABfNKs(w.Companion, n0.a), v, ((Keyword)object1), true, ((U7.l)this.c), ((o)object2), v2 << 3 & 0x70 | 0xC06 | v2 << 3 & 0x380, 0);
                return L.INSTANCE;
            }
        }
    }
}

