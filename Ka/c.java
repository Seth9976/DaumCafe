package ka;

import Ib.J1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import la.f;
import net.daum.android.cafe.activity.myfeed.bookmark.Mode;

public final class c extends y0 {
    public static final int $stable = 8;
    public final d c;
    public String d;
    public boolean e;
    public Mode f;

    public c(d d0) {
        A.checkNotNullParameter(d0, "itemClickListener");
        super(new a());
        this.c = d0;
        this.f = Mode.List;
        this.setHasStableIds(true);
    }

    @Override  // androidx.recyclerview.widget.y0
    public int getItemCount() {
        return 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof f) {
            ((f)z10).bind(this.e, this.d, this.f);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        J1 j10 = J1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(j10, "inflate(...)");
        return new f(j10, this.c);
    }

    public final void setMode(Mode mode0) {
        A.checkNotNullParameter(mode0, "mode");
        this.f = mode0;
        this.notifyItemChanged(0);
    }

    public final void submitHasTags(boolean z) {
        this.e = z;
        this.notifyDataSetChanged();
    }

    public final void submitTagString(String s) {
        this.d = s;
        this.notifyDataSetChanged();
    }
}

