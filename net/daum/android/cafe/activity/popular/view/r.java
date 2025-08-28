package net.daum.android.cafe.activity.popular.view;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.popular.PopularCategory;

public final class r implements DialogInterface.OnClickListener {
    public final int b;
    public final PopularListFragment c;
    public final List d;

    public r(PopularListFragment popularListFragment0, List list0, int v) {
        this.b = v;
        this.c = popularListFragment0;
        this.d = list0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        switch(this.b) {
            case 0: {
                this.c.r = v;
                PopularCategory popularCategory0 = (PopularCategory)this.d.get(v);
                PopularFragmentViewModel.loadList$default(this.c.p(), popularCategory0.getType(), popularCategory0.getId(), 1, this.c.getAdLoaders(), false, 16, null);
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                this.c.q = v;
                PopularCategory popularCategory1 = (PopularCategory)this.d.get(v);
                PopularFragmentViewModel.loadList$default(this.c.p(), popularCategory1.getType(), popularCategory1.getId(), 1, this.c.getAdLoaders(), false, 16, null);
                dialogInterface0.dismiss();
                return;
            }
            default: {
                PopularListFragment.initObserveViewModel.4.invokeSuspend$lambda$1(this.c, ((ArrayList)this.d), dialogInterface0, v);
            }
        }
    }
}

