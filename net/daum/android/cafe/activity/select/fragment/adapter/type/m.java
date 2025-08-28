package net.daum.android.cafe.activity.select.fragment.adapter.type;

import Ib.q2;
import Ib.r2;
import Ib.s2;
import U7.l;
import Wa.f;
import Ya.c;
import Za.b;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import bb.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.select.fragment.adapter.viewholder.HolderType;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.Cafes;

public final class m implements b {
    public static final int $stable;
    public final l a;

    public m(l l0) {
        A.checkNotNullParameter(l0, "onClickCafe");
        super();
        this.a = l0;
    }

    @Override  // Za.b
    public int getItemViewType(c c0, int v, boolean z) {
        A.checkNotNullParameter(c0, "adapter");
        if(c0.getHeaderCount() > 0 && !z) {
            if(v == 0) {
                return HolderType.Header.ordinal();
            }
            return v == (c0.getHeaderCount() <= 0 ? 0 : c0.getHeaderCount() + 1) ? HolderType.HeaderEnd.ordinal() : HolderType.CafeItem.ordinal();
        }
        return v != 0 || z ? HolderType.CafeItem.ordinal() : HolderType.HeaderEnd.ordinal();
    }

    @Override  // Za.b
    public String getSearchField(Object object0) {
        return this.getSearchField(((Cafe)object0));
    }

    public String getSearchField(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "item");
        Spanned spanned0 = cafe0.getEscapedGrpname();
        if(spanned0 != null) {
            String s = spanned0.toString();
            return s == null ? "" : s;
        }
        return "";
    }

    @Override  // Za.b
    public List makeHeaderNestedList(Object object0) {
        return this.makeHeaderNestedList(((Cafes)object0));
    }

    public List makeHeaderNestedList(Cafes cafes0) {
        A.checkNotNullParameter(cafes0, "data");
        List list0 = cafes0.getFavoriteCafeList();
        A.checkNotNullExpressionValue(list0, "getFavoriteCafeList(...)");
        return list0;
    }

    @Override  // Za.b
    public List makeMainList(Object object0) {
        return this.makeMainList(((Cafes)object0));
    }

    public List makeMainList(Cafes cafes0) {
        A.checkNotNullParameter(cafes0, "data");
        List list0 = cafes0.getList();
        A.checkNotNullExpressionValue(list0, "getList(...)");
        return list0;
    }

    @Override  // Za.b
    public List makeSumList(List list0, List list1) {
        A.checkNotNullParameter(list0, "headerList");
        A.checkNotNullParameter(list1, "mainList");
        List list2 = new ArrayList();
        if(!list0.isEmpty()) {
            list2.add(null);
            list2.addAll(list0);
        }
        list2.add(null);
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
        switch(net.daum.android.cafe.activity.select.fragment.adapter.type.l.$EnumSwitchMapping$0[HolderType.Companion.byViewType(v).ordinal()]) {
            case 1: {
                r2 r20 = r2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(r20, "inflate(...)");
                return new bb.b(r20);
            }
            case 2: {
                s2 s20 = s2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(s20, "inflate(...)");
                return new a(s20);
            }
            default: {
                q2 q20 = q2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(q20, "inflate(...)");
                return new bb.c(q20, this.a);
            }
        }
    }
}

