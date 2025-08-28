package net.daum.android.cafe.activity.write.article.draftlist;

import Ib.L2;
import Ib.M2;
import U7.l;
import U7.p;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;

public final class DraftAdapter extends y0 {
    public static final int $stable = 8;
    public final l c;
    public final l d;
    public Mode e;
    public final LinkedHashSet f;

    public DraftAdapter(l l0, l l1) {
        A.checkNotNullParameter(l0, "loadCdm");
        A.checkNotNullParameter(l1, "onSelectedCountChanged");
        super(b.INSTANCE);
        this.c = l0;
        this.d = l1;
        this.e = Mode.List;
        this.f = new LinkedHashSet();
    }

    public static final boolean access$isSelected(DraftAdapter draftAdapter0, DraftEntry draftEntry0) {
        Long long0 = draftEntry0.getId();
        return draftAdapter0.f.contains(long0);
    }

    public static final void access$updateSelectedIds(DraftAdapter draftAdapter0, boolean z, long v) {
        LinkedHashSet linkedHashSet0 = draftAdapter0.f;
        if(z) {
            linkedHashSet0.add(v);
        }
        else {
            linkedHashSet0.remove(v);
        }
        draftAdapter0.d.invoke(linkedHashSet0.size());
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return this.e.ordinal();
    }

    public final Set getSelectedIds() {
        return this.f;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof j) {
            Object object0 = this.a(v);
            A.checkNotNullExpressionValue(object0, "getItem(...)");
            ((j)z10).bind(((DraftEntry)object0));
            return;
        }
        if(z10 instanceof c) {
            Object object1 = this.a(v);
            A.checkNotNullExpressionValue(object1, "getItem(...)");
            ((c)z10).bind(((DraftEntry)object1), new l() {
                {
                    super(1, object0, DraftAdapter.class, "isSelected", "isSelected(Lnet/daum/android/cafe/activity/write/article/data/dto/DraftEntry;)Z", 0);
                }

                public final Boolean invoke(DraftEntry draftEntry0) {
                    A.checkNotNullParameter(draftEntry0, "p0");
                    return Boolean.valueOf(DraftAdapter.access$isSelected(((DraftAdapter)this.receiver), draftEntry0));
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((DraftEntry)object0));
                }
            });
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(a.$EnumSwitchMapping$0[Mode.Companion.get(v).ordinal()]) {
            case 1: {
                L2 l20 = L2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(l20, "inflate(...)");
                return new j(l20, this.c);
            }
            case 2: {
                M2 m20 = M2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(m20, "inflate(...)");
                return new c(m20, new p() {
                    {
                        super(2, object0, DraftAdapter.class, "updateSelectedIds", "updateSelectedIds(ZJ)V", 0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).longValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z, long v) {
                        DraftAdapter.access$updateSelectedIds(((DraftAdapter)this.receiver), z, v);
                    }
                });
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void selectAll() {
        int v = this.getItemCount();
        for(int v1 = 0; v1 < v; ++v1) {
            Long long0 = ((DraftEntry)this.a(v1)).getId();
            this.f.add(long0);
        }
        this.notifyDataSetChanged();
        Integer integer0 = this.getItemCount();
        this.d.invoke(integer0);
    }

    public final void setMode(Mode mode0) {
        A.checkNotNullParameter(mode0, "mode");
        this.e = mode0;
        this.unselectAll();
    }

    public final void unselectAll() {
        this.f.clear();
        this.notifyDataSetChanged();
        this.d.invoke(0);
    }
}

