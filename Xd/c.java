package xd;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.a1;
import net.daum.android.cafe.util.z0;

public final class c extends Dialog {
    public final Context b;
    public final LinearLayout c;
    public final ImageView d;
    public final TextView e;

    public c(Context context0) {
        super(context0, a1.CafeProgressDialog);
        this.b = context0;
        LinearLayout linearLayout0 = (LinearLayout)((LayoutInflater)context0.getSystemService("layout_inflater")).inflate(V0.dialog_cafe_text_progress, null);
        this.c = linearLayout0;
        this.d = (ImageView)linearLayout0.findViewById(T0.dialog_cafe_text_progress_img_cup);
        this.e = (TextView)this.c.findViewById(T0.dialog_cafe_text_progress_text_count);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-2, -2);
        this.addContentView(this.c, viewGroup$LayoutParams0);
    }

    @Override  // android.app.Dialog
    public void dismiss() {
        try {
            super.dismiss();
            if(this.d != null && z0.isUIThread()) {
                this.d.clearAnimation();
            }
        }
        catch(Exception unused_ex) {
        }
    }

    @Override  // android.app.Dialog
    public void hide() {
        super.hide();
    }

    public void setText(String s) {
        Spanned spanned0 = Html.fromHtml(s);
        this.e.setText(spanned0);
    }

    @Override  // android.app.Dialog
    public void show() {
        try {
            super.show();
            Animation animation0 = AnimationUtils.loadAnimation(this.b, N0.loading);
            ImageView imageView0 = this.d;
            if(imageView0 != null) {
                imageView0.startAnimation(animation0);
            }
        }
        catch(Exception unused_ex) {
        }
    }

    public void showTextView(boolean z) {
        this.e.setVisibility((z ? 0 : 8));
    }
}

