package net.daum.android.cafe.activity.popular.adapter;

import Fa.C;
import Fa.T;
import Fa.m;
import Fa.z;
import U7.l;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.a;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularCategory;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.model.popular.PopularPage;

public final class PopularListAdapter extends Q0 {
    public static final int $stable;
    public static final o Companion;
    public final PopularCategoryType b;
    public PopularPage c;
    public final b d;
    public final l e;
    public PopularCategory f;

    static {
        PopularListAdapter.Companion = new o(null);
        PopularListAdapter.$stable = 8;
    }

    public PopularListAdapter(PopularCategoryType popularCategoryType0, PopularPage popularPage0, b b0, l l0) {
        A.checkNotNullParameter(popularCategoryType0, "categoryType");
        A.checkNotNullParameter(popularPage0, "popularPage");
        A.checkNotNullParameter(b0, "readState");
        A.checkNotNullParameter(l0, "action");
        super();
        this.b = popularCategoryType0;
        this.c = popularPage0;
        this.d = b0;
        this.e = l0;
    }

    public static final void access$onClickArticle(PopularListAdapter popularListAdapter0, int v) {
        Object object0 = popularListAdapter0.c.getCards().get(v);
        A.checkNotNullExpressionValue(object0, "get(...)");
        c c0 = new c(popularListAdapter0.c.getCategory(), ((PopularCard)object0));
        popularListAdapter0.e.invoke(c0);
        int v1 = p.$EnumSwitchMapping$0[((PopularCard)object0).getCardType().ordinal()];
        switch(v1) {
            case 1: {
                int v2 = ((PopularCard)object0).getContent().getRnum();
                Map map0 = new a().popularRank(String.valueOf(v2)).build();
                int v3 = p.$EnumSwitchMapping$1[popularListAdapter0.b.ordinal()];
                if(v3 != 1) {
                    switch(v3) {
                        case 2: {
                            t.click(Section.top, Page.hot_article, Layer.weekly_article_title, map0);
                            return;
                        }
                        case 3: {
                            t.click(Section.top, Page.hot_article, Layer.monthly_article_title, map0);
                            return;
                        }
                        default: {
                            return;
                        }
                    }
                }
                t.click(Section.top, Page.hot_article, Layer.realtime_article_title, map0);
                break;
            }
            case 3: {
                t.click$default(Section.top, Page.hot_article, Layer.recommend_content, null, null, null, 56, null);
                return;
            label_9:
                if(v1 == 4) {
                    t.click$default(Section.top, Page.hot_article, Layer.recommend_banner, null, null, null, 56, null);
                    return;
                }
                break;
            }
            default: {
                goto label_9;
            }
        }
    }

    public static final void access$onClickFooter(PopularListAdapter popularListAdapter0) {
        popularListAdapter0.getClass();
        t.click$default(Section.top, Page.hot_article, Layer.top_btn, null, null, null, 56, null);
        popularListAdapter0.e.invoke(g.INSTANCE);
    }

    public static final void access$onClickTableInnerItem(PopularListAdapter popularListAdapter0, int v, int v1) {
        PopularContent popularContent0 = ((PopularCard)popularListAdapter0.c.getCards().get(v)).getContent();
        A.checkNotNull(popularContent0);
        List list0 = popularContent0.getList();
        A.checkNotNull(list0);
        d d0 = new d(((PopularContent)list0.get(v1)));
        popularListAdapter0.e.invoke(d0);
        t.click$default(Section.top, Page.hot_article, Layer.table_post_title, null, null, null, 56, null);
    }

    public static final void access$onClickTableListHeader(PopularListAdapter popularListAdapter0, int v) {
        h h0 = new h(v, popularListAdapter0.b);
        popularListAdapter0.e.invoke(h0);
        t.click$default(Section.top, Page.hot_article, Layer.table_refresh, null, null, null, 56, null);
    }

    public static final void access$onReloadAd(PopularListAdapter popularListAdapter0) {
        popularListAdapter0.e.invoke(i.INSTANCE);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.getCards().size() == 0 || this.c.getCards().size() < this.c.getTotalCount() ? this.c.getCards().size() + 0x1F : this.c.getCards().size() + 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(this.getItemCount() == v + 1 && this.f != null && this.b == PopularCategoryType.CATEGORY_DAILY) {
            return PopularCardType.TYPE_DAILY_LAST.getViewType();
        }
        if(this.getItemCount() == v + 1) {
            return PopularCardType.TYPE_LAST.getViewType();
        }
        return v < this.c.getCards().size() ? ((PopularCard)this.c.getCards().get(v)).getViewType() : PopularCardType.TYPE_MORE.getViewType();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        Fa.A a0 = null;
        if(this.getItemCount() == v + 1) {
            PopularCategory popularCategory0 = this.f;
            if(popularCategory0 == null || this.b != PopularCategoryType.CATEGORY_DAILY) {
                goto label_11;
            }
            else {
                A.checkNotNull(popularCategory0);
                net.daum.android.cafe.activity.popular.adapter.b b0 = new net.daum.android.cafe.activity.popular.adapter.b(popularCategory0.getDesc(), new Aa.b(27, this, popularCategory0));
                C c0 = z10 instanceof C ? ((C)z10) : null;
                if(c0 != null) {
                    net.daum.android.cafe.v5.presentation.base.d.bind$default(c0, b0, 0, 2, null);
                }
            }
        }
        else {
        label_11:
            if(this.getItemCount() != v + 1) {
                if(v < this.c.getCards().size()) {
                    Object object0 = this.c.getCards().get(v);
                    A.checkNotNullExpressionValue(object0, "get(...)");
                    if(A.areEqual(PopularCardType.TYPE_NATIVE_AD.getType(), ((PopularCard)object0).getType()) || A.areEqual(PopularCardType.TYPE_BANNER_AD.getType(), ((PopularCard)object0).getType())) {
                        Object object2 = this.c.getCards().get(v);
                        A.checkNotNullExpressionValue(object2, "get(...)");
                        net.daum.android.cafe.v5.presentation.screen.composable.ad.i i0 = ((PopularCard)object2).getCafeAdState();
                        m m0 = z10 instanceof m ? ((m)z10) : null;
                        if(m0 != null) {
                            net.daum.android.cafe.v5.presentation.base.d.bind$default(m0, i0, 0, 2, null);
                        }
                    }
                    else {
                        Object object1 = this.c.getCards().get(v);
                        A.checkNotNullExpressionValue(object1, "get(...)");
                        PopularContent popularContent0 = ((PopularCard)object1).getContent();
                        if(popularContent0 != null) {
                            if(z10 instanceof Fa.A) {
                                a0 = (Fa.A)z10;
                            }
                            if(a0 != null) {
                                a0.bind(PopularContent.copy$default(popularContent0, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFF, null), v);
                            }
                        }
                    }
                }
                else if(this.c.getCards().size() > 0 && !this.c.getCategory().isRequestingNextPage()) {
                    this.c.getCategory().setRequestPage();
                    e e0 = new e(this.c.getCategory().getType(), this.c.getCategory().getId(), this.c.getCategory().getRequestPage());
                    this.e.invoke(e0);
                }
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(p.$EnumSwitchMapping$0[PopularCardType.Companion.byViewType(v).ordinal()]) {
            case 1: 
            case 2: {
                androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x4D97081C, true, new k(this, 0));
                return z.create$default(Fa.A.Companion, viewGroup0, null, a0, 2, null);
            }
            case 3: {
                androidx.compose.runtime.internal.a a1 = androidx.compose.runtime.internal.b.composableLambdaInstance(0xE777F393, true, new k(this, 1));
                return z.create$default(Fa.A.Companion, viewGroup0, null, a1, 2, null);
            }
            case 4: {
                androidx.compose.runtime.internal.a a2 = androidx.compose.runtime.internal.b.composableLambdaInstance(-239155180, true, new k(this, 2));
                return z.create$default(Fa.A.Companion, viewGroup0, null, a2, 2, null);
            }
            case 5: {
                androidx.compose.runtime.internal.a a3 = androidx.compose.runtime.internal.b.composableLambdaInstance(0xFC059C95, true, new k(this, 3));
                return z.create$default(Fa.A.Companion, viewGroup0, null, a3, 2, null);
            }
            case 6: {
                androidx.compose.runtime.internal.a a4 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x664E370C, true, new net.daum.android.cafe.activity.popular.adapter.l(this, 0));
                return m.Companion.create(viewGroup0, a4);
            }
            case 7: {
                androidx.compose.runtime.internal.a a5 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x70950B8D, true, new net.daum.android.cafe.activity.popular.adapter.l(this, 1));
                return m.Companion.create(viewGroup0, a5);
            }
            case 8: {
                return T.Companion.create(viewGroup0, net.daum.android.cafe.activity.popular.adapter.a.INSTANCE.getLambda$831901939$app_prodRelease());
            }
            case 9: {
                return C.Companion.create(viewGroup0);
            }
            case 10: {
                androidx.compose.runtime.internal.a a6 = androidx.compose.runtime.internal.b.composableLambdaInstance(1176730101, true, new net.daum.android.cafe.activity.popular.adapter.m(this));
                return T.Companion.create(viewGroup0, a6);
            }
            default: {
                return new D6.i(new View(viewGroup0.getContext()));  // 初始化器: Landroidx/recyclerview/widget/z1;-><init>(Landroid/view/View;)V
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.1.1.1 extends FunctionReferenceImpl implements l {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.1.1.1(Object object0) {
                super(1, object0, PopularListAdapter.class, "onClickArticle", "onClickArticle(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                PopularListAdapter.access$onClickArticle(((PopularListAdapter)this.receiver), v);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.2.1.1 extends FunctionReferenceImpl implements l {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.2.1.1(Object object0) {
                super(1, object0, PopularListAdapter.class, "onClickArticle", "onClickArticle(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                PopularListAdapter.access$onClickArticle(((PopularListAdapter)this.receiver), v);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.3.1.1 extends FunctionReferenceImpl implements l {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.3.1.1(Object object0) {
                super(1, object0, PopularListAdapter.class, "onClickArticle", "onClickArticle(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                PopularListAdapter.access$onClickArticle(((PopularListAdapter)this.receiver), v);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.4.1.1 extends FunctionReferenceImpl implements U7.p {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.4.1.1(Object object0) {
                super(2, object0, PopularListAdapter.class, "onClickTableInnerItem", "onClickTableInnerItem(II)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, int v1) {
                PopularListAdapter.access$onClickTableInnerItem(((PopularListAdapter)this.receiver), v, v1);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.4.2.1 extends FunctionReferenceImpl implements l {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.4.2.1(Object object0) {
                super(1, object0, PopularListAdapter.class, "onClickTableListHeader", "onClickTableListHeader(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                PopularListAdapter.access$onClickTableListHeader(((PopularListAdapter)this.receiver), v);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.5.2.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.5.2.1(Object object0) {
                super(0, object0, PopularListAdapter.class, "onReloadAd", "onReloadAd()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PopularListAdapter.access$onReloadAd(((PopularListAdapter)this.receiver));
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.6.2.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.6.2.1(Object object0) {
                super(0, object0, PopularListAdapter.class, "onReloadAd", "onReloadAd()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PopularListAdapter.access$onReloadAd(((PopularListAdapter)this.receiver));
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.7.1.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.7.1.1(Object object0) {
                super(0, object0, PopularListAdapter.class, "onClickFooter", "onClickFooter()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PopularListAdapter.access$onClickFooter(((PopularListAdapter)this.receiver));
            }
        }

    }

    public final void setItems(PopularPage popularPage0, PopularCategory popularCategory0) {
        A.checkNotNullParameter(popularPage0, "popularPage");
        this.c = popularPage0;
        this.f = popularCategory0;
        this.notifyDataSetChanged();
    }
}

