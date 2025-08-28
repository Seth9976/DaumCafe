package U6;

import B6.e;
import B6.f;
import android.app.Dialog;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public final class b extends Dialog implements View.OnClickListener {
    public final Button b;
    public final Button c;
    public final TextView d;
    public final TextView e;
    public final CheckBox f;
    public final ImageView g;
    public View.OnClickListener h;
    public View.OnClickListener i;

    public b(Context context0) {
        super(context0, 0x1030010);
        this.setContentView(f.emoticon_alert);
        this.f = (CheckBox)this.findViewById(e.cb_emoticon_dialog);
        this.e = (TextView)this.findViewById(e.tv_msg);
        this.d = (TextView)this.findViewById(e.tv_title);
        this.b = (Button)this.findViewById(e.btn_negative);
        this.c = (Button)this.findViewById(e.btn_positive);
        this.g = (ImageView)this.findViewById(e.iv_msg_img);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.findViewById(e.rl_dialog_bg).setOnClickListener(this);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0.getId() == e.btn_negative) {
            View.OnClickListener view$OnClickListener0 = this.h;
            if(view$OnClickListener0 != null) {
                view$OnClickListener0.onClick(this.b);
            }
        }
        else if(view0.getId() == e.btn_positive) {
            View.OnClickListener view$OnClickListener1 = this.i;
            if(view$OnClickListener1 != null) {
                view$OnClickListener1.onClick(this.c);
            }
        }
        this.dismiss();
    }

    public void setCheckBox(int v, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        this.f.setVisibility(0);
        this.f.setText(v);
        this.f.setOnCheckedChangeListener(compoundButton$OnCheckedChangeListener0);
    }

    public void setMessage(int v) {
        this.e.setText(v);
    }

    public void setMessage(String s) {
        this.e.setText(s);
    }

    public void setMsgIcon(int v, int v1, int v2) {
        this.g.setVisibility(0);
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)this.g.getLayoutParams();
        linearLayout$LayoutParams0.width = v1;
        linearLayout$LayoutParams0.height = v2;
        this.g.setLayoutParams(linearLayout$LayoutParams0);
        this.g.setImageResource(v);
    }

    public void setNegativeButton(int v, View.OnClickListener view$OnClickListener0) {
        this.h = view$OnClickListener0;
        this.b.setText(v);
    }

    public void setPositiveButton(int v, View.OnClickListener view$OnClickListener0) {
        this.i = view$OnClickListener0;
        this.c.setText(v);
    }

    @Override  // android.app.Dialog
    public void setTitle(int v) {
        this.d.setText(v);
    }

    public void setTitle(String s) {
        this.d.setText(s);
    }
}

