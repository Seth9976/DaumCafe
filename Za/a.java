package za;

import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.model.FavoriteFolder;
import net.daum.android.cafe.util.z;
import vd.f;

public final class a extends RelativeLayout implements f {
    public TextView b;
    public TextView c;

    @Override  // vd.f
    public void bind(vd.a a0, Object object0, int v) {
        this.bind(a0, ((FavoriteFolder)object0), v);
    }

    public void bind(vd.a a0, FavoriteFolder favoriteFolder0, int v) {
        this.b.setText(z.replaceFullSpaceToHalfSpace(favoriteFolder0.getFldname()));
        this.c.setText(favoriteFolder0.getGrpname());
    }
}

