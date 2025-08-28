package o5;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.G0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.V;
import com.google.android.material.internal.n;
import com.google.android.material.search.b;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public final class j {
    public final LinkedHashSet a;
    public final LinkedHashSet b;
    public final LinkedHashSet c;
    public AnimatorSet d;
    public AnimatorSet e;
    public boolean f;
    public boolean g;
    public boolean h;
    public AnimatorSet i;

    public j() {
        super();
        this.a = new LinkedHashSet();
        this.b = new LinkedHashSet();
        this.c = new LinkedHashSet();
        this.h = true;
        this.i = null;
    }

    public static n a(b b0, View view0, AppBarLayout appBarLayout0) {
        n n0 = new n(b0, view0);
        q5.j j0 = q5.j.createWithElevationOverlay(view0.getContext());
        j0.setCornerSize(b0.getCornerSize());
        j0.setElevation(G0.getElevation(b0));
        n n1 = n0.setAdditionalUpdateListener(new Q4.b(view0, j0)).setCollapsedViewOffsetY((appBarLayout0 == null ? 0 : appBarLayout0.getTop()));
        boolean z = V.isLayoutRtl(view0);
        ArrayList arrayList0 = new ArrayList();
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                View view1 = ((ViewGroup)view0).getChildAt(v);
                if(!z && view1 instanceof ActionMenuView || z && !(view1 instanceof ActionMenuView)) {
                    arrayList0.add(view1);
                }
            }
        }
        return n1.addEndAnchoredViews(arrayList0);
    }
}

