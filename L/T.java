package l;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import k.a;

public final class t extends b0 implements DialogInterface {
    public final r g;

    public t(Context context0, int v) {
        super(context0, t.e(context0, v));
        this.g = new r(this.getContext(), this, this.getWindow());
    }

    public static int e(Context context0, int v) {
        if((v >>> 24 & 0xFF) >= 1) {
            return v;
        }
        TypedValue typedValue0 = new TypedValue();
        context0.getTheme().resolveAttribute(a.alertDialogTheme, typedValue0, true);
        return typedValue0.resourceId;
    }

    public Button getButton(int v) {
        return this.g.getButton(v);
    }

    public ListView getListView() {
        return this.g.getListView();
    }

    @Override  // l.b0
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.g.installContent();
    }

    // 去混淆评级： 低(20)
    @Override  // android.app.Dialog
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        return this.g.onKeyDown(v, keyEvent0) ? true : super.onKeyDown(v, keyEvent0);
    }

    // 去混淆评级： 低(20)
    @Override  // android.app.Dialog
    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
        return this.g.onKeyUp(v, keyEvent0) ? true : super.onKeyUp(v, keyEvent0);
    }

    public void setButton(int v, CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.g.setButton(v, charSequence0, dialogInterface$OnClickListener0, null, null);
    }

    public void setButton(int v, CharSequence charSequence0, Drawable drawable0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.g.setButton(v, charSequence0, dialogInterface$OnClickListener0, null, drawable0);
    }

    public void setButton(int v, CharSequence charSequence0, Message message0) {
        this.g.setButton(v, charSequence0, null, message0, null);
    }

    public void setCustomTitle(View view0) {
        this.g.setCustomTitle(view0);
    }

    public void setIcon(int v) {
        this.g.setIcon(v);
    }

    public void setIcon(Drawable drawable0) {
        this.g.setIcon(drawable0);
    }

    public void setIconAttribute(int v) {
        TypedValue typedValue0 = new TypedValue();
        this.getContext().getTheme().resolveAttribute(v, typedValue0, true);
        this.g.setIcon(typedValue0.resourceId);
    }

    public void setMessage(CharSequence charSequence0) {
        this.g.setMessage(charSequence0);
    }

    @Override  // l.b0
    public void setTitle(CharSequence charSequence0) {
        super.setTitle(charSequence0);
        this.g.setTitle(charSequence0);
    }

    public void setView(View view0) {
        this.g.setView(view0);
    }

    public void setView(View view0, int v, int v1, int v2, int v3) {
        this.g.setView(view0, v, v1, v2, v3);
    }
}

