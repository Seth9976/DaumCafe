package com.google.android.material.datepicker;

import O4.b;
import O4.d;
import O4.e;
import O4.f;
import O4.h;
import O4.k;
import O4.l;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.fragment.app.v;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.V;
import java.util.LinkedHashSet;
import m.a;
import m5.c;
import q5.j;

public final class s extends v {
    public CharSequence A;
    public CharSequence B;
    public static final int INPUT_MODE_CALENDAR = 0;
    public static final int INPUT_MODE_TEXT = 1;
    public final LinkedHashSet b;
    public final LinkedHashSet c;
    public final LinkedHashSet d;
    public final LinkedHashSet e;
    public int f;
    public C g;
    public CalendarConstraints h;
    public DayViewDecorator i;
    public MaterialCalendar j;
    public int k;
    public CharSequence l;
    public boolean m;
    public int n;
    public int o;
    public CharSequence p;
    public int q;
    public CharSequence r;
    public int s;
    public CharSequence t;
    public int u;
    public CharSequence v;
    public TextView w;
    public CheckableImageButton x;
    public j y;
    public boolean z;

    public s() {
        super();
        this.b = new LinkedHashSet();
        this.c = new LinkedHashSet();
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet();
    }

    public boolean addOnCancelListener(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        return this.d.add(dialogInterface$OnCancelListener0);
    }

    public boolean addOnDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        return this.e.add(dialogInterface$OnDismissListener0);
    }

    public boolean addOnNegativeButtonClickListener(View.OnClickListener view$OnClickListener0) {
        return this.c.add(view$OnClickListener0);
    }

    public boolean addOnPositiveButtonClickListener(t t0) {
        return this.b.add(t0);
    }

    public void clearOnCancelListeners() {
        this.d.clear();
    }

    public void clearOnDismissListeners() {
        this.e.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.c.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.b.clear();
    }

    public final void g() {
        if(this.getArguments().getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    public String getHeaderText() {
        this.g();
        this.getContext();
        throw null;
    }

    public int getInputMode() {
        return this.n;
    }

    public final Object getSelection() {
        this.g();
        throw null;
    }

    public static int h(Context context0) {
        Resources resources0 = context0.getResources();
        int v = resources0.getDimensionPixelOffset(d.mtrl_calendar_content_padding);
        Month month0 = new Month(G.c());
        int v1 = resources0.getDimensionPixelSize(d.mtrl_calendar_day_width);
        int v2 = resources0.getDimensionPixelOffset(d.mtrl_calendar_month_horizontal_padding);
        return (month0.e - 1) * v2 + (v1 * month0.e + v * 2);
    }

    public static boolean i(Context context0, int v) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(c.resolveOrThrow(context0, b.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{v});
        boolean z = typedArray0.getBoolean(0, false);
        typedArray0.recycle();
        return z;
    }

    @Override  // androidx.fragment.app.v
    public final void onCancel(DialogInterface dialogInterface0) {
        for(Object object0: this.d) {
            ((DialogInterface.OnCancelListener)object0).onCancel(dialogInterface0);
        }
        super.onCancel(dialogInterface0);
    }

    @Override  // androidx.fragment.app.v
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(bundle0 == null) {
            bundle0 = this.getArguments();
        }
        this.f = bundle0.getInt("OVERRIDE_THEME_RES_ID");
        if(bundle0.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.h = (CalendarConstraints)bundle0.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.i = (DayViewDecorator)bundle0.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.k = bundle0.getInt("TITLE_TEXT_RES_ID_KEY");
        this.l = bundle0.getCharSequence("TITLE_TEXT_KEY");
        this.n = bundle0.getInt("INPUT_MODE_KEY");
        this.o = bundle0.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.p = bundle0.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.q = bundle0.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.r = bundle0.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.s = bundle0.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.t = bundle0.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.u = bundle0.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.v = bundle0.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence0 = this.l == null ? this.requireContext().getResources().getText(this.k) : this.l;
        this.A = charSequence0;
        if(charSequence0 == null) {
            charSequence0 = null;
        }
        else {
            String[] arr_s = TextUtils.split(String.valueOf(charSequence0), "\n");
            if(arr_s.length > 1) {
                charSequence0 = arr_s[0];
            }
        }
        this.B = charSequence0;
    }

    @Override  // androidx.fragment.app.v
    public final Dialog onCreateDialog(Bundle bundle0) {
        Context context0 = this.requireContext();
        this.requireContext();
        int v = this.f;
        if(v != 0) {
            Dialog dialog0 = new Dialog(context0, v);
            Context context1 = dialog0.getContext();
            this.m = s.i(context1, 0x101020D);
            this.y = new j(context1, null, b.materialCalendarStyle, k.Widget_MaterialComponents_MaterialCalendar);
            TypedArray typedArray0 = context1.obtainStyledAttributes(null, l.MaterialCalendar, b.materialCalendarStyle, k.Widget_MaterialComponents_MaterialCalendar);
            int v1 = typedArray0.getColor(l.MaterialCalendar_backgroundTint, 0);
            typedArray0.recycle();
            this.y.initializeElevationOverlay(context1);
            this.y.setFillColor(ColorStateList.valueOf(v1));
            this.y.setElevation(G0.getElevation(dialog0.getWindow().getDecorView()));
            return dialog0;
        }
        this.g();
        throw null;
    }

    @Override  // androidx.fragment.app.J
    public final View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = layoutInflater0.inflate((this.m ? h.mtrl_picker_fullscreen : h.mtrl_picker_dialog), viewGroup0);
        Context context0 = view0.getContext();
        DayViewDecorator dayViewDecorator0 = this.i;
        if(dayViewDecorator0 != null) {
            dayViewDecorator0.initialize(context0);
        }
        if(this.m) {
            view0.findViewById(f.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(s.h(context0), -2));
        }
        else {
            view0.findViewById(f.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(s.h(context0), -1));
        }
        G0.setAccessibilityLiveRegion(((TextView)view0.findViewById(f.mtrl_picker_header_selection_text)), 1);
        this.x = (CheckableImageButton)view0.findViewById(f.mtrl_picker_header_toggle);
        this.w = (TextView)view0.findViewById(f.mtrl_picker_title_text);
        this.x.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton0 = this.x;
        StateListDrawable stateListDrawable0 = new StateListDrawable();
        Drawable drawable0 = a.getDrawable(context0, e.material_ic_calendar_black_24dp);
        stateListDrawable0.addState(new int[]{0x10100A0}, drawable0);
        boolean z = false;
        Drawable drawable1 = a.getDrawable(context0, e.material_ic_edit_black_24dp);
        stateListDrawable0.addState(new int[0], drawable1);
        checkableImageButton0.setImageDrawable(stateListDrawable0);
        CheckableImageButton checkableImageButton1 = this.x;
        if(this.n != 0) {
            z = true;
        }
        checkableImageButton1.setChecked(z);
        G0.setAccessibilityDelegate(this.x, null);
        CheckableImageButton checkableImageButton2 = this.x;
        String s = this.n == 1 ? checkableImageButton2.getContext().getString(O4.j.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(O4.j.mtrl_picker_toggle_to_text_input_mode);
        this.x.setContentDescription(s);
        this.x.setOnClickListener(new Bb.h(this, 9));
        Button button0 = (Button)view0.findViewById(f.confirm_button);
        this.g();
        throw null;
    }

    @Override  // androidx.fragment.app.v
    public final void onDismiss(DialogInterface dialogInterface0) {
        for(Object object0: this.e) {
            ((DialogInterface.OnDismissListener)object0).onDismiss(dialogInterface0);
        }
        ViewGroup viewGroup0 = (ViewGroup)this.getView();
        if(viewGroup0 != null) {
            viewGroup0.removeAllViews();
        }
        super.onDismiss(dialogInterface0);
    }

    @Override  // androidx.fragment.app.v
    public final void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        bundle0.putInt("OVERRIDE_THEME_RES_ID", this.f);
        Month month0 = null;
        bundle0.putParcelable("DATE_SELECTOR_KEY", null);
        CalendarConstraints calendarConstraints0 = this.h;
        com.google.android.material.datepicker.b b0 = new com.google.android.material.datepicker.b();  // 初始化器: Ljava/lang/Object;-><init>()V
        b0.a = com.google.android.material.datepicker.b.f;
        b0.b = com.google.android.material.datepicker.b.g;
        b0.e = DateValidatorPointForward.from(0x8000000000000000L);
        b0.a = calendarConstraints0.b.g;
        b0.b = calendarConstraints0.c.g;
        b0.c = calendarConstraints0.e.g;
        b0.d = calendarConstraints0.f;
        b0.e = calendarConstraints0.d;
        MaterialCalendar materialCalendar0 = this.j;
        if(materialCalendar0 != null) {
            month0 = materialCalendar0.f;
        }
        if(month0 != null) {
            b0.setOpenAt(month0.g);
        }
        bundle0.putParcelable("CALENDAR_CONSTRAINTS_KEY", b0.build());
        bundle0.putParcelable("DAY_VIEW_DECORATOR_KEY", this.i);
        bundle0.putInt("TITLE_TEXT_RES_ID_KEY", this.k);
        bundle0.putCharSequence("TITLE_TEXT_KEY", this.l);
        bundle0.putInt("INPUT_MODE_KEY", this.n);
        bundle0.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.o);
        bundle0.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.p);
        bundle0.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.q);
        bundle0.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.r);
        bundle0.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.s);
        bundle0.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.t);
        bundle0.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.u);
        bundle0.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.v);
    }

    @Override  // androidx.fragment.app.v
    public void onStart() {
        super.onStart();
        Window window0 = this.requireDialog().getWindow();
        if(this.m) {
            window0.setLayout(-1, -1);
            window0.setBackgroundDrawable(this.y);
            if(!this.z) {
                View view0 = this.requireView().findViewById(f.fullscreen_header);
                com.google.android.material.internal.k.applyEdgeToEdge(window0, true, V.getBackgroundColor(view0), null);
                int v = view0.getPaddingTop();
                G0.setOnApplyWindowInsetsListener(view0, new r(view0, view0.getLayoutParams().height, v));
                this.z = true;
            }
        }
        else {
            window0.setLayout(-2, -2);
            int v1 = this.getResources().getDimensionPixelOffset(d.mtrl_calendar_dialog_background_inset);
            Rect rect0 = new Rect(v1, v1, v1, v1);
            window0.setBackgroundDrawable(new InsetDrawable(this.y, v1, v1, v1, v1));
            window0.getDecorView().setOnTouchListener(new e5.a(this.requireDialog(), rect0));
        }
        this.requireContext();
        int v2 = this.f;
        if(v2 != 0) {
            this.g();
            MaterialCalendar materialCalendar0 = MaterialCalendar.newInstance(null, v2, this.h, this.i);
            this.j = materialCalendar0;
            if(this.n == 1) {
                this.g();
                CalendarConstraints calendarConstraints0 = this.h;
                com.google.android.material.datepicker.v v3 = new com.google.android.material.datepicker.v();
                Bundle bundle0 = new Bundle();
                bundle0.putInt("THEME_RES_ID_KEY", v2);
                bundle0.putParcelable("DATE_SELECTOR_KEY", null);
                bundle0.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints0);
                v3.setArguments(bundle0);
                materialCalendar0 = v3;
            }
            this.g = materialCalendar0;
            this.w.setText((this.n != 1 || this.getResources().getConfiguration().orientation != 2 ? this.A : this.B));
            this.getHeaderText();
            this.g();
            this.requireContext();
            throw null;
        }
        this.g();
        throw null;
    }

    @Override  // androidx.fragment.app.v
    public void onStop() {
        this.g.b.clear();
        super.onStop();
    }

    public boolean removeOnCancelListener(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        return this.d.remove(dialogInterface$OnCancelListener0);
    }

    public boolean removeOnDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        return this.e.remove(dialogInterface$OnDismissListener0);
    }

    public boolean removeOnNegativeButtonClickListener(View.OnClickListener view$OnClickListener0) {
        return this.c.remove(view$OnClickListener0);
    }

    public boolean removeOnPositiveButtonClickListener(t t0) {
        return this.b.remove(t0);
    }

    public static long thisMonthInUtcMilliseconds() {
        return new Month(G.c()).g;
    }

    public static long todayInUtcMilliseconds() {
        return G.c().getTimeInMillis();
    }
}

