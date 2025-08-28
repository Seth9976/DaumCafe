package net.daum.android.cafe.activity.cafe.menu;

import U7.l;
import ac.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.MenuItem.MenuBoard;
import net.daum.android.cafe.model.MenuItem.MenuFolder;
import net.daum.android.cafe.model.MenuItem;

public final class d implements l {
    public final int b;
    public final a c;
    public final MenuViewModel d;

    public d(a a0, MenuViewModel menuViewModel0, int v) {
        this.b = v;
        this.c = a0;
        this.d = menuViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNull(((List)object0));
            this.d.getClass();
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: ((List)object0)) {
                MenuItem menuItem0 = (MenuItem)object1;
                if(menuItem0 instanceof MenuFolder) {
                    n0.addAll(arrayList0, ((MenuFolder)menuItem0).getChildList());
                }
                else if(menuItem0 instanceof MenuBoard) {
                    arrayList0.add(menuItem0);
                }
            }
            this.c.setValue(arrayList0);
            return L.INSTANCE;
        }
        a a0 = this.c;
        Object object2 = a0.getValue();
        A.checkNotNull(((List)object0));
        this.d.getClass();
        ArrayList arrayList1 = new ArrayList();
        for(Object object3: ((List)object0)) {
            if(((MenuBoard)object3).getBoard().isFavoriteFolder()) {
                arrayList1.add(object3);
            }
        }
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
        for(Object object4: arrayList1) {
            arrayList2.add(MenuBoard.copy$default(((MenuBoard)object4), FolderType.FAVORITE, null, null, null, false, 14, null));
        }
        ((MenuFolder)object2).resetChildList(arrayList2);
        a0.setValue(object2);
        return L.INSTANCE;
    }
}

