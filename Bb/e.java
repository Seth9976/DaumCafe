package Bb;

import android.widget.ImageView;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.memo.TempWriteListActivity;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class e {
    public final TempWriteListActivity a;
    public final CafeLayout b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

    public e(TempWriteListActivity tempWriteListActivity0) {
        super();
        this.a = tempWriteListActivity0;
        CafeLayout cafeLayout0 = (CafeLayout)tempWriteListActivity0.findViewById(T0.cafe_layout);
        this.b = cafeLayout0;
        this.c = cafeLayout0.getNavigationBarTitleTextView();
        this.d = (ImageView)this.b.findNavigationButtonByType_Java(NavigationButtonType.BACK);
        this.e = (TextView)this.b.findNavigationButtonByType_Java(NavigationButtonType.EDIT);
        String s = tempWriteListActivity0.getString(Z0.TempWriteActivity_title_content_description);
        this.c.setContentDescription(s);
        String s1 = tempWriteListActivity0.getString(Z0.NavigationBar_description_button_back);
        this.d.setContentDescription(s1);
        String s2 = tempWriteListActivity0.getString(Z0.edit);
        this.e.setContentDescription(s2);
        c c0 = new c(this, 0);
        this.b.setOnClickNavigationBarMenuListener(c0);
    }

    public void editButtonDisable() {
        this.e.setVisibility(8);
    }

    public void editButtonEnable() {
        this.e.setVisibility(0);
    }

    public void setEditButtonText(String s) {
        this.e.setText(s);
    }
}

