package oa;

import Ld.h;
import U7.p;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import pa.x;

public final class f extends h {
    public static final int $stable = 8;
    public final p b;
    public FilterType c;
    public String d;
    public String[] e;

    public f(p p0) {
        A.checkNotNullParameter(p0, "onSelectListener");
        super();
        this.b = p0;
        this.c = FilterType.DEFAULT;
        this.d = "";
        this.e = new String[]{""};
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((x)z10), v);
    }

    public void onBindViewHolder(x x0, int v) {
        A.checkNotNullParameter(x0, "holder");
        x0.bind(this.c, this.d, this.e);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public x onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return x.Companion.create(viewGroup0, this.b);
    }

    public final void setKeyword(String s) {
        A.checkNotNullParameter(s, "keyword");
        if(!A.areEqual(this.d, s)) {
            this.d = s;
            this.notifySingleItemChanged();
        }
    }

    public final void setKeywordArray(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "keywordArray");
        this.e = arr_s;
        this.notifySingleItemChanged();
    }

    public final void setType(FilterType filterType0) {
        A.checkNotNullParameter(filterType0, "type");
        if(this.c != filterType0) {
            this.c = filterType0;
            this.notifySingleItemChanged();
        }
    }
}

