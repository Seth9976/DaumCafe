package xd;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import com.lsjwzh.widget.materialloadingprogressbar.CircleProgressBar;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.a1;
import xc.b;

public final class u extends Dialog implements b {
    public RelativeLayout b;
    public CircleProgressBar c;

    public u(Context context0) {
        super(context0, a1.CafeProgressDialog);
        RelativeLayout relativeLayout0 = (RelativeLayout)LayoutInflater.from(context0).inflate(V0.meterial_progress_dialog, null, false);
        this.b = relativeLayout0;
        this.c = (CircleProgressBar)relativeLayout0.findViewById(T0.circle_progress_bar);
        this.addContentView(this.b, new ViewGroup.LayoutParams(-2, -2));
    }

    @Override  // android.app.Dialog
    public void dismiss() {
        this.c.setVisibility(4);
        this.c.clearAnimation();
        super.dismiss();
    }

    @Override  // android.app.Dialog
    public void hide() {
        super.hide();
        this.c.setVisibility(4);
    }

    @Override  // xc.b
    public void release() {
        this.dismiss();
        this.b = null;
        this.c = null;
    }

    @Override  // android.app.Dialog
    public void show() {
        super.show();
        this.c.setVisibility(0);
    }
}

