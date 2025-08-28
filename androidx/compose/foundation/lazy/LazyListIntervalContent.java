package androidx.compose.foundation.lazy;

import U7.l;
import U7.q;
import U7.r;
import androidx.compose.foundation.lazy.layout.h;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.f;

public final class LazyListIntervalContent extends v implements LazyListScope {
    public static final int $stable = 8;
    public final i0 a;
    public ArrayList b;

    public LazyListIntervalContent(l l0) {
        super();
        this.a = new i0();
        l0.invoke(this);
    }

    public final List getHeaderIndexes() {
        return this.b == null ? h0.emptyList() : this.b;
    }

    @Override  // androidx.compose.foundation.lazy.layout.v
    public h getIntervals() {
        return this.getIntervals();
    }

    public i0 getIntervals() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.LazyListScope
    @f
    public void item(Object object0, q q0) {
        LazyListScope.super.item(object0, q0);
    }

    @Override  // androidx.compose.foundation.lazy.LazyListScope
    public void item(Object object0, Object object1, q q0) {
        this.getIntervals().addInterval(1, new j((object0 == null ? null : new l() {
            final Object $key;

            {
                this.$key = object0;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$key;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }), new l() {
            final Object $contentType;

            {
                this.$contentType = object0;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$contentType;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(-1010194746, true, new r() {
            final q $content;

            {
                this.$content = q0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                if((v1 & 6) == 0) {
                    v1 |= (((s)o0).changed(b0) ? 4 : 2);
                }
                if((v1 & 0x83) == 130 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(b0, o0, ((int)(v1 & 14)));
            }
        })));
    }

    @Override  // androidx.compose.foundation.lazy.LazyListScope
    public void items(int v, l l0, l l1, r r0) {
        this.getIntervals().addInterval(v, new j(l0, l1, r0));
    }

    @Override  // androidx.compose.foundation.lazy.LazyListScope
    @f
    public void items(int v, l l0, r r0) {
        LazyListScope.super.items(v, l0, r0);
    }

    @Override  // androidx.compose.foundation.lazy.LazyListScope
    public void stickyHeader(Object object0, Object object1, q q0) {
        ArrayList arrayList0 = this.b;
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
            this.b = arrayList0;
        }
        arrayList0.add(this.getIntervals().getSize());
        this.item(object0, object1, q0);
    }
}

