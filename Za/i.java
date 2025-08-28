package za;

import android.view.View;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.myhome.EditMyCafeActivity;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.e;
import net.daum.android.cafe.widget.DraggableListView;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import wd.d;
import xc.b;
import xd.f;
import xd.g;

public final class i implements d, b, f, g {
    public EditMyCafeActivity b;
    public vd.b c;
    public CafeLayout d;
    public View e;
    public DraggableListView f;
    public ErrorLayout g;

    public void afterSetContentView() {
        this.g = (ErrorLayout)this.b.findViewById(T0.activity_edit_my_cafe_error_layout);
        this.d = (CafeLayout)this.b.findViewById(T0.cafe_layout);
        this.e = this.b.findViewById(T0.activity_edit_my_cafe_layout_content);
        this.f = (DraggableListView)this.b.findViewById(T0.activity_edit_my_cafe_list);
        this.d.setOnClickNavigationBarMenuListener(new e(this, 5));
        this.g.setOnButtonClickListener(new za.g(this));
        this.c.initialize(this.b, za.f.getBuilder());
        this.f.setAdapter(this.c);
        this.f.setDragListener(this);
        this.f.setDropListener(this);
    }

    @Override  // xd.f
    public void drag(int v, int v1) {
    }

    @Override  // xd.g
    public void drop(int v, int v1) {
        if(this.c == null) {
            return;
        }
        ArrayList arrayList0 = new ArrayList(this.c.getAllItems());
        if(v > v1) {
            arrayList0.add(v1, ((Cafe)arrayList0.remove(v)));
        }
        else if(v < v1) {
            arrayList0.add(v1, ((Cafe)arrayList0.remove(v)));
        }
        this.c.clear();
        this.c.addAll(arrayList0);
    }

    public static i getInstance(EditMyCafeActivity editMyCafeActivity0) {
        i i0 = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i0.b = editMyCafeActivity0;
        i0.c = new vd.b();
        return i0;
    }

    public void hideErrorLayout() {
        this.e.setVisibility(0);
        this.g.hide();
        this.d.findNavigationButtonByType_Java(NavigationButtonType.OK).setVisibility(0);
    }

    @Override  // wd.d
    public void onUpdateData(Object object0) {
        this.onUpdateData(((Cafes)object0));
    }

    public void onUpdateData(Cafes cafes0) {
        this.hideErrorLayout();
        this.c.addAll(cafes0.getList());
    }

    @Override  // xc.b
    public void release() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        this.e.setVisibility(8);
        this.g.show(errorLayoutType0);
        this.d.findNavigationButtonByType_Java(NavigationButtonType.OK).setVisibility(8);
    }
}

