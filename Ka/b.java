package ka;

import Ib.I1;
import Ld.g;
import U7.a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import la.c;
import net.daum.android.cafe.activity.myfeed.bookmark.Mode;
import net.daum.android.cafe.extension.S;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.util.z0;

public final class b extends g {
    public static final int $stable = 8;
    public final e f;
    public Mode g;
    public String h;
    public Set i;
    public Set j;
    public int k;

    public b(e e0, a a0) {
        A.checkNotNullParameter(e0, "itemClickListener");
        A.checkNotNullParameter(a0, "onLoadMore");
        super(new ka.a(), a0, 50);
        this.f = e0;
        this.g = Mode.List;
        this.h = "";
        this.i = T0.emptySet();
        this.j = T0.emptySet();
        this.setHasStableIds(true);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) {
        Long long0 = ((Bookmark)this.getCurrentList().get(v)).getId();
        A.checkNotNullExpressionValue(long0, "getId(...)");
        return long0.longValue();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView0);
        this.k = z0.getScreenWidth() - z0.dp2px(0x4F);
    }

    @Override  // Ld.g
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        super.onBindViewHolder(z10, v);
        if(z10 instanceof c) {
            Object object0 = this.a(v);
            boolean z = this.i.contains(((Bookmark)object0).getId());
            boolean z1 = z || this.i.size() < 100;
            A.checkNotNull(((Bookmark)object0));
            ((c)z10).bind(((Bookmark)object0), this.h, this.g, z, z1, this.j.contains(((Bookmark)object0).getId()));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        I1 i10 = I1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(i10, "inflate(...)");
        return new c(i10, this.k, this.f);
    }

    public final void setMode(Mode mode0) {
        A.checkNotNullParameter(mode0, "mode");
        this.g = mode0;
    }

    public final void setTagString(String s) {
        A.checkNotNullParameter(s, "tagString");
        this.h = s;
    }

    public final void submitPinedIds(Set set0) {
        A.checkNotNullParameter(set0, "set");
        Set set1 = S.diff(this.i, set0);
        this.j = set0;
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(set1.contains(((Bookmark)object0).getId())) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            this.notifyItemChanged(this.getCurrentList().indexOf(((Bookmark)object1)));
        }
    }

    public final void submitSelectedPositions(Set set0) {
        A.checkNotNullParameter(set0, "set");
        Set set1 = S.diff(this.i, set0);
        this.i = set0;
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(set1.contains(((Bookmark)object0).getId())) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            this.notifyItemChanged(this.getCurrentList().indexOf(((Bookmark)object1)));
        }
        if(this.i.size() >= 100) {
            List list1 = this.getCurrentList();
            A.checkNotNullExpressionValue(list1, "getCurrentList(...)");
            ArrayList arrayList1 = new ArrayList();
            for(Object object2: list1) {
                if(!this.i.contains(((Bookmark)object2).getId())) {
                    arrayList1.add(object2);
                }
            }
            for(Object object3: arrayList1) {
                this.notifyItemChanged(this.getCurrentList().indexOf(((Bookmark)object3)));
            }
        }
    }
}

