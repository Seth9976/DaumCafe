package net.daum.android.cafe.activity.cafe.menu;

import U7.l;
import ac.b;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.F;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.db.RecentBoardRepository;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.favorite.x;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.MenuItem.MenuBoard;
import net.daum.android.cafe.model.MenuItem.MenuFolder;
import net.daum.android.cafe.model.MenuItem.MenuSeparator;
import net.daum.android.cafe.model.MenuItem;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class MenuViewModel extends D0 {
    public static final int $stable = 8;
    public final a e;
    public final RecentBoardRepository f;
    public final x g;
    public final X h;
    public final b i;
    public final ac.a j;
    public final b k;
    public final b l;
    public final ac.a m;
    public final V n;
    public final d o;
    public final d p;
    public final d q;
    public final d r;

    public MenuViewModel() {
        super();
        this.e = new a();
        this.f = new RecentBoardRepository();
        this.g = new x();
        this.h = new X();
        b b0 = new b(new MenuFolder(FolderType.RECENT, null, null, null, false, 30, null));
        this.i = b0;
        ac.a a0 = new ac.a(new MenuFolder(FolderType.FAVORITE, null, null, null, false, 30, null));
        this.j = a0;
        b b1 = new b(new MenuFolder(FolderType.ALL, null, null, null, false, 30, null));
        this.k = b1;
        b b2 = new b(new ArrayList());
        this.l = b2;
        ac.a a1 = new ac.a(new ArrayList());
        this.m = a1;
        V v0 = new V();
        v0.addSource(b0, new f(new c(v0, this, 0)));
        v0.addSource(a0, new f(new c(v0, this, 1)));
        v0.addSource(b1, new f(new c(v0, this, 2)));
        this.n = v0;
        this.o = new d();
        this.p = new d();
        this.q = new d();
        this.r = new d();
        a0.addSource(a1, new f(new net.daum.android.cafe.activity.cafe.menu.d(a0, this, 0)));
        a1.addSource(b2, new f(new net.daum.android.cafe.activity.cafe.menu.d(a1, this, 1)));
    }

    public final void a(net.daum.android.cafe.favorite.a a0) {
        Object object0 = null;
        b b0 = this.i;
        List list0 = ((MenuFolder)b0.getValue()).getChildList();
        for(Object object1: list0) {
            if(A.areEqual(((MenuBoard)object1).getFldid(), a0.getFldId())) {
                object0 = object1;
                break;
            }
        }
        if(((MenuBoard)object0) != null) {
            Integer integer0 = B.indexOfOrNull(list0, ((MenuBoard)object0));
            if(integer0 != null) {
                Object object2 = b0.getValue();
                MenuBoard menuItem$MenuBoard0 = MenuBoard.copy$default(((MenuBoard)object0), null, null, null, null, false, 0x1F, null);
                menuItem$MenuBoard0.setBoardFavoriteState(a0.getAfterState());
                ((MenuFolder)object2).getChildList().set(((int)integer0), menuItem$MenuBoard0);
                b0.setValue(object2);
            }
        }
        b b1 = this.l;
        for(Object object3: ((Iterable)b1.getValue())) {
            MenuItem menuItem0 = (MenuItem)object3;
            if(menuItem0 instanceof MenuFolder) {
                List list1 = ((MenuFolder)menuItem0).getChildList();
                for(Object object4: list1) {
                    if(!A.areEqual(((MenuBoard)object4).getFldid(), a0.getFldId())) {
                        continue;
                    }
                    goto label_29;
                }
                object4 = null;
            label_29:
                if(((MenuBoard)object4) == null) {
                    continue;
                }
                Integer integer1 = B.indexOfOrNull(list1, ((MenuBoard)object4));
                if(integer1 == null) {
                    continue;
                }
                Object object5 = b1.getValue();
                List list2 = (List)object5;
                MenuBoard menuItem$MenuBoard1 = MenuBoard.copy$default(((MenuBoard)object4), null, null, null, null, false, 0x1F, null);
                menuItem$MenuBoard1.setBoardFavoriteState(a0.getAfterState());
                ((MenuFolder)menuItem0).getChildList().set(((int)integer1), menuItem$MenuBoard1);
                b1.setValue(object5);
                break;
            }
            if(!(menuItem0 instanceof MenuBoard) || !A.areEqual(((MenuBoard)menuItem0).getFldid(), a0.getFldId())) {
                continue;
            }
            Integer integer2 = B.indexOfOrNull(((List)b1.getValue()), menuItem0);
            if(integer2 == null) {
                if(false) {
                    break;
                }
                continue;
            }
            else {
                Object object6 = b1.getValue();
                List list3 = (List)object6;
                List list4 = (List)b1.getValue();
                MenuBoard menuItem$MenuBoard2 = MenuBoard.copy$default(((MenuBoard)menuItem0), null, null, null, null, false, 0x1F, null);
                menuItem$MenuBoard2.setBoardFavoriteState(a0.getAfterState());
                list4.set(((int)integer2), menuItem$MenuBoard2);
                b1.setValue(object6);
                break;
            }
            goto label_54;
        }
        if(a0.canSuggestSubscribe()) {
            this.o.setValue(a0);
            return;
        }
    label_54:
        Integer integer3 = k.Companion.getSuccessMessageResId(a0);
        this.p.setValue(integer3);
    }

    public static final void access$handleBoardsResponse(MenuViewModel menuViewModel0, Boards boards0) {
        MenuFolder menuItem$MenuFolder0;
        menuViewModel0.h.setValue(boards0);
        List list0 = boards0.getBoard();
        A.checkNotNullExpressionValue(list0, "getBoard(...)");
        if(!list0.isEmpty()) {
            List list1 = boards0.getBoard();
            A.checkNotNullExpressionValue(list1, "getBoard(...)");
            ArrayList arrayList0 = new ArrayList();
            Iterator iterator0 = list1.iterator();
            while(true) {
                menuItem$MenuFolder0 = null;
            label_9:
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object0 = iterator0.next();
                Board board0 = (Board)object0;
                if(board0.isTitle()) {
                    if(menuItem$MenuFolder0 != null) {
                        menuItem$MenuFolder0.setChildListLastItem();
                    }
                    if(menuItem$MenuFolder0 != null) {
                        MenuViewModel.c(arrayList0, menuItem$MenuFolder0);
                    }
                    String s = board0.getFldid();
                    A.checkNotNullExpressionValue(s, "getFldid(...)");
                    String s1 = board0.getName();
                    A.checkNotNullExpressionValue(s1, "getName(...)");
                    boolean z = board0.isGroupFold();
                    menuItem$MenuFolder0 = new MenuFolder(FolderType.ALL_CHILD, s, s1, null, !z, 8, null);
                    goto label_9;
                }
                if(board0.isSeparator()) {
                    if(menuItem$MenuFolder0 != null) {
                        menuItem$MenuFolder0.setChildListLastItem();
                    }
                    if(menuItem$MenuFolder0 != null) {
                        MenuViewModel.c(arrayList0, menuItem$MenuFolder0);
                    }
                    String s2 = board0.getFldid();
                    A.checkNotNullExpressionValue(s2, "getFldid(...)");
                    arrayList0.add(new MenuSeparator(FolderType.ALL_CHILD, s2));
                    continue;
                }
                MenuBoard menuItem$MenuBoard0 = new MenuBoard(FolderType.ALL_CHILD, board0, null, null, false, 28, null);
                if(menuItem$MenuFolder0 != null) {
                    List list2 = menuItem$MenuFolder0.getChildList();
                    if(list2 != null) {
                        list2.add(menuItem$MenuBoard0);
                        goto label_9;
                    }
                }
                arrayList0.add(menuItem$MenuBoard0);
                goto label_9;
            }
            if(menuItem$MenuFolder0 != null) {
                menuItem$MenuFolder0.setChildListLastItem();
            }
            if(menuItem$MenuFolder0 != null) {
                MenuViewModel.c(arrayList0, menuItem$MenuFolder0);
            }
            menuViewModel0.l.postValue(arrayList0);
            String s3 = boards0.getCafeInfo().getGrpcode();
            A.checkNotNullExpressionValue(s3, "getGrpcode(...)");
            menuViewModel0.getRecentBoardList(s3);
            return;
        }
        menuViewModel0.r.call();
    }

    public static final void access$handleError(MenuViewModel menuViewModel0, Throwable throwable0) {
        menuViewModel0.getClass();
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        if(!((Collection)menuViewModel0.l.getValue()).isEmpty()) {
            A.checkNotNull(errorLayoutType0);
            menuViewModel0.p.postValue(((int)(e.$EnumSwitchMapping$1[errorLayoutType0.ordinal()] == 1 ? Z0.ErrorLayout_description_bad_network : Z0.ErrorLayout_description_common_exception_dao)));
            return;
        }
        menuViewModel0.q.postValue(errorLayoutType0);
    }

    public static final void access$handleRecentBoardListResponse(MenuViewModel menuViewModel0, List list0) {
        Object object2;
        MenuBoard menuItem$MenuBoard0;
        b b0 = menuViewModel0.i;
        Object object0 = b0.getValue();
        List list1 = (List)menuViewModel0.m.getValue();
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: list0) {
            Board board0 = (Board)object1;
            Iterator iterator1 = list1.iterator();
            do {
                menuItem$MenuBoard0 = null;
                if(!iterator1.hasNext()) {
                    goto label_14;
                }
                object2 = iterator1.next();
            }
            while(!A.areEqual(board0.getFldid(), ((MenuBoard)object2).getFldid()));
            goto label_15;
        label_14:
            object2 = null;
        label_15:
            if(((MenuBoard)object2) != null) {
                menuItem$MenuBoard0 = MenuBoard.copy$default(((MenuBoard)object2), FolderType.RECENT, null, null, null, false, 14, null);
            }
            if(menuItem$MenuBoard0 != null) {
                arrayList0.add(menuItem$MenuBoard0);
            }
        }
        ((MenuFolder)object0).resetChildList(arrayList0);
        b0.postValue(object0);
    }

    public final ArrayList b() {
        ArrayList arrayList0 = new ArrayList();
        MenuFolder menuItem$MenuFolder0 = (MenuFolder)this.i.getValue();
        if(menuItem$MenuFolder0.isNotEmpty()) {
            arrayList0.add(menuItem$MenuFolder0);
            if(menuItem$MenuFolder0.isExpand()) {
                n0.addAll(arrayList0, menuItem$MenuFolder0.getChildList());
            }
        }
        MenuFolder menuItem$MenuFolder1 = (MenuFolder)this.j.getValue();
        if(menuItem$MenuFolder1.isNotEmpty()) {
            arrayList0.add(menuItem$MenuFolder1);
            if(menuItem$MenuFolder1.isExpand()) {
                n0.addAll(arrayList0, menuItem$MenuFolder1.getChildList());
            }
        }
        MenuFolder menuItem$MenuFolder2 = (MenuFolder)this.k.getValue();
        arrayList0.add(menuItem$MenuFolder2);
        if(menuItem$MenuFolder2.isExpand()) {
            for(Object object0: ((List)this.l.getValue())) {
                MenuItem menuItem0 = (MenuItem)object0;
                arrayList0.add(menuItem0);
                if(menuItem0 instanceof MenuFolder && ((MenuFolder)menuItem0).isExpand()) {
                    n0.addAll(arrayList0, ((MenuFolder)menuItem0).getChildList());
                }
            }
        }
        return arrayList0;
    }

    public static void c(ArrayList arrayList0, MenuFolder menuItem$MenuFolder0) {
        if(!arrayList0.isEmpty() && s0.last(arrayList0) instanceof MenuSeparator) {
            arrayList0.set(h0.getLastIndex(arrayList0), menuItem$MenuFolder0);
            return;
        }
        arrayList0.add(menuItem$MenuFolder0);
    }

    public final void deleteFavoriteBoard(net.daum.android.cafe.favorite.a a0) {
        A.checkNotNullParameter(a0, "info");
        net.daum.android.cafe.activity.cafe.menu.b b0 = new net.daum.android.cafe.activity.cafe.menu.b(this, a0, 5);
        net.daum.android.cafe.activity.cafe.menu.b b1 = new net.daum.android.cafe.activity.cafe.menu.b(this, a0, 1);
        this.g.deleteFavoriteBoard(a0.getGrpId(), a0.getFldId(), b0, b1);
    }

    public final void getBoardList(String s) {
        A.checkNotNullParameter(s, "grpcode");
        net.daum.android.cafe.activity.cafe.menu.MenuViewModel.getBoardList.1 menuViewModel$getBoardList$10 = new l() {
            {
                super(1, object0, MenuViewModel.class, "handleBoardsResponse", "handleBoardsResponse(Lnet/daum/android/cafe/model/Boards;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boards)object0));
                return L.INSTANCE;
            }

            public final void invoke(Boards boards0) {
                A.checkNotNullParameter(boards0, "p0");
                MenuViewModel.access$handleBoardsResponse(((MenuViewModel)this.receiver), boards0);
            }
        };
        net.daum.android.cafe.activity.cafe.menu.MenuViewModel.getBoardList.2 menuViewModel$getBoardList$20 = new l() {
            {
                super(1, object0, MenuViewModel.class, "handleError", "handleError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                MenuViewModel.access$handleError(((MenuViewModel)this.receiver), throwable0);
            }
        };
        this.e.getBoardList(s, menuViewModel$getBoardList$10, menuViewModel$getBoardList$20);
    }

    public final X getBoardsLiveData() {
        return this.h;
    }

    public final d getEmptyEvent() {
        return this.r;
    }

    public final d getErrorEvent() {
        return this.q;
    }

    public final V getMenuItemListLiveData() {
        return this.n;
    }

    public final void getRecentBoardList(String s) {
        A.checkNotNullParameter(s, "grpcode");
        if(SettingManager.isHideRecentBoardSetting()) {
            return;
        }
        if(this.h.getValue() == null) {
            this.getBoardList(s);
            return;
        }
        net.daum.android.cafe.activity.cafe.menu.MenuViewModel.getRecentBoardList.1 menuViewModel$getRecentBoardList$10 = new l() {
            {
                super(1, object0, MenuViewModel.class, "handleRecentBoardListResponse", "handleRecentBoardListResponse(Ljava/util/List;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                A.checkNotNullParameter(list0, "p0");
                MenuViewModel.access$handleRecentBoardListResponse(((MenuViewModel)this.receiver), list0);
            }
        };
        net.daum.android.cafe.activity.cafe.menu.MenuViewModel.getRecentBoardList.2 menuViewModel$getRecentBoardList$20 = new l() {
            {
                super(1, object0, MenuViewModel.class, "handleError", "handleError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                MenuViewModel.access$handleError(((MenuViewModel)this.receiver), throwable0);
            }
        };
        this.f.getRecentBoardList(s, menuViewModel$getRecentBoardList$10, menuViewModel$getRecentBoardList$20);
    }

    public final d getShowSuggestDialogEvent() {
        return this.o;
    }

    public final d getToastEvent() {
        return this.p;
    }

    public final void insertFavoriteBoard(net.daum.android.cafe.favorite.a a0) {
        A.checkNotNullParameter(a0, "info");
        boolean z = a0.isToggleSubscribeOn();
        net.daum.android.cafe.activity.cafe.menu.b b0 = new net.daum.android.cafe.activity.cafe.menu.b(this, a0, 0);
        net.daum.android.cafe.activity.cafe.menu.b b1 = new net.daum.android.cafe.activity.cafe.menu.b(this, a0, 2);
        this.g.insertFavoriteBoard(a0.getGrpCode(), a0.getFldId(), z, b0, b1);
    }

    public final void modifyFavoriteBoard(net.daum.android.cafe.favorite.a a0) {
        A.checkNotNullParameter(a0, "info");
        boolean z = a0.isToggleSubscribeOn();
        net.daum.android.cafe.activity.cafe.menu.b b0 = new net.daum.android.cafe.activity.cafe.menu.b(this, a0, 3);
        net.daum.android.cafe.activity.cafe.menu.b b1 = new net.daum.android.cafe.activity.cafe.menu.b(this, a0, 4);
        this.g.modifyFavoriteBoard(a0.getGrpCode(), a0.getFldId(), z, b0, b1);
    }

    public final void toggleMenuFolder(FolderType folderType0, String s) {
        A.checkNotNullParameter(folderType0, "type");
        A.checkNotNullParameter(s, "fldid");
        switch(e.$EnumSwitchMapping$0[folderType0.ordinal()]) {
            case 1: {
                MenuFolder menuItem$MenuFolder0 = MenuFolder.copy$default(((MenuFolder)this.i.getValue()), null, null, null, null, false, 0x1F, null);
                menuItem$MenuFolder0.toggle();
                this.i.setValue(menuItem$MenuFolder0);
                return;
            }
            case 2: {
                MenuFolder menuItem$MenuFolder1 = MenuFolder.copy$default(((MenuFolder)this.j.getValue()), null, null, null, null, false, 0x1F, null);
                menuItem$MenuFolder1.toggle();
                this.j.setValue(menuItem$MenuFolder1);
                return;
            }
            case 3: {
                MenuFolder menuItem$MenuFolder2 = MenuFolder.copy$default(((MenuFolder)this.k.getValue()), null, null, null, null, false, 0x1F, null);
                menuItem$MenuFolder2.toggle();
                this.k.setValue(menuItem$MenuFolder2);
                return;
            }
            case 4: {
                Object object0 = null;
                b b0 = this.l;
                for(Object object1: ((Iterable)b0.getValue())) {
                    if(((MenuItem)object1) instanceof MenuFolder && A.areEqual(((MenuFolder)(((MenuItem)object1))).getFldid(), s)) {
                        object0 = object1;
                        break;
                    }
                }
                if(((MenuItem)object0) == null) {
                    return;
                }
                if(!(((MenuItem)object0) instanceof MenuFolder)) {
                    return;
                }
                Integer integer0 = B.indexOfOrNull(((List)b0.getValue()), ((MenuItem)object0));
                if(integer0 != null) {
                    Object object2 = b0.getValue();
                    MenuFolder menuItem$MenuFolder3 = MenuFolder.copy$default(((MenuFolder)(((MenuItem)object0))), null, null, null, null, false, 0x1F, null);
                    menuItem$MenuFolder3.toggle();
                    ((List)object2).set(((int)integer0), menuItem$MenuFolder3);
                    b0.setValue(object2);
                }
            }
        }
    }

    public final void unbind(F f0) {
        A.checkNotNullParameter(f0, "owner");
        this.j.removeSource(this.m);
        this.m.removeSource(this.l);
        this.h.removeObservers(f0);
        this.n.removeObservers(f0);
        this.n.removeSource(this.i);
        this.n.removeSource(this.j);
        this.n.removeSource(this.k);
        this.p.removeObservers(f0);
        this.q.removeObservers(f0);
        this.r.removeObservers(f0);
    }
}

