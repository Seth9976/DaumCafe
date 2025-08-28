package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Tc.j;
import U7.a;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.model.OtableExploreRankingItem;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public final class r implements a {
    public final j b;
    public final TableFavoriteStateInfo c;
    public final TableFavoriteStateInfo d;

    public r(j j0, TableFavoriteStateInfo tableFavoriteStateInfo0, TableFavoriteStateInfo tableFavoriteStateInfo1) {
        this.b = j0;
        this.c = tableFavoriteStateInfo0;
        this.d = tableFavoriteStateInfo1;
        super();
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        SnapshotStateList snapshotStateList0 = this.b.getItems();
        int v = 0;
        for(Object object0: snapshotStateList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(object0 instanceof OtableExploreRankingItem && ((OtableExploreRankingItem)object0).getTable().getTableId() == this.c.getTableId()) {
                snapshotStateList0.set(v, OtableExploreRankingItem.copy$default(((OtableExploreRankingItem)object0), null, OtableExploreItem.copy$default(((OtableExploreRankingItem)object0).getTable(), 0L, null, null, null, null, null, S1.mutableStateOf$default(this.d.getFavoriteState(), null, 2, null), 0, 0, 0L, 0x3BF, null), 1, null));
            }
            ++v;
        }
    }
}

