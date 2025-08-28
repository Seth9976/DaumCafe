package net.daum.android.cafe.activity.select.fragment.adapter.type;

import Ib.m2;
import Ib.n2;
import Ib.o2;
import Ib.p2;
import U7.l;
import Wa.f;
import Ya.c;
import Za.b;
import ab.a;
import ab.d;
import ab.e;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.select.fragment.adapter.viewholder.HolderType;
import net.daum.android.cafe.model.hotply.BoardWithHotply;
import net.daum.android.cafe.model.hotply.BoardWithHotplys;

public final class o implements b {
    public static final int $stable;
    public final l a;

    public o(l l0) {
        A.checkNotNullParameter(l0, "onClickBoard");
        super();
        this.a = l0;
    }

    @Override  // Za.b
    public int getItemViewType(c c0, int v, boolean z) {
        A.checkNotNullParameter(c0, "adapter");
        BoardWithHotply boardWithHotply0 = (BoardWithHotply)c0.getData(v);
        if(boardWithHotply0 == null) {
            return v != 0 || c0.getHeaderCount() <= 0 || z ? HolderType.HeaderEnd.ordinal() : HolderType.Header.ordinal();
        }
        if(boardWithHotply0.isTitle()) {
            return HolderType.BoardGroup.ordinal();
        }
        return boardWithHotply0.isSeparator() ? HolderType.BoardSeperator.ordinal() : HolderType.BoardItem.ordinal();
    }

    @Override  // Za.b
    public String getSearchField(Object object0) {
        return this.getSearchField(((BoardWithHotply)object0));
    }

    public String getSearchField(BoardWithHotply boardWithHotply0) {
        A.checkNotNullParameter(boardWithHotply0, "item");
        if(boardWithHotply0.isTitle()) {
            return "";
        }
        String s = boardWithHotply0.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        return s;
    }

    @Override  // Za.b
    public List makeHeaderNestedList(Object object0) {
        return this.makeHeaderNestedList(((BoardWithHotplys)object0));
    }

    public List makeHeaderNestedList(BoardWithHotplys boardWithHotplys0) {
        A.checkNotNullParameter(boardWithHotplys0, "data");
        List list0 = new ArrayList();
        Iterator iterator0 = new ArrayList(this.makeMainList(boardWithHotplys0)).iterator();
        A.checkNotNullExpressionValue(iterator0, "iterator(...)");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            BoardWithHotply boardWithHotply0 = (BoardWithHotply)object0;
            if(boardWithHotply0.isFavoriteFolder()) {
                A.checkNotNull(boardWithHotply0);
                list0.add(boardWithHotply0);
            }
        }
        return list0;
    }

    @Override  // Za.b
    public List makeMainList(Object object0) {
        return this.makeMainList(((BoardWithHotplys)object0));
    }

    public List makeMainList(BoardWithHotplys boardWithHotplys0) {
        A.checkNotNullParameter(boardWithHotplys0, "data");
        List list0 = boardWithHotplys0.getBoard();
        A.checkNotNullExpressionValue(list0, "getBoard(...)");
        return list0;
    }

    @Override  // Za.b
    public List makeSumList(List list0, List list1) {
        A.checkNotNullParameter(list0, "headerList");
        A.checkNotNullParameter(list1, "mainList");
        List list2 = new ArrayList();
        if(list1.isEmpty()) {
            return list2;
        }
        if(!list0.isEmpty()) {
            list2.add(null);
            list2.addAll(list0);
        }
        BoardWithHotply boardWithHotply0 = (BoardWithHotply)list1.get(0);
        if(!boardWithHotply0.isSeparator() && !boardWithHotply0.isTitle()) {
            list2.add(null);
        }
        list2.addAll(list1);
        return list2;
    }

    @Override  // Za.b
    public void onBindViewHolder(c c0, z1 z10, int v) {
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(z10, "holder");
        f f0 = z10 instanceof f ? ((f)z10) : null;
        if(f0 != null) {
            f0.render(v, c0);
        }
    }

    @Override  // Za.b
    public z1 onCreateViewHolder(c c0, ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(n.$EnumSwitchMapping$0[HolderType.Companion.byViewType(v).ordinal()]) {
            case 1: {
                p2 p20 = p2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(p20, "inflate(...)");
                return new ab.b(p20);
            }
            case 2: {
                o2 o20 = o2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(o20, "inflate(...)");
                return new ab.c(o20);
            }
            case 3: {
                n2 n20 = n2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(n20, "inflate(...)");
                return new a(c0, n20);
            }
            case 4: {
                View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_select_board_seperator_no_boder, viewGroup0, false);
                A.checkNotNull(view0);
                return new e(view0);
            }
            default: {
                m2 m20 = m2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(m20, "inflate(...)");
                return new d(m20, this.a);
            }
        }
    }
}

