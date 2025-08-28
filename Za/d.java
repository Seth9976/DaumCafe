package za;

import android.view.View;
import java.util.ArrayList;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.myhome.EditMyBoardActivity;
import net.daum.android.cafe.model.FavoriteFolder;
import net.daum.android.cafe.model.FavoriteFolders;
import net.daum.android.cafe.widget.DraggableListView;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import v5.a;
import vd.b;
import xd.f;
import xd.g;

public final class d implements wd.d, f, g {
    public final EditMyBoardActivity b;
    public final View c;
    public final CafeLayout d;
    public final ErrorLayout e;
    public final b f;

    public d(EditMyBoardActivity editMyBoardActivity0) {
        super();
        za.b b0 = new za.b(this);
        this.b = editMyBoardActivity0;
        this.c = editMyBoardActivity0.findViewById(T0.activity_edit_my_board_layout_content);
        CafeLayout cafeLayout0 = (CafeLayout)editMyBoardActivity0.findViewById(T0.cafe_layout);
        this.d = cafeLayout0;
        ErrorLayout errorLayout0 = (ErrorLayout)editMyBoardActivity0.findViewById(T0.activity_edit_my_board_error_layout);
        this.e = errorLayout0;
        DraggableListView draggableListView0 = (DraggableListView)editMyBoardActivity0.findViewById(T0.activity_edit_my_board_list);
        b b1 = new b();
        this.f = b1;
        cafeLayout0.setOnClickNavigationBarMenuListener(b0);
        errorLayout0.setOnButtonClickListener(new a(this, 10));
        b1.initialize(editMyBoardActivity0, new y3.a(2));
        draggableListView0.setAdapter(b1);
        draggableListView0.setDragListener(this);
        draggableListView0.setDropListener(this);
    }

    @Override  // xd.f
    public void drag(int v, int v1) {
    }

    @Override  // xd.g
    public void drop(int v, int v1) {
        b b0 = this.f;
        ArrayList arrayList0 = new ArrayList(b0.getAllItems());
        if(v > v1) {
            arrayList0.add(v1, ((FavoriteFolder)arrayList0.remove(v)));
        }
        else if(v < v1) {
            arrayList0.add(v1, ((FavoriteFolder)arrayList0.remove(v)));
        }
        b0.clear();
        b0.addAll(arrayList0);
    }

    public void hideErrorLayout() {
        this.c.setVisibility(0);
        this.e.hide();
        this.d.findNavigationButtonByType_Java(NavigationButtonType.OK).setVisibility(0);
    }

    @Override  // wd.d
    public void onUpdateData(Object object0) {
        this.onUpdateData(((FavoriteFolders)object0));
    }

    public void onUpdateData(FavoriteFolders favoriteFolders0) {
        this.hideErrorLayout();
        this.f.addAll(favoriteFolders0.getList());
    }

    public void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        this.c.setVisibility(8);
        this.e.show(errorLayoutType0);
        this.d.findNavigationButtonByType_Java(NavigationButtonType.OK).setVisibility(8);
    }
}

