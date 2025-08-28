package db;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.j;
import vd.a;
import vd.f;
import vd.g;

public final class o extends RelativeLayout implements f {
    public final TextView b;
    public final ImageView c;

    public o(Context context0) {
        super(context0);
        View.inflate(context0, V0.item_simple_text, this);
        this.b = (TextView)this.findViewById(T0.item_simple_text_name);
        this.c = (ImageView)this.findViewById(T0.item_simple_text_check);
    }

    @Override  // vd.f
    public void bind(a a0, Object object0, int v) {
        this.bind(a0, ((String)object0), v);
    }

    public void bind(a a0, String s, int v) {
        this.b.setText(s);
        if(((m)a0).getSelectedPosition() == v) {
            this.setSelectOn();
            return;
        }
        this.setSelectOff();
    }

    public static g getBuilder() {
        return new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public void setSelectOff() {
        this.c.setImageResource(S0.ico_16_radio_off);
        j.setContentDescriptionWith(this, Z0.acc_radio_button_info_selected_off, new Object[]{this.b.getText().toString()});
    }

    public void setSelectOn() {
        this.c.setImageResource(S0.ico_16_radio_on);
        j.setContentDescriptionWith(this, Z0.acc_radio_button_info_selected_on, new Object[]{this.b.getText().toString()});
    }
}

