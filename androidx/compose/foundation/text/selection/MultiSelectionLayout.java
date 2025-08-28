package androidx.compose.foundation.text.selection;

import B.e;
import U7.l;
import androidx.collection.C;
import androidx.collection.D;
import androidx.collection.U;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class MultiSelectionLayout implements z {
    public final androidx.collection.z a;
    public final List b;
    public final int c;
    public final int d;
    public final boolean e;
    public final o f;

    public MultiSelectionLayout(androidx.collection.z z0, List list0, int v, int v1, boolean z1, o o0) {
        super();
        this.a = z0;
        this.b = list0;
        this.c = v;
        this.d = v1;
        this.e = z1;
        this.f = o0;
        if(list0.size() <= 1) {
            throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + list0.size() + '.').toString());
        }
    }

    public static void a(U u0, o o0, m m0, int v, int v1) {
        o o1 = o0.getHandlesCrossed() ? m0.makeSingleLayoutSelection(v1, v) : m0.makeSingleLayoutSelection(v, v1);
        if(v > v1) {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + o1).toString());
        }
        u0.put(m0.getSelectableId(), o1);
    }

    public static final void access$createAndPutSubSelection(MultiSelectionLayout multiSelectionLayout0, U u0, o o0, m m0, int v, int v1) {
        multiSelectionLayout0.getClass();
        MultiSelectionLayout.a(u0, o0, m0, v, v1);
    }

    public final int b(long v) {
        try {
            return this.a.get(v);
        }
        catch(NoSuchElementException noSuchElementException0) {
            throw new IllegalStateException(e.m(v, "Invalid selectableId: "), noSuchElementException0);
        }
    }

    public final int c(int v, boolean z) {
        switch(h.$EnumSwitchMapping$0[this.getCrossStatus().ordinal()]) {
            case 1: {
                return v / 2;
            }
            case 2: {
                break;
            }
            case 3: {
                if(!z) {
                    return v / 2;
                }
                z = false;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return (v - !z) / 2;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public C createSubSelections(o o0) {
        if(o0.getStart().getSelectableId() == o0.getEnd().getSelectableId()) {
            if((!o0.getHandlesCrossed() || o0.getStart().getOffset() < o0.getEnd().getOffset()) && (o0.getHandlesCrossed() || o0.getStart().getOffset() > o0.getEnd().getOffset())) {
                throw new IllegalStateException(("unexpectedly miss-crossed selection: " + o0).toString());
            }
            return D.longObjectMapOf(o0.getStart().getSelectableId(), o0);
        }
        U u0 = D.mutableLongObjectMapOf();
        MultiSelectionLayout.a(u0, o0, this.getFirstInfo(), (o0.getHandlesCrossed() ? o0.getEnd() : o0.getStart()).getOffset(), this.getFirstInfo().getTextLength());
        this.forEachMiddleInfo(new l(u0, o0) {
            final o $selection;
            final U $this_apply;

            {
                MultiSelectionLayout.this = multiSelectionLayout0;
                this.$this_apply = u0;
                this.$selection = o0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((m)object0));
                return L.INSTANCE;
            }

            public final void invoke(m m0) {
                int v = m0.getTextLength();
                MultiSelectionLayout.access$createAndPutSubSelection(MultiSelectionLayout.this, this.$this_apply, this.$selection, m0, 0, v);
            }
        });
        MultiSelectionLayout.a(u0, o0, this.getLastInfo(), 0, (o0.getHandlesCrossed() ? o0.getStart() : o0.getEnd()).getOffset());
        return u0;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public void forEachMiddleInfo(l l0) {
        int v = this.b(this.getFirstInfo().getSelectableId());
        int v1 = this.b(this.getLastInfo().getSelectableId());
        int v2 = v + 1;
        if(v2 >= v1) {
            return;
        }
        while(v2 < v1) {
            l0.invoke(this.b.get(v2));
            ++v2;
        }
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public CrossStatus getCrossStatus() {
        if(this.getStartSlot() < this.getEndSlot()) {
            return CrossStatus.NOT_CROSSED;
        }
        return this.getStartSlot() <= this.getEndSlot() ? ((m)this.b.get(this.getStartSlot() / 2)).getRawCrossStatus() : CrossStatus.CROSSED;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.text.selection.z
    public m getCurrentInfo() {
        return this.isStartHandle() ? this.getStartInfo() : this.getEndInfo();
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public m getEndInfo() {
        int v = this.c(this.getEndSlot(), false);
        return (m)this.b.get(v);
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public int getEndSlot() {
        return this.d;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public m getFirstInfo() {
        return this.getCrossStatus() == CrossStatus.CROSSED ? this.getEndInfo() : this.getStartInfo();
    }

    public final List getInfoList() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public m getLastInfo() {
        return this.getCrossStatus() == CrossStatus.CROSSED ? this.getStartInfo() : this.getEndInfo();
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public o getPreviousSelection() {
        return this.f;
    }

    public final androidx.collection.z getSelectableIdToInfoListIndex() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public int getSize() {
        return this.b.size();
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public m getStartInfo() {
        int v = this.c(this.getStartSlot(), true);
        return (m)this.b.get(v);
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public int getStartSlot() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public boolean isStartHandle() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.text.selection.z
    public boolean shouldRecomputeSelection(z z0) {
        if(this.getPreviousSelection() != null && z0 != null && z0 instanceof MultiSelectionLayout && this.isStartHandle() == ((MultiSelectionLayout)z0).isStartHandle() && this.getStartSlot() == ((MultiSelectionLayout)z0).getStartSlot() && this.getEndSlot() == ((MultiSelectionLayout)z0).getEndSlot() && this.getSize() == ((MultiSelectionLayout)z0).getSize()) {
            List list0 = this.b;
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((m)list0.get(v1)).shouldRecomputeSelection(((m)((MultiSelectionLayout)z0).b.get(v1)))) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        stringBuilder0.append(this.isStartHandle());
        stringBuilder0.append(", startPosition=");
        boolean z = true;
        stringBuilder0.append(((float)(this.getStartSlot() + 1)) / 2.0f);
        stringBuilder0.append(", endPosition=");
        stringBuilder0.append(((float)(this.getEndSlot() + 1)) / 2.0f);
        stringBuilder0.append(", crossed=");
        stringBuilder0.append(this.getCrossStatus());
        stringBuilder0.append(", infos=");
        StringBuilder stringBuilder1 = new StringBuilder("[\n\t");
        List list0 = this.b;
        int v = list0.size();
        int v1 = 0;
        while(v1 < v) {
            m m0 = (m)list0.get(v1);
            if(z) {
                z = false;
            }
            else {
                stringBuilder1.append(",\n\t");
            }
            ++v1;
            stringBuilder1.append(v1 + " -> " + m0);
        }
        stringBuilder1.append("\n]");
        String s = stringBuilder1.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        stringBuilder0.append(s);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

