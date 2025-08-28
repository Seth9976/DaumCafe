package z9;

import A9.e;
import A9.h;
import A9.j;
import U7.l;
import U7.p;
import U7.q;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.menu.adapter.MenuListAdapter.ViewType;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.MenuItem.MenuBoard;
import net.daum.android.cafe.model.MenuItem.MenuFolder;
import net.daum.android.cafe.model.MenuItem.MenuSeparator;
import net.daum.android.cafe.model.MenuItem;

public final class d extends y0 {
    public static final int $stable = 8;
    public final p c;
    public final l d;
    public final q e;

    public d(p p0, l l0, q q0) {
        A.checkNotNullParameter(p0, "onMenuFolderClick");
        A.checkNotNullParameter(l0, "onMenuBoardClick");
        A.checkNotNullParameter(q0, "onFavoriteStateChange");
        super(new a());
        this.c = p0;
        this.d = l0;
        this.e = q0;
    }

    public final FolderType getFirstItemType() {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        MenuItem menuItem0 = (MenuItem)s0.firstOrNull(list0);
        if(menuItem0 != null) {
            FolderType folderType0 = menuItem0.getType();
            return folderType0 == null ? FolderType.NONE : folderType0;
        }
        return FolderType.NONE;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        MenuItem menuItem0 = (MenuItem)this.a(v);
        if(menuItem0 instanceof MenuFolder) {
            return MenuListAdapter.ViewType.MENU_FOLDER.ordinal();
        }
        if(menuItem0 instanceof MenuBoard) {
            return MenuListAdapter.ViewType.MENU_BOARD.ordinal();
        }
        if(!(menuItem0 instanceof MenuSeparator)) {
            throw new NoWhenBranchMatchedException();
        }
        return MenuListAdapter.ViewType.MENU_SEPARATOR.ordinal();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        int v1 = this.getItemViewType(v);
        switch(c.$EnumSwitchMapping$0[MenuListAdapter.ViewType.Companion.get(v1).ordinal()]) {
            case 1: {
                Object object0 = this.a(v);
                A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.model.MenuItem.MenuFolder");
                ((h)z10).bind(((MenuFolder)object0));
                return;
            }
            case 2: {
                Object object1 = this.a(v);
                A.checkNotNull(object1, "null cannot be cast to non-null type net.daum.android.cafe.model.MenuItem.MenuBoard");
                ((e)z10).bind(((MenuBoard)object1));
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(c.$EnumSwitchMapping$0[MenuListAdapter.ViewType.Companion.get(v).ordinal()]) {
            case 1: {
                return h.Companion.create(viewGroup0, this.c);
            }
            case 2: {
                return e.Companion.create(viewGroup0, this.d, this.e);
            }
            case 3: {
                return j.Companion.create(viewGroup0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

