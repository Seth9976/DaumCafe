package va;

import android.view.View.OnClickListener;
import android.view.View;
import com.daimajia.swipe.SwipeLayout.Status;
import net.daum.android.cafe.activity.myhome.j;
import net.daum.android.cafe.model.FavoriteFolder;

public final class b implements View.OnClickListener {
    public final int b;
    public final d c;
    public final FavoriteFolder d;

    public b(d d0, FavoriteFolder favoriteFolder0, int v) {
        this.b = v;
        this.c = d0;
        this.d = favoriteFolder0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                ua.b b1 = this.c.b;
                if(b1 != null) {
                    ((j)b1).onBoardImageClick(this.d);
                }
                return;
            }
            case 1: {
                d d1 = this.c;
                if(d1.c.getOpenStatus() == Status.Close) {
                    d1.c.open();
                    ua.b b2 = d1.b;
                    if(b2 != null) {
                        ((j)b2).onOpenSwipeLayout(this.d);
                        return;
                    }
                }
                else {
                    d1.c.close();
                }
                return;
            }
            default: {
                d d0 = this.c;
                if(d0.c.getOpenStatus() == Status.Close) {
                    ua.b b0 = d0.b;
                    if(b0 != null) {
                        ((j)b0).onBoardLayoutClick(this.d);
                    }
                }
                else {
                    d0.c.close();
                }
            }
        }
    }
}

