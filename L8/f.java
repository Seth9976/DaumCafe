package L8;

import Bb.h;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.addfile.AddFileActivity;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarTextButton;

public final class f {
    public final AddFileActivity a;
    public final e b;

    public f(AddFileActivity addFileActivity0) {
        super();
        this.b = new e(this);
        this.a = addFileActivity0;
    }

    public void afterSetContentView() {
        ((CafeLayout)this.a.findViewById(T0.cafe_layout)).setOnClickNavigationBarMenuListener(this.b);
        ((TabBarTextButton)this.a.findViewById(T0.btn_show_image_only)).setOnClickListener(new h(this, 3));
    }

    public static f getInstance(AddFileActivity addFileActivity0) {
        return new f(addFileActivity0);
    }
}

