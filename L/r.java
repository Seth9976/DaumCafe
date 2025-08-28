package l;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController.RecycleListView;
import androidx.core.view.G0;
import androidx.core.widget.NestedScrollView;
import k.a;
import k.f;
import k.j;
import r.O0;

public final class r {
    public NestedScrollView A;
    public int B;
    public Drawable C;
    public ImageView D;
    public TextView E;
    public TextView F;
    public View G;
    public ListAdapter H;
    public int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final boolean P;
    public int Q;
    public final p R;
    public final i S;
    public final Context a;
    public final b0 b;
    public final Window c;
    public final int d;
    public CharSequence e;
    public CharSequence f;
    public AlertController.RecycleListView g;
    public View h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public Button o;
    public CharSequence p;
    public Message q;
    public Drawable r;
    public Button s;
    public CharSequence t;
    public Message u;
    public Drawable v;
    public Button w;
    public CharSequence x;
    public Message y;
    public Drawable z;

    public r(Context context0, b0 b00, Window window0) {
        super();
        this.n = false;
        this.B = 0;
        this.I = -1;
        this.Q = 0;
        this.S = new i(this);
        this.a = context0;
        this.b = b00;
        this.c = window0;
        this.R = new p(b00);
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, j.AlertDialog, a.alertDialogStyle, 0);
        this.J = typedArray0.getResourceId(j.AlertDialog_android_layout, 0);
        this.K = typedArray0.getResourceId(j.AlertDialog_buttonPanelSideLayout, 0);
        this.L = typedArray0.getResourceId(j.AlertDialog_listLayout, 0);
        this.M = typedArray0.getResourceId(j.AlertDialog_multiChoiceItemLayout, 0);
        this.N = typedArray0.getResourceId(j.AlertDialog_singleChoiceItemLayout, 0);
        this.O = typedArray0.getResourceId(j.AlertDialog_listItemLayout, 0);
        this.P = typedArray0.getBoolean(j.AlertDialog_showTitle, true);
        this.d = typedArray0.getDimensionPixelSize(j.AlertDialog_buttonIconDimen, 0);
        typedArray0.recycle();
        b00.supportRequestWindowFeature(1);
    }

    public static boolean a(View view0) {
        if(view0.onCheckIsTextEditor()) {
            return true;
        }
        if(!(view0 instanceof ViewGroup)) {
            return false;
        }
        int v = ((ViewGroup)view0).getChildCount();
        while(v > 0) {
            --v;
            if(r.a(((ViewGroup)view0).getChildAt(v))) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static ViewGroup b(View view0, View view1) {
        if(view0 == null) {
            if(view1 instanceof ViewStub) {
                view1 = ((ViewStub)view1).inflate();
            }
            return (ViewGroup)view1;
        }
        if(view1 != null) {
            ViewParent viewParent0 = view1.getParent();
            if(viewParent0 instanceof ViewGroup) {
                ((ViewGroup)viewParent0).removeView(view1);
            }
        }
        if(view0 instanceof ViewStub) {
            view0 = ((ViewStub)view0).inflate();
        }
        return (ViewGroup)view0;
    }

    public Button getButton(int v) {
        switch(v) {
            case -3: {
                return this.w;
            }
            case -2: {
                return this.s;
            }
            case -1: {
                return this.o;
            }
            default: {
                return null;
            }
        }
    }

    public int getIconAttributeResId(int v) {
        TypedValue typedValue0 = new TypedValue();
        this.a.getTheme().resolveAttribute(v, typedValue0, true);
        return typedValue0.resourceId;
    }

    public ListView getListView() {
        return this.g;
    }

    public void installContent() {
        int v4;
        int v = this.J;
        int v1 = this.K;
        if(v1 != 0 && this.Q == 1) {
            v = v1;
        }
        this.b.setContentView(v);
        Window window0 = this.c;
        View view0 = window0.findViewById(f.parentPanel);
        View view1 = view0.findViewById(f.topPanel);
        View view2 = view0.findViewById(f.contentPanel);
        View view3 = view0.findViewById(f.buttonPanel);
        ViewGroup viewGroup0 = (ViewGroup)view0.findViewById(f.customPanel);
        View view4 = this.h;
        Context context0 = this.a;
        View view5 = null;
        if(view4 == null) {
            view4 = this.i == 0 ? null : LayoutInflater.from(context0).inflate(this.i, viewGroup0, false);
        }
        if(view4 == null || !r.a(view4)) {
            window0.setFlags(0x20000, 0x20000);
        }
        if(view4 == null) {
            viewGroup0.setVisibility(8);
        }
        else {
            FrameLayout frameLayout0 = (FrameLayout)window0.findViewById(f.custom);
            frameLayout0.addView(view4, new ViewGroup.LayoutParams(-1, -1));
            if(this.n) {
                frameLayout0.setPadding(this.j, this.k, this.l, this.m);
            }
            if(this.g != null) {
                ((O0)viewGroup0.getLayoutParams()).weight = 0.0f;
            }
        }
        View view6 = viewGroup0.findViewById(f.topPanel);
        View view7 = viewGroup0.findViewById(f.contentPanel);
        View view8 = viewGroup0.findViewById(f.buttonPanel);
        ViewGroup viewGroup1 = r.b(view6, view1);
        ViewGroup viewGroup2 = r.b(view7, view2);
        ViewGroup viewGroup3 = r.b(view8, view3);
        NestedScrollView nestedScrollView0 = (NestedScrollView)window0.findViewById(f.scrollView);
        this.A = nestedScrollView0;
        nestedScrollView0.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView0 = (TextView)viewGroup2.findViewById(0x102000B);
        this.F = textView0;
        if(textView0 != null) {
            CharSequence charSequence0 = this.f;
            if(charSequence0 == null) {
                textView0.setVisibility(8);
                this.A.removeView(this.F);
                if(this.g == null) {
                    viewGroup2.setVisibility(8);
                }
                else {
                    ViewGroup viewGroup4 = (ViewGroup)this.A.getParent();
                    int v2 = viewGroup4.indexOfChild(this.A);
                    viewGroup4.removeViewAt(v2);
                    viewGroup4.addView(this.g, v2, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            else {
                textView0.setText(charSequence0);
            }
        }
        Button button0 = (Button)viewGroup3.findViewById(0x1020019);
        this.o = button0;
        i i0 = this.S;
        button0.setOnClickListener(i0);
        boolean z = TextUtils.isEmpty(this.p);
        int v3 = this.d;
        if(!z || this.r != null) {
            this.o.setText(this.p);
            Drawable drawable0 = this.r;
            if(drawable0 != null) {
                drawable0.setBounds(0, 0, v3, v3);
                this.o.setCompoundDrawables(this.r, null, null, null);
            }
            this.o.setVisibility(0);
            v4 = 1;
        }
        else {
            this.o.setVisibility(8);
            v4 = 0;
        }
        Button button1 = (Button)viewGroup3.findViewById(0x102001A);
        this.s = button1;
        button1.setOnClickListener(i0);
        if(!TextUtils.isEmpty(this.t) || this.v != null) {
            this.s.setText(this.t);
            Drawable drawable1 = this.v;
            if(drawable1 != null) {
                drawable1.setBounds(0, 0, v3, v3);
                this.s.setCompoundDrawables(this.v, null, null, null);
            }
            this.s.setVisibility(0);
            v4 |= 2;
        }
        else {
            this.s.setVisibility(8);
        }
        Button button2 = (Button)viewGroup3.findViewById(0x102001B);
        this.w = button2;
        button2.setOnClickListener(i0);
        if(!TextUtils.isEmpty(this.x) || this.z != null) {
            this.w.setText(this.x);
            Drawable drawable2 = this.z;
            if(drawable2 != null) {
                drawable2.setBounds(0, 0, v3, v3);
                this.w.setCompoundDrawables(this.z, null, null, null);
            }
            this.w.setVisibility(0);
            v4 |= 4;
        }
        else {
            this.w.setVisibility(8);
        }
        TypedValue typedValue0 = new TypedValue();
        context0.getTheme().resolveAttribute(a.alertDialogCenterButtons, typedValue0, true);
        if(typedValue0.data != 0) {
            switch(v4) {
                case 1: {
                    Button button3 = this.o;
                    LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)button3.getLayoutParams();
                    linearLayout$LayoutParams0.gravity = 1;
                    linearLayout$LayoutParams0.weight = 0.5f;
                    button3.setLayoutParams(linearLayout$LayoutParams0);
                    break;
                }
                case 2: {
                    Button button4 = this.s;
                    LinearLayout.LayoutParams linearLayout$LayoutParams1 = (LinearLayout.LayoutParams)button4.getLayoutParams();
                    linearLayout$LayoutParams1.gravity = 1;
                    linearLayout$LayoutParams1.weight = 0.5f;
                    button4.setLayoutParams(linearLayout$LayoutParams1);
                    break;
                }
                case 4: {
                    Button button5 = this.w;
                    LinearLayout.LayoutParams linearLayout$LayoutParams2 = (LinearLayout.LayoutParams)button5.getLayoutParams();
                    linearLayout$LayoutParams2.gravity = 1;
                    linearLayout$LayoutParams2.weight = 0.5f;
                    button5.setLayoutParams(linearLayout$LayoutParams2);
                }
            }
        }
        if(v4 == 0) {
            viewGroup3.setVisibility(8);
        }
        if(this.G == null) {
            this.D = (ImageView)window0.findViewById(0x1020006);
            if(TextUtils.isEmpty(this.e) || !this.P) {
                window0.findViewById(f.title_template).setVisibility(8);
                this.D.setVisibility(8);
                viewGroup1.setVisibility(8);
            }
            else {
                TextView textView1 = (TextView)window0.findViewById(f.alertTitle);
                this.E = textView1;
                textView1.setText(this.e);
                int v5 = this.B;
                if(v5 == 0) {
                    Drawable drawable3 = this.C;
                    if(drawable3 == null) {
                        this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
                        this.D.setVisibility(8);
                    }
                    else {
                        this.D.setImageDrawable(drawable3);
                    }
                }
                else {
                    this.D.setImageResource(v5);
                }
            }
        }
        else {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-1, -2);
            viewGroup1.addView(this.G, 0, viewGroup$LayoutParams0);
            window0.findViewById(f.title_template).setVisibility(8);
        }
        boolean z1 = viewGroup0.getVisibility() != 8;
        boolean z2 = viewGroup1 != null && viewGroup1.getVisibility() != 8;
        boolean z3 = viewGroup3.getVisibility() != 8;
        if(!z3) {
            View view9 = viewGroup2.findViewById(f.textSpacerNoButtons);
            if(view9 != null) {
                view9.setVisibility(0);
            }
        }
        if(z2) {
            NestedScrollView nestedScrollView1 = this.A;
            if(nestedScrollView1 != null) {
                nestedScrollView1.setClipToPadding(true);
            }
            if(this.f != null || this.g != null) {
                view5 = viewGroup1.findViewById(f.titleDividerNoCustom);
            }
            if(view5 != null) {
                view5.setVisibility(0);
            }
        }
        else {
            View view10 = viewGroup2.findViewById(f.textSpacerNoTitle);
            if(view10 != null) {
                view10.setVisibility(0);
            }
        }
        AlertController.RecycleListView alertController$RecycleListView0 = this.g;
        if(alertController$RecycleListView0 != null) {
            alertController$RecycleListView0.setHasDecor(z2, z3);
        }
        if(!z1) {
            AlertController.RecycleListView alertController$RecycleListView1 = this.g;
            if(alertController$RecycleListView1 == null) {
                alertController$RecycleListView1 = this.A;
            }
            if(alertController$RecycleListView1 != null) {
                View view11 = window0.findViewById(f.scrollIndicatorUp);
                View view12 = window0.findViewById(f.scrollIndicatorDown);
                G0.setScrollIndicators(alertController$RecycleListView1, z2, 3);
                if(view11 != null) {
                    viewGroup2.removeView(view11);
                }
                if(view12 != null) {
                    viewGroup2.removeView(view12);
                }
            }
        }
        AlertController.RecycleListView alertController$RecycleListView2 = this.g;
        if(alertController$RecycleListView2 != null) {
            ListAdapter listAdapter0 = this.H;
            if(listAdapter0 != null) {
                alertController$RecycleListView2.setAdapter(listAdapter0);
                int v6 = this.I;
                if(v6 > -1) {
                    alertController$RecycleListView2.setItemChecked(v6, true);
                    alertController$RecycleListView2.setSelection(v6);
                }
            }
        }
    }

    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        return this.A != null && this.A.executeKeyEvent(keyEvent0);
    }

    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
        return this.A != null && this.A.executeKeyEvent(keyEvent0);
    }

    public void setButton(int v, CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0, Message message0, Drawable drawable0) {
        if(message0 == null && dialogInterface$OnClickListener0 != null) {
            message0 = this.R.obtainMessage(v, dialogInterface$OnClickListener0);
        }
        switch(v) {
            case -3: {
                this.x = charSequence0;
                this.y = message0;
                this.z = drawable0;
                return;
            }
            case -2: {
                this.t = charSequence0;
                this.u = message0;
                this.v = drawable0;
                return;
            }
            case -1: {
                this.p = charSequence0;
                this.q = message0;
                this.r = drawable0;
                return;
            }
            default: {
                throw new IllegalArgumentException("Button does not exist");
            }
        }
    }

    public void setButtonPanelLayoutHint(int v) {
        this.Q = v;
    }

    public void setCustomTitle(View view0) {
        this.G = view0;
    }

    public void setIcon(int v) {
        this.C = null;
        this.B = v;
        ImageView imageView0 = this.D;
        if(imageView0 != null) {
            if(v != 0) {
                imageView0.setVisibility(0);
                this.D.setImageResource(this.B);
                return;
            }
            imageView0.setVisibility(8);
        }
    }

    public void setIcon(Drawable drawable0) {
        this.C = drawable0;
        this.B = 0;
        ImageView imageView0 = this.D;
        if(imageView0 != null) {
            if(drawable0 != null) {
                imageView0.setVisibility(0);
                this.D.setImageDrawable(drawable0);
                return;
            }
            imageView0.setVisibility(8);
        }
    }

    public void setMessage(CharSequence charSequence0) {
        this.f = charSequence0;
        TextView textView0 = this.F;
        if(textView0 != null) {
            textView0.setText(charSequence0);
        }
    }

    public void setTitle(CharSequence charSequence0) {
        this.e = charSequence0;
        TextView textView0 = this.E;
        if(textView0 != null) {
            textView0.setText(charSequence0);
        }
    }

    public void setView(int v) {
        this.h = null;
        this.i = v;
        this.n = false;
    }

    public void setView(View view0) {
        this.h = view0;
        this.i = 0;
        this.n = false;
    }

    public void setView(View view0, int v, int v1, int v2, int v3) {
        this.h = view0;
        this.i = 0;
        this.n = true;
        this.j = v;
        this.k = v1;
        this.l = v2;
        this.m = v3;
    }
}

