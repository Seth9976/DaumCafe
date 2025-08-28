package ha;

import net.daum.android.cafe.activity.photo.GetPhotoDialog.Item;
import net.daum.android.cafe.activity.photo.c;

public final class f implements c {
    public final h a;

    public f(h h0) {
        super();
        this.a = h0;
    }

    @Override  // net.daum.android.cafe.activity.photo.c
    public void onFinish() {
        this.a.k = false;
    }

    @Override  // net.daum.android.cafe.activity.photo.c
    public void onSelected(GetPhotoDialog.Item getPhotoDialog$Item0) {
        h h0 = this.a;
        switch(g.a[getPhotoDialog$Item0.ordinal()]) {
            case 1: {
                h0.a.startJoinProfilePhotoActivity();
                return;
            }
            case 2: {
                h0.b(null);
            }
        }
    }
}

