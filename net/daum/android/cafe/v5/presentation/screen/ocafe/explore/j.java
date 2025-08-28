package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public final class j implements c {
    public final OcafeTableExploreFragment b;

    public j(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        super();
        this.b = ocafeTableExploreFragment0;
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        Intent intent0 = ((ActivityResult)object0).getData();
        if(intent0 != null) {
            TableFavoriteStateInfo tableFavoriteStateInfo0 = (TableFavoriteStateInfo)y.getParcelableExtraCompat(intent0, "IS_FAVORITE", TableFavoriteStateInfo.class);
            if(tableFavoriteStateInfo0 != null) {
                this.b.p().applyFavoriteChanged(tableFavoriteStateInfo0);
            }
        }
    }
}

