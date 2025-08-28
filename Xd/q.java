package xd;

import Ka.a;
import U7.l;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import l.b0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.a1;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;

public final class q extends b0 {
    public static final int $stable = 8;
    public final View g;
    public boolean h;
    public int i;

    public q(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, 0, null, 6, null);
    }

    public q(Context context0, int v) {
        A.checkNotNullParameter(context0, "context");
        this(context0, v, null, 4, null);
    }

    public q(Context context0, int v, View view0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(view0, "contentView");
        super(context0, v);
        this.g = view0;
        this.setContentView(view0, new ViewGroup.LayoutParams(-1, -1));
    }

    public q(Context context0, int v, View view0, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = a1.CafeAlertDialog;
        }
        if((v1 & 4) != 0) {
            view0 = View.inflate(context0, V0.cafe_flat_dialog_view, null);
            A.checkNotNullExpressionValue(view0, "inflate(...)");
        }
        this(context0, v, view0);
    }

    @Override  // l.b0
    public void dismiss() {
        try {
            super.dismiss();
        }
        catch(Exception unused_ex) {
        }
    }

    public final void e(int v, String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0, int v1) {
        View view0 = this.g;
        View view1 = view0.findViewById(v);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView)view1).setText(s);
        if(this.h) {
            ((TextView)view1).setTextSize(1, 14.0f);
        }
        ViewKt.onClick$default(((TextView)view1), 0L, 0, false, false, false, new a(dialogInterface$OnClickListener0, this, v1, 5), 0x1F, null);
        ((TextView)view1).setVisibility(0);
        if(v == T0.cafe_alert_btn) {
            View view2 = view0.findViewById(T0.cafe_alert_btn_top_border);
            if(view2 != null) {
                view2.setVisibility(0);
            }
        }
        j.applyAccessibilityInfo$default(((TextView)view1), G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
    }

    public final ListAdapter getAdapter() {
        View view0 = this.g.findViewById(T0.cafe_alert_list);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.ListView");
        return ((ListView)view0).getAdapter();
    }

    public final boolean isChecked() {
        CheckBox checkBox0 = (CheckBox)this.g.findViewById(T0.cafe_alert_checkbox);
        return ViewKt.isGone(checkBox0) ? false : checkBox0.isChecked();
    }

    public final void setAlertButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.e(T0.cafe_alert_btn, s, dialogInterface$OnClickListener0, -3);
    }

    @Override  // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if(!z) {
            this.getOnBackPressedDispatcher().addCallback(new p(true));  // 初始化器: Landroidx/activity/G;-><init>(Z)V
        }
    }

    public final void setCheckBox(String s, boolean z, l l0) {
        A.checkNotNullParameter(s, "text");
        CheckBox checkBox0 = (CheckBox)this.g.findViewById(T0.cafe_alert_checkbox);
        ViewKt.setVisible(checkBox0);
        checkBox0.setText(s);
        checkBox0.setChecked(z);
        checkBox0.setOnClickListener(new net.daum.android.cafe.activity.search.suggest.j(9, l0, checkBox0));
        if(this.h) {
            checkBox0.setTextSize(1, 14.0f);
        }
    }

    public final void setCustomTitleSize(int v) {
        this.i = v;
    }

    public final void setMessage(String s) {
        View view0 = this.g.findViewById(T0.cafe_alert_content);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView)view0).setText(s);
        if(this.h) {
            ((TextView)view0).setTextSize(1, 13.0f);
        }
        ((TextView)view0).setVisibility(0);
    }

    public final void setNegativeButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.e(T0.cafe_alert_negative_btn, s, dialogInterface$OnClickListener0, -2);
    }

    public final void setNeutralButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.e(T0.cafe_alert_neutral_btn, s, dialogInterface$OnClickListener0, -3);
    }

    public final void setPositiveButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.e(T0.cafe_alert_positive_btn, s, dialogInterface$OnClickListener0, -1);
    }

    public final void setTextSizeUseDP() {
        this.h = true;
    }

    @Override  // l.b0
    public void setTitle(int v) {
        this.setTitle(this.getContext().getResources().getText(v));
    }

    @Override  // l.b0
    public void setTitle(CharSequence charSequence0) {
        super.setTitle(charSequence0);
        View view0 = this.g.findViewById(T0.cafe_alert_title);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.TextView");
        if(charSequence0 != null) {
            if(this.h) {
                ((TextView)view0).setTextSize(1, 15.0f);
            }
            else {
                int v = this.i;
                if(v > 0) {
                    ((TextView)view0).setTextSize(((float)v));
                }
            }
            ((TextView)view0).setText(charSequence0);
            ((TextView)view0).setVisibility(0);
            return;
        }
        ((TextView)view0).setVisibility(8);
    }

    public final void setView(View view0) {
        View view1 = this.g.findViewById(T0.cafe_alert_contents_wrap);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup)view1).addView(view0, -1, -2);
    }

    @Override  // android.app.Dialog
    public void show() {
        try {
            super.show();
        }
        catch(Exception unused_ex) {
        }
    }
}

