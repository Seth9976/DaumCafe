package oa;

import Ld.g;
import U7.a;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.adapter.SubscribeAdapter.ViewType;
import pa.c;
import pa.f;
import pa.j;
import pa.l;
import pa.p;
import pa.u;
import qa.d;
import qa.h;
import qa.k;
import qa.m;

public final class e extends g {
    public static final int $stable = 8;
    public final p f;
    public final c g;
    public final a h;

    public e(p p0, c c0, a a0, a a1) {
        A.checkNotNullParameter(p0, "onClickContentListener");
        A.checkNotNullParameter(c0, "onClickPopularListener");
        A.checkNotNullParameter(a0, "onReloadAd");
        A.checkNotNullParameter(a1, "onLoadMore");
        super(new b(), a1, 0, 4, null);
        this.f = p0;
        this.g = c0;
        this.h = a0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        m m0 = (m)this.a(v);
        if(m0 instanceof qa.g) {
            return SubscribeAdapter.ViewType.CONTENT.ordinal();
        }
        if(m0 instanceof d) {
            return SubscribeAdapter.ViewType.AD.ordinal();
        }
        if(m0 instanceof qa.e) {
            return SubscribeAdapter.ViewType.AD_PLACEHOLDER.ordinal();
        }
        if(m0 instanceof k) {
            return SubscribeAdapter.ViewType.POPULAR.ordinal();
        }
        if(!(m0 instanceof h)) {
            throw new NoWhenBranchMatchedException();
        }
        return SubscribeAdapter.ViewType.POPULAR_PLACEHOLDER.ordinal();
    }

    @Override  // Ld.g
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        super.onBindViewHolder(z10, v);
        int v1 = this.getItemViewType(v);
        switch(oa.d.$EnumSwitchMapping$0[SubscribeAdapter.ViewType.Companion.get(v1).ordinal()]) {
            case 1: {
                Object object0 = this.a(v);
                A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItem.FeedItem");
                ((u)z10).bind(((qa.g)object0), v);
                return;
            }
            case 2: {
                Object object1 = this.a(v);
                A.checkNotNull(object1, "null cannot be cast to non-null type net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItem.AdItem.Ad");
                ((l)z10).bind(((d)object1));
                return;
            }
            case 4: {
                Object object2 = this.a(v);
                A.checkNotNull(object2, "null cannot be cast to non-null type net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItem.PopularItem.Popular");
                ((pa.h)z10).bind(((k)object2));
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(oa.d.$EnumSwitchMapping$0[SubscribeAdapter.ViewType.Companion.get(v).ordinal()]) {
            case 1: {
                return u.Companion.create(viewGroup0, this.f);
            }
            case 2: {
                return l.Companion.create(viewGroup0, this.h);
            }
            case 3: {
                return j.Companion.create(viewGroup0);
            }
            case 4: {
                return pa.h.Companion.create(viewGroup0, this.g);
            }
            case 5: {
                return f.Companion.create(viewGroup0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

