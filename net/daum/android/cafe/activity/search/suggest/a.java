package net.daum.android.cafe.activity.search.suggest;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import wd.f;

public final class a extends z1 implements View.OnClickListener {
    public final f b;
    public TextView c;
    public TextView d;
    public ImageView e;

    public a(b b0, View view0, f f0) {
        A.checkNotNullParameter(view0, "itemView");
        A.checkNotNullParameter(f0, "itemClickListener");
        super(view0);
        this.b = f0;
        view0.setOnClickListener(this);
        View view1 = view0.findViewById(T0.item_search_history_text_title);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.TextView");
        this.c = (TextView)view1;
        View view2 = view0.findViewById(T0.item_search_history_text_date);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        this.d = (TextView)view2;
        View view3 = view0.findViewById(T0.item_search_history_button_clear);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.ImageView");
        this.e = (ImageView)view3;
        view0.findViewById(T0.item_search_history_button_clear).setOnClickListener(this);
    }

    public final ImageView getClearBtn() {
        return this.e;
    }

    public final TextView getDateText() {
        return this.d;
    }

    public final TextView getHistoryText() {
        return this.c;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        int v = this.getAdapterPosition();
        this.b.onItemClick(view0, v);
    }

    public final void setClearBtn(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "<set-?>");
        this.e = imageView0;
    }

    public final void setDateText(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.d = textView0;
    }

    public final void setHistoryText(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.c = textView0;
    }
}

