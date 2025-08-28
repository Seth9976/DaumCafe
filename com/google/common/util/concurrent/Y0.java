package com.google.common.util.concurrent;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.p3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class y0 extends w {
    public List q;

    public y0(ImmutableList immutableList0, boolean z) {
        super(immutableList0, z, true);
        List list0 = immutableList0.isEmpty() ? Collections.emptyList() : p3.newArrayListWithCapacity(immutableList0.size());
        for(int v = 0; v < immutableList0.size(); ++v) {
            list0.add(null);
        }
        this.q = list0;
        this.r();
    }

    public Object combine(List list0) {
        return this.combine(list0);
    }

    public List combine(List list0) {
        ArrayList arrayList0 = p3.newArrayListWithCapacity(list0.size());
        for(Object object0: list0) {
            z0 z00 = (z0)object0;
            arrayList0.add((z00 == null ? null : z00.a));
        }
        return Collections.unmodifiableList(arrayList0);
    }

    @Override  // com.google.common.util.concurrent.w
    public final void n(int v, Object object0) {
        List list0 = this.q;
        if(list0 != null) {
            z0 z00 = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
            z00.a = object0;
            list0.set(v, z00);
        }
    }

    @Override  // com.google.common.util.concurrent.w
    public final void p() {
        List list0 = this.q;
        if(list0 != null) {
            this.set(this.combine(list0));
        }
    }

    @Override  // com.google.common.util.concurrent.w
    public final void s(AggregateFuture.ReleaseResourcesReason aggregateFuture$ReleaseResourcesReason0) {
        j0.checkNotNull(aggregateFuture$ReleaseResourcesReason0);
        this.m = null;
        this.q = null;
    }
}

