package androidx.compose.foundation.lazy.grid;

import U7.l;
import Z7.B;
import androidx.compose.foundation.lazy.layout.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;

public final class LazyGridSpanLayoutProvider {
    public static final int $stable = 8;
    public final LazyGridIntervalContent a;
    public final ArrayList b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final ArrayList g;
    public List h;
    public int i;

    public LazyGridSpanLayoutProvider(LazyGridIntervalContent lazyGridIntervalContent0) {
        super();
        this.a = lazyGridIntervalContent0;
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(new G(0, 0, 2, null));
        this.b = arrayList0;
        this.f = -1;
        this.g = new ArrayList();
        this.h = h0.emptyList();
    }

    public final int a() {
        return ((int)Math.sqrt(((double)this.getTotalSize()) * 1.0 / ((double)this.i))) + 1;
    }

    public final I getLineConfiguration(int v) {
        boolean z = true;
        if(!this.a.getHasCustomSpans$foundation_release()) {
            int v2 = v * this.i;
            int v3 = B.coerceAtLeast(B.coerceAtMost(this.i, this.getTotalSize() - v2), 0);
            if(v3 == this.h.size()) {
                return new I(v2, this.h);
            }
            ArrayList arrayList0 = new ArrayList(v3);
            for(int v1 = 0; v1 < v3; ++v1) {
                arrayList0.add(e.box-impl(F.GridItemSpan(1)));
            }
            this.h = arrayList0;
            return new I(v2, arrayList0);
        }
        ArrayList arrayList1 = this.b;
        int v4 = Math.min(v / this.a(), arrayList1.size() - 1);
        int v5 = this.a() * v4;
        int v6 = ((G)arrayList1.get(v4)).getFirstItemIndex();
        int v7 = ((G)arrayList1.get(v4)).getFirstItemKnownSpan();
        int v8 = this.c;
        ArrayList arrayList2 = this.g;
        if(v5 <= v8 && v8 <= v) {
            v6 = this.d;
            v7 = this.e;
            v5 = v8;
        }
        else if(v4 == this.f) {
            int v9 = v - v5;
            if(v9 < arrayList2.size()) {
                v6 = ((Number)arrayList2.get(v9)).intValue();
                v5 = v;
                v7 = 0;
            }
        }
        if(v5 % this.a() == 0 && (2 <= v - v5 && v - v5 < this.a())) {
            this.f = v4;
            arrayList2.clear();
        }
        else {
            z = false;
        }
        if(v5 > v) {
            throw new IllegalStateException("currentLine > lineIndex");
        }
        while(v5 < v && v6 < this.getTotalSize()) {
            if(z) {
                arrayList2.add(v6);
            }
            int v10 = 0;
            while(v10 < this.i && v6 < this.getTotalSize()) {
                if(v7 == 0) {
                    v7 = this.spanOf(v6, this.i - v10);
                }
                v10 += v7;
                if(v10 > this.i) {
                    break;
                }
                ++v6;
                v7 = 0;
            }
            ++v5;
            if(v5 % this.a() == 0 && v6 < this.getTotalSize()) {
                if(arrayList1.size() != v5 / this.a()) {
                    throw new IllegalStateException("invalid starting point");
                }
                arrayList1.add(new G(v6, v7));
            }
        }
        this.c = v;
        this.d = v6;
        this.e = v7;
        ArrayList arrayList3 = new ArrayList();
        int v11 = 0;
        int v12 = v6;
        while(v11 < this.i && v12 < this.getTotalSize()) {
            if(v7 == 0) {
                v7 = this.spanOf(v12, this.i - v11);
            }
            v11 += v7;
            if(v11 > this.i) {
                break;
            }
            ++v12;
            arrayList3.add(e.box-impl(F.GridItemSpan(v7)));
            v7 = 0;
        }
        return new I(v6, arrayList3);
    }

    public final int getLineIndexOfItem(int v) {
        if(this.getTotalSize() <= 0) {
            return 0;
        }
        if(v >= this.getTotalSize()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if(!this.a.getHasCustomSpans$foundation_release()) {
            return v / this.i;
        }
        ArrayList arrayList0 = this.b;
        int v1 = h0.binarySearch$default(arrayList0, 0, 0, new l() {
            final int $itemIndex;

            {
                this.$itemIndex = v;
                super(1);
            }

            public final Integer invoke(G g0) {
                return (int)(g0.getFirstItemIndex() - this.$itemIndex);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((G)object0));
            }
        }, 3, null);
        if(v1 < 0) {
            v1 = -v1 - 2;
        }
        int v2 = this.a() * v1;
        int v3 = ((G)arrayList0.get(v1)).getFirstItemIndex();
        if(v3 > v) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int v4 = 0;
        while(v3 < v) {
            int v5 = this.spanOf(v3, this.i - v4);
            v4 += v5;
            int v6 = this.i;
            if(v4 >= v6) {
                if(v4 == v6) {
                    ++v2;
                    v4 = 0;
                }
                else {
                    ++v2;
                    v4 = v5;
                }
            }
            if(v2 % this.a() == 0 && v2 / this.a() >= arrayList0.size()) {
                arrayList0.add(new G(v3 + 1 - (v4 <= 0 ? 0 : 1), 0, 2, null));
            }
            ++v3;
        }
        return this.spanOf(v, this.i - v4) + v4 <= this.i ? v2 : v2 + 1;
    }

    public final int getSlotsPerLine() {
        return this.i;
    }

    public final int getTotalSize() {
        return this.a.getIntervals().getSize();
    }

    public final void setSlotsPerLine(int v) {
        if(v != this.i) {
            this.i = v;
            this.b.clear();
            G g0 = new G(0, 0, 2, null);
            this.b.add(g0);
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = -1;
            this.g.clear();
        }
    }

    public final int spanOf(int v, int v1) {
        H.INSTANCE.setMaxCurrentLineSpan(v1);
        H.INSTANCE.setMaxLineSpan(this.i);
        g g0 = this.a.getIntervals().get(v);
        return e.getCurrentLineSpan-impl(((e)((j)g0.getValue()).getSpan().invoke(H.INSTANCE, ((int)(v - g0.getStartIndex())))).unbox-impl());
    }
}

