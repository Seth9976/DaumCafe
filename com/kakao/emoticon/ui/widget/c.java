package com.kakao.emoticon.ui.widget;

import B6.f;
import Q6.d;
import S6.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.emoticon.net.response.Emoticon;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class c extends Q0 {
    public final ArrayList b;
    public final Emoticon c;
    public final b d;

    public c(Emoticon emoticon0, b b0) {
        A.checkNotNullParameter(emoticon0, "emoticon");
        A.checkNotNullParameter(b0, "emoticonClickListener");
        super();
        this.c = emoticon0;
        this.d = b0;
        ArrayList arrayList0 = new ArrayList();
        if(emoticon0 != null) {
            int v = emoticon0.getResourceCount();
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    arrayList0.add(new d(emoticon0.getId(), v1));
                    if(v1 == v) {
                        break;
                    }
                }
            }
        }
        this.b = arrayList0;
    }

    public static final Emoticon access$getEmoticon$p(c c0) {
        return c0.c;
    }

    public static final b access$getEmoticonClickListener$p(c c0) {
        return c0.d;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size();
    }

    public final List getItems() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((com.kakao.emoticon.ui.widget.b)z10), v);
    }

    public void onBindViewHolder(com.kakao.emoticon.ui.widget.b b0, int v) {
        A.checkNotNullParameter(b0, "holder");
        b0.bind(((d)this.b.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public com.kakao.emoticon.ui.widget.b onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(f.default_emoticon_grid_item, viewGroup0, false);
        A.checkNotNullExpressionValue(view0, "LayoutInflater.from(pare…grid_item, parent, false)");
        return new com.kakao.emoticon.ui.widget.b(this, view0);
    }
}

