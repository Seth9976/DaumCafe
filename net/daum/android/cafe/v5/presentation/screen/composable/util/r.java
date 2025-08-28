package net.daum.android.cafe.v5.presentation.screen.composable.util;

import U7.l;
import U7.p;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.collections.h0;
import net.daum.android.cafe.appwidget.popular.a;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;

public abstract class r {
    public static final SnapshotStateList rememberMutableStateListOf(List list0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            list0 = h0.emptyList();
        }
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = new a(23);
            ((s)o0).updateRememberedValue(object0);
        }
        Object object1 = ((s)o0).rememberedValue();
        if(object1 == n0.getEmpty()) {
            object1 = new I(11);
            ((s)o0).updateRememberedValue(object1);
        }
        i i0 = ListSaverKt.listSaver(((p)object0), ((l)object1));
        boolean z = ((s)o0).changedInstance(list0);
        Object object2 = ((s)o0).rememberedValue();
        if(z || object2 == n0.getEmpty()) {
            object2 = new net.daum.android.cafe.v5.presentation.screen.composable.util.s(list0, 1);
            ((s)o0).updateRememberedValue(object2);
        }
        return (SnapshotStateList)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((U7.a)object2), ((s)o0), 0, 4);
    }
}

