package com.kakao.adfit.d;

import L1.a;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class i extends a {
    private List a;
    private View b;

    public i(List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.a = list0;
    }

    public final int a() {
        return this.a.size();
    }

    // 去混淆评级： 低(20)
    public final int a(int v) {
        return this.b() ? v % this.a() : v;
    }

    public abstract View a(ViewGroup arg1);

    public abstract void a(View arg1, int arg2);

    public final void a(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.a = list0;
    }

    public final Object b(int v) {
        int v1 = this.a(v);
        return s0.getOrNull(this.a, v1);
    }

    public final boolean b() {
        return this.a() > 1;
    }

    public final List c() {
        return this.a;
    }

    @Override  // L1.a
    public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
        A.checkNotNullParameter(viewGroup0, "container");
        A.checkNotNullParameter(object0, "object");
        viewGroup0.removeView(((View)object0));
        this.b = (View)object0;
    }

    // 去混淆评级： 低(20)
    @Override  // L1.a
    public int getCount() {
        return this.b() ? 0x7FFFFFFF : this.a();
    }

    @Override  // L1.a
    public int getItemPosition(Object object0) {
        A.checkNotNullParameter(object0, "object");
        return -2;
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "container");
        Object object0 = this.b;
        if(object0 == null) {
            object0 = this.a(viewGroup0);
        }
        else {
            this.b = null;
        }
        this.a(((View)object0), v);
        viewGroup0.addView(((View)object0));
        return object0;
    }

    @Override  // L1.a
    public boolean isViewFromObject(View view0, Object object0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(object0, "object");
        return A.areEqual(view0, object0);
    }
}

