package net.daum.android.cafe.widget.list;

import Gd.b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.util.z0;

public class DefaultMoreListFooter extends LinearLayout implements b {
    public View b;
    public View c;
    public View d;
    public View e;
    public View f;

    public DefaultMoreListFooter(Context context0) {
        super(context0);
    }

    public DefaultMoreListFooter(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public final void a() {
        if(this.d.getVisibility() == 0) {
            this.b.setMinimumHeight(this.d.getHeight());
            return;
        }
        this.b.setMinimumHeight(z0.dp2px(0x30));
    }

    @Override  // Gd.b
    public void hideLoadingBar() {
        this.b.setVisibility(8);
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = this.findViewById(T0.list_footer_loading);
        ProgressBar progressBar0 = (ProgressBar)this.findViewById(T0.loadingbar_footer);
        this.d = this.findViewById(T0.list_footer_error_wrap);
        this.e = this.findViewById(T0.list_footer_error_loading);
        this.c = this.findViewById(T0.list_footer_more_wrap);
        this.f = this.findViewById(T0.list_footer_more_btn);
        TextView textView0 = (TextView)this.findViewById(T0.list_footer_message);
        z0.changeProgressColor(((ProgressBar)this.findViewById(T0.list_footer_error_loading_progressbar)), Q0.line_red);
    }

    @Override  // Gd.b
    public void setOnclickListener(View.OnClickListener view$OnClickListener0) {
        this.f.setOnClickListener(view$OnClickListener0);
    }

    @Override  // Gd.b
    public void showDefaultMessage(String s) {
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.e.setVisibility(8);
        this.d.setVisibility(8);
    }

    @Override  // Gd.b
    public void showErrorLoadingView() {
        this.c.setVisibility(8);
        this.b.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(0);
    }

    @Override  // Gd.b
    public void showErrorView() {
        this.a();
        this.c.setVisibility(8);
        this.b.setVisibility(8);
        this.e.setVisibility(8);
        this.d.setVisibility(0);
    }

    @Override  // Gd.b
    public void showLoadingBar() {
        this.a();
        this.c.setVisibility(8);
        this.e.setVisibility(8);
        this.b.setVisibility(0);
        this.d.setVisibility(8);
    }

    @Override  // Gd.b
    public void showMoreView(boolean z) {
        this.b.setVisibility(8);
        if(z) {
            this.c.setVisibility(0);
            return;
        }
        this.c.setVisibility(8);
    }
}

