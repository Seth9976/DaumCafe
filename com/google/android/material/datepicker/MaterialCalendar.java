package com.google.android.material.datepicker;

import D0.c;
import O4.d;
import O4.h;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.view.G0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

public final class MaterialCalendar extends C {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    static final class CalendarSelector extends Enum {
        private static final CalendarSelector[] $VALUES;
        public static final enum CalendarSelector DAY;
        public static final enum CalendarSelector YEAR;

        static {
            CalendarSelector.DAY = new CalendarSelector("DAY", 0);
            CalendarSelector.YEAR = new CalendarSelector("YEAR", 1);
            CalendarSelector.$VALUES = new CalendarSelector[]{CalendarSelector.DAY, CalendarSelector.YEAR};
        }

        private CalendarSelector(String s, int v) {
            super(s, v);
        }

        public static CalendarSelector valueOf(String s) {
            return (CalendarSelector)Enum.valueOf(CalendarSelector.class, s);
        }

        public static CalendarSelector[] values() {
            return (CalendarSelector[])CalendarSelector.$VALUES.clone();
        }
    }

    public int c;
    public CalendarConstraints d;
    public DayViewDecorator e;
    public Month f;
    public CalendarSelector g;
    public c h;
    public RecyclerView i;
    public RecyclerView j;
    public View k;
    public View l;
    public View m;
    public View n;

    public MaterialCalendar() {
        super();
    }

    public boolean addOnSelectionChangedListener(B b0) {
        return this.b.add(b0);
    }

    public final void f(Month month0) {
        A a0 = (A)this.j.getAdapter();
        int v = a0.b.b.d(month0);
        int v1 = v - a0.b.b.d(this.f);
        boolean z = false;
        boolean z1 = Math.abs(v1) > 3;
        if(v1 > 0) {
            z = true;
        }
        this.f = month0;
        if(z1 && z) {
            this.j.scrollToPosition(v - 3);
            this.j.post(new f(this, v));
            return;
        }
        if(z1) {
            this.j.scrollToPosition(v + 3);
            this.j.post(new f(this, v));
            return;
        }
        this.j.post(new f(this, v));
    }

    public final void g(CalendarSelector materialCalendar$CalendarSelector0) {
        this.g = materialCalendar$CalendarSelector0;
        if(materialCalendar$CalendarSelector0 == CalendarSelector.YEAR) {
            this.i.getLayoutManager().scrollToPosition(this.f.d - ((I)this.i.getAdapter()).b.d.b.d);
            this.m.setVisibility(0);
            this.n.setVisibility(8);
            this.k.setVisibility(8);
            this.l.setVisibility(8);
            return;
        }
        if(materialCalendar$CalendarSelector0 == CalendarSelector.DAY) {
            this.m.setVisibility(8);
            this.n.setVisibility(0);
            this.k.setVisibility(0);
            this.l.setVisibility(0);
            this.f(this.f);
        }
    }

    public DateSelector getDateSelector() [...] // Inlined contents

    public static MaterialCalendar newInstance(DateSelector dateSelector0, int v, CalendarConstraints calendarConstraints0) {
        return MaterialCalendar.newInstance(dateSelector0, v, calendarConstraints0, null);
    }

    public static MaterialCalendar newInstance(DateSelector dateSelector0, int v, CalendarConstraints calendarConstraints0, DayViewDecorator dayViewDecorator0) {
        MaterialCalendar materialCalendar0 = new MaterialCalendar();
        Bundle bundle0 = new Bundle();
        bundle0.putInt("THEME_RES_ID_KEY", v);
        bundle0.putParcelable("GRID_SELECTOR_KEY", dateSelector0);
        bundle0.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints0);
        bundle0.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator0);
        bundle0.putParcelable("CURRENT_MONTH_KEY", calendarConstraints0.e);
        materialCalendar0.setArguments(bundle0);
        return materialCalendar0;
    }

    @Override  // androidx.fragment.app.J
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(bundle0 == null) {
            bundle0 = this.getArguments();
        }
        this.c = bundle0.getInt("THEME_RES_ID_KEY");
        if(bundle0.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.d = (CalendarConstraints)bundle0.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.e = (DayViewDecorator)bundle0.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f = (Month)bundle0.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        int v1;
        int v;
        ContextThemeWrapper contextThemeWrapper0 = new ContextThemeWrapper(this.getContext(), this.c);
        this.h = new c(contextThemeWrapper0, 10);
        LayoutInflater layoutInflater1 = layoutInflater0.cloneInContext(contextThemeWrapper0);
        Month month0 = this.d.b;
        if(s.i(contextThemeWrapper0, 0x101020D)) {
            v = h.mtrl_calendar_vertical;
            v1 = 1;
        }
        else {
            v = h.mtrl_calendar_horizontal;
            v1 = 0;
        }
        View view0 = layoutInflater1.inflate(v, viewGroup0, false);
        Resources resources0 = this.requireContext().getResources();
        int v2 = resources0.getDimensionPixelSize(d.mtrl_calendar_navigation_height);
        int v3 = resources0.getDimensionPixelOffset(d.mtrl_calendar_navigation_top_padding);
        int v4 = resources0.getDimensionPixelOffset(d.mtrl_calendar_navigation_bottom_padding);
        int v5 = resources0.getDimensionPixelSize(d.mtrl_calendar_days_of_week_height);
        int v6 = resources0.getDimensionPixelSize(d.mtrl_calendar_day_height);
        int v7 = resources0.getDimensionPixelOffset(d.mtrl_calendar_month_vertical_padding);
        int v8 = resources0.getDimensionPixelOffset(d.mtrl_calendar_bottom_padding);
        view0.setMinimumHeight(v4 + (v3 + v2) + v5 + (v7 * (x.e - 1) + v6 * x.e) + v8);
        GridView gridView0 = (GridView)view0.findViewById(O4.f.mtrl_calendar_days_of_week);
        G0.setAccessibilityDelegate(gridView0, new g());  // 初始化器: Landroidx/core/view/b;-><init>()V
        int v9 = this.d.f;
        gridView0.setAdapter((v9 <= 0 ? new com.google.android.material.datepicker.d() : new com.google.android.material.datepicker.d(v9)));
        gridView0.setNumColumns(month0.e);
        gridView0.setEnabled(false);
        this.j = (RecyclerView)view0.findViewById(O4.f.mtrl_calendar_months);
        com.google.android.material.datepicker.h h0 = new com.google.android.material.datepicker.h(this, this.getContext(), v1, v1);
        this.j.setLayoutManager(h0);
        this.j.setTag("MONTHS_VIEW_GROUP_TAG");
        A a0 = new A(contextThemeWrapper0, this.d, this.e, new i(this));
        this.j.setAdapter(a0);
        int v10 = contextThemeWrapper0.getResources().getInteger(O4.g.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView0 = (RecyclerView)view0.findViewById(O4.f.mtrl_calendar_year_selector_frame);
        this.i = recyclerView0;
        if(recyclerView0 != null) {
            recyclerView0.setHasFixedSize(true);
            this.i.setLayoutManager(new GridLayoutManager(contextThemeWrapper0, v10, 1, false));
            this.i.setAdapter(new I(this));
            this.i.addItemDecoration(new k(this));
        }
        if(view0.findViewById(O4.f.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton0 = (MaterialButton)view0.findViewById(O4.f.month_navigation_fragment_toggle);
            materialButton0.setTag("SELECTOR_TOGGLE_TAG");
            G0.setAccessibilityDelegate(materialButton0, new l(this));
            View view1 = view0.findViewById(O4.f.month_navigation_previous);
            this.k = view1;
            view1.setTag("NAVIGATION_PREV_TAG");
            View view2 = view0.findViewById(O4.f.month_navigation_next);
            this.l = view2;
            view2.setTag("NAVIGATION_NEXT_TAG");
            this.m = view0.findViewById(O4.f.mtrl_calendar_year_selector_frame);
            this.n = view0.findViewById(O4.f.mtrl_calendar_day_selector_frame);
            this.g(CalendarSelector.DAY);
            materialButton0.setText(this.f.c());
            this.j.addOnScrollListener(new m(this, a0, materialButton0));
            materialButton0.setOnClickListener(new n(this));
            this.l.setOnClickListener(new o(this, a0));
            this.k.setOnClickListener(new e(this, a0));
        }
        if(!s.i(contextThemeWrapper0, 0x101020D)) {
            new I0().attachToRecyclerView(this.j);
        }
        this.j.scrollToPosition(a0.b.b.d(this.f));
        G0.setAccessibilityDelegate(this.j, new j());  // 初始化器: Landroidx/core/view/b;-><init>()V
        return view0;
    }

    @Override  // androidx.fragment.app.J
    public void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        bundle0.putInt("THEME_RES_ID_KEY", this.c);
        bundle0.putParcelable("GRID_SELECTOR_KEY", null);
        bundle0.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle0.putParcelable("DAY_VIEW_DECORATOR_KEY", this.e);
        bundle0.putParcelable("CURRENT_MONTH_KEY", this.f);
    }
}

