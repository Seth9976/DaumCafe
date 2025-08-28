package net.daum.android.cafe.activity.cafe.admin.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public class StatisticalCntView extends LinearLayout {
    public TextView b;
    public TextView c;

    public StatisticalCntView(Context context0) {
        super(context0);
        this.a();
    }

    public StatisticalCntView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a();
    }

    public StatisticalCntView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.a();
    }

    public final void a() {
        View.inflate(this.getContext(), V0.view_statistical_cnt, this);
        this.b = (TextView)this.findViewById(T0.view_text_statistical_title);
        this.c = (TextView)this.findViewById(T0.view_text_statistical_cnt);
    }

    public void setText(String s) {
        this.c.setText(s);
    }

    public void setTitle(String s) {
        this.b.setText(s);
    }
}

