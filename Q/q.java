package q;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent.DispatcherState;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import k.g;
import l.s;
import l.t;

public final class q implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, C {
    public final p b;
    public t c;
    public l d;
    public C e;

    public q(p p0) {
        super();
        this.b = p0;
    }

    public void dismiss() {
        t t0 = this.c;
        if(t0 != null) {
            t0.dismiss();
        }
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        q.t t0 = (q.t)this.d.getAdapter().getItem(v);
        this.b.performItemAction(t0, 0);
    }

    @Override  // q.C
    public void onCloseMenu(p p0, boolean z) {
        if(z || p0 == this.b) {
            this.dismiss();
        }
        C c0 = this.e;
        if(c0 != null) {
            c0.onCloseMenu(p0, z);
        }
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface0) {
        this.d.onCloseMenu(this.b, true);
    }

    @Override  // android.content.DialogInterface$OnKeyListener
    public boolean onKey(DialogInterface dialogInterface0, int v, KeyEvent keyEvent0) {
        p p0 = this.b;
        if(v == 4 || v == 82) {
            if(keyEvent0.getAction() == 0 && keyEvent0.getRepeatCount() == 0) {
                Window window0 = this.c.getWindow();
                if(window0 != null) {
                    View view0 = window0.getDecorView();
                    if(view0 != null) {
                        KeyEvent.DispatcherState keyEvent$DispatcherState0 = view0.getKeyDispatcherState();
                        if(keyEvent$DispatcherState0 != null) {
                            keyEvent$DispatcherState0.startTracking(keyEvent0, this);
                            return true;
                        }
                    }
                }
            }
            else if(keyEvent0.getAction() == 1 && !keyEvent0.isCanceled()) {
                Window window1 = this.c.getWindow();
                if(window1 != null) {
                    View view1 = window1.getDecorView();
                    if(view1 != null) {
                        KeyEvent.DispatcherState keyEvent$DispatcherState1 = view1.getKeyDispatcherState();
                        if(keyEvent$DispatcherState1 != null && keyEvent$DispatcherState1.isTracking(keyEvent0)) {
                            p0.close(true);
                            dialogInterface0.dismiss();
                            return true;
                        }
                    }
                }
            }
        }
        return p0.performShortcut(v, keyEvent0, 0);
    }

    @Override  // q.C
    public boolean onOpenSubMenu(p p0) {
        return this.e == null ? false : this.e.onOpenSubMenu(p0);
    }

    public void setPresenterCallback(C c0) {
        this.e = c0;
    }

    public void show(IBinder iBinder0) {
        p p0 = this.b;
        s s0 = new s(p0.getContext());
        l l0 = new l(s0.getContext(), g.abc_list_menu_item_layout);
        this.d = l0;
        l0.setCallback(this);
        p0.addMenuPresenter(this.d);
        s0.setAdapter(this.d.getAdapter(), this);
        View view0 = p0.getHeaderView();
        if(view0 == null) {
            s0.setIcon(p0.getHeaderIcon()).setTitle(p0.getHeaderTitle());
        }
        else {
            s0.setCustomTitle(view0);
        }
        s0.setOnKeyListener(this);
        t t0 = s0.create();
        this.c = t0;
        t0.setOnDismissListener(this);
        WindowManager.LayoutParams windowManager$LayoutParams0 = this.c.getWindow().getAttributes();
        windowManager$LayoutParams0.type = 1003;
        if(iBinder0 != null) {
            windowManager$LayoutParams0.token = iBinder0;
        }
        windowManager$LayoutParams0.flags |= 0x20000;
        this.c.show();
    }
}

