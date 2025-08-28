package net.daum.android.cafe.activity.select.fragment.adapter.type;

import Ib.q2;
import Ib.r2;
import Qb.m;
import Qb.z;
import U7.l;
import Ya.c;
import Za.b;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.CafesAndFavoriteTables;
import net.daum.android.cafe.v5.presentation.model.FavoriteTable;

public final class k implements b {
    public static final int $stable;
    public final l a;
    public final l b;

    public k(l l0, l l1) {
        A.checkNotNullParameter(l0, "onClickCafeItem");
        A.checkNotNullParameter(l1, "onClickTableItem");
        super();
        this.a = l0;
        this.b = l1;
    }

    @Override  // Za.b
    public int getItemViewType(c c0, int v, boolean z) {
        A.checkNotNullParameter(c0, "adapter");
        Object object0 = c0.getData(v);
        A.checkNotNull(object0);
        return ((g)object0).typeIdx();
    }

    public final l getOnClickCafeItem() {
        return this.a;
    }

    public final l getOnClickTableItem() {
        return this.b;
    }

    @Override  // Za.b
    public String getSearchField(Object object0) {
        return this.getSearchField(((g)object0));
    }

    public String getSearchField(g g0) {
        A.checkNotNullParameter(g0, "item");
        if(g0 instanceof d) {
            return ((d)g0).getCafe().getEscapedGrpname().toString();
        }
        return g0 instanceof f ? ((f)g0).getTable().getName() : "";
    }

    @Override  // Za.b
    public List makeHeaderNestedList(Object object0) {
        return this.makeHeaderNestedList(((CafesAndFavoriteTables)object0));
    }

    public List makeHeaderNestedList(CafesAndFavoriteTables cafesAndFavoriteTables0) {
        A.checkNotNullParameter(cafesAndFavoriteTables0, "data");
        return new ArrayList();
    }

    @Override  // Za.b
    public List makeMainList(Object object0) {
        return this.makeMainList(((CafesAndFavoriteTables)object0));
    }

    public List makeMainList(CafesAndFavoriteTables cafesAndFavoriteTables0) {
        A.checkNotNullParameter(cafesAndFavoriteTables0, "data");
        List list0 = new ArrayList();
        List list1 = cafesAndFavoriteTables0.getCafes().getFavoriteCafeList();
        A.checkNotNull(list1);
        if(!list1.isEmpty()) {
            list0.add(new e(Z0.HotplyNotiSettingFragment_favorite_cafe, list1.size()));
            for(Object object0: list1) {
                A.checkNotNull(((Cafe)object0));
                list0.add(new d(((Cafe)object0)));
            }
        }
        List list2 = cafesAndFavoriteTables0.getTables();
        if(!list2.isEmpty()) {
            list0.add(new e(Z0.section_title_favorite_table, list2.size()));
            for(Object object1: list2) {
                list0.add(new f(((FavoriteTable)object1)));
            }
        }
        List list3 = cafesAndFavoriteTables0.getCafes().getList();
        A.checkNotNull(list3);
        if(!list3.isEmpty()) {
            list0.add(new e(Z0.HotplyNotiSettingFragment_all_cafes, list3.size()));
            for(Object object2: list3) {
                A.checkNotNull(((Cafe)object2));
                list0.add(new d(((Cafe)object2)));
            }
        }
        return list0;
    }

    @Override  // Za.b
    public List makeSumList(List list0, List list1) {
        A.checkNotNullParameter(list0, "headerList");
        A.checkNotNullParameter(list1, "mainList");
        return list1;
    }

    @Override  // Za.b
    public void onBindViewHolder(c c0, z1 z10, int v) {
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(z10, "holder");
        g g0 = (g)c0.getData(v);
        if(z10 instanceof net.daum.android.cafe.activity.select.fragment.adapter.type.c) {
            A.checkNotNull(g0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.fragment.adapter.type.CafeAndTableSelectAdapter.Item.LabelType");
            r2 r20 = ((net.daum.android.cafe.activity.select.fragment.adapter.type.c)z10).getBinding();
            int v1 = ((e)g0).getResTitle();
            r20.tvTitle.setText(v1);
            r2 r21 = ((net.daum.android.cafe.activity.select.fragment.adapter.type.c)z10).getBinding();
            String s = String.valueOf(((e)g0).getCount());
            r21.tvCount.setText(s);
            return;
        }
        if(z10 instanceof net.daum.android.cafe.activity.select.fragment.adapter.type.b) {
            A.checkNotNull(g0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.fragment.adapter.type.CafeAndTableSelectAdapter.Item.CafeType");
            q2 q20 = ((net.daum.android.cafe.activity.select.fragment.adapter.type.b)z10).getBinding();
            String s1 = ((d)g0).getCafe().getEscapedGrpname().toString();
            q20.tvGrpname.setText(s1);
            q2 q21 = ((net.daum.android.cafe.activity.select.fragment.adapter.type.b)z10).getBinding();
            A.checkNotNullExpressionValue(q21.ivIcon, "ivIcon");
            String s2 = ((d)g0).getCafe().getIconImage();
            z z0 = z.Companion.getProfileCircleIcon();
            m.loadBitmap$default(q21.ivIcon, s2, z0, null, null, 12, null);
            q2 q22 = ((net.daum.android.cafe.activity.select.fragment.adapter.type.b)z10).getBinding();
            A.checkNotNullExpressionValue(q22.llWrapper, "llWrapper");
            a a0 = new a(0, this, ((d)g0));
            ViewKt.onClick$default(q22.llWrapper, 0L, 0, false, false, false, a0, 0x1F, null);
            return;
        }
        if(z10 instanceof i) {
            A.checkNotNull(g0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.fragment.adapter.type.CafeAndTableSelectAdapter.Item.OtableType");
            q2 q23 = ((i)z10).getBinding();
            String s3 = ((f)g0).getTable().tableName(ViewKt.context(((i)z10).getBinding()));
            q23.tvGrpname.setText(s3);
            q2 q24 = ((i)z10).getBinding();
            A.checkNotNullExpressionValue(q24.ivIcon, "ivIcon");
            String s4 = ((f)g0).getTable().getImage().getSmall();
            z z1 = z.Companion.getProfileCircleIcon();
            m.loadBitmap$default(q24.ivIcon, s4, z1, null, null, 12, null);
            q2 q25 = ((i)z10).getBinding();
            A.checkNotNullExpressionValue(q25.llWrapper, "llWrapper");
            a a1 = new a(1, this, ((f)g0));
            ViewKt.onClick$default(q25.llWrapper, 0L, 0, false, false, false, a1, 0x1F, null);
        }
    }

    @Override  // Za.b
    public z1 onCreateViewHolder(c c0, ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(j.$EnumSwitchMapping$0[CafeAndTableSelectAdapter.ItemType.Companion.of(v).ordinal()]) {
            case 1: {
                r2 r20 = r2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(r20, "inflate(...)");
                return new net.daum.android.cafe.activity.select.fragment.adapter.type.c(r20);
            }
            case 2: {
                q2 q20 = q2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(q20, "inflate(...)");
                return new net.daum.android.cafe.activity.select.fragment.adapter.type.b(q20);
            }
            case 3: {
                q2 q21 = q2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(q21, "inflate(...)");
                return new i(q21);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

