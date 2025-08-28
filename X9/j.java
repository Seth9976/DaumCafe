package x9;

import F9.n;
import Fd.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import gb.m;
import java.util.ArrayList;
import java.util.LinkedList;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.a1;
import net.daum.android.cafe.util.z0;

public final class j extends RelativeLayout {
    public final LinearLayout b;
    public final View c;
    public final View d;
    public final int e;
    public final int f;
    public final int g;
    public final ArrayList h;
    public int i;
    public final int j;
    public final int k;
    public boolean l;
    public static final int m;

    public j(Context context0) {
        this(context0, null);
    }

    public j(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public j(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.h = new ArrayList();
        this.i = 1;
        View.inflate(context0, V0.odometer, this);
        this.b = (LinearLayout)this.findViewById(T0.view_odomater);
        this.c = this.findViewById(T0.view_odomater_mask);
        this.d = this.findViewById(T0.view_odomater_mask_block);
        this.findViewById(T0.view_odomater_touch_blocker).setOnTouchListener(new c(6));
        this.e = this.getResources().getDimensionPixelSize(R0.counter_digit_item_height);
        this.f = this.getResources().getDimensionPixelSize(R0.counter_digit_item_width);
        this.j = this.getResources().getDimensionPixelSize(R0.counter_digit_comma_width);
        this.g = this.getResources().getDimensionPixelSize(R0.counter_height);
        this.k = this.getResources().getDimensionPixelSize(R0.odo_meter_font_size);
    }

    public void addOne() {
        ArrayList arrayList0 = this.h;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            RecyclerView recyclerView0 = (RecyclerView)arrayList0.get(v1);
            int v2 = ((LinearLayoutManager)recyclerView0.getLayoutManager()).findFirstCompletelyVisibleItemPosition() % 10;
            int v3 = (int)(((Integer)recyclerView0.getTag()));
            int v4 = v3 <= v2 ? v3 + 10 - v2 : v3 - v2;
            if(v2 != v3) {
                recyclerView0.smoothScrollBy(0, this.e * v4);
            }
        }
    }

    public void focusOn() {
        this.d.animate().setDuration(300L).alpha(1.0f).start();
    }

    public int getDiff() {
        return this.i;
    }

    public void reset() {
        this.b.removeAllViews();
        this.h.clear();
    }

    public void set(int v, boolean z) {
        this.i = 0;
        this.l = z;
        this.setCounter(v);
    }

    private void setCounter(int v) {
        this.reset();
        int v1 = v - this.getDiff();
        LinkedList linkedList0 = new LinkedList();
        while(v > 0) {
            linkedList0.push(((int)(v % 10)));
            v /= 10;
        }
        LinkedList linkedList1 = new LinkedList();
        while(v1 > 0) {
            linkedList1.push(((int)(v1 % 10)));
            v1 /= 10;
        }
        int v2 = linkedList0.size();
        if(v2 > linkedList1.size()) {
            linkedList1.add(0, 0);
        }
        this.c.setAlpha(1.0f);
        this.d.setAlpha(0.0f);
        for(int v3 = 0; v3 < v2; ++v3) {
            if((v2 - v3) % 3 == 0 && v3 != 0 && v2 != v3) {
                TextView textView0 = new TextView(this.getContext());
                LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(this.j, this.e);
                linearLayout$LayoutParams0.gravity = 17;
                linearLayout$LayoutParams0.bottomMargin = z0.dp2px(3);
                textView0.setLayoutParams(linearLayout$LayoutParams0);
                textView0.setGravity(81);
                textView0.setIncludeFontPadding(false);
                textView0.setTextColor(this.getContext().getColor(Q0.type_only_black));
                textView0.setTextSize(0, ((float)this.k) * 0.8f);
                textView0.setHeight(this.k);
                textView0.setText(",");
                textView0.setTextAppearance(a1.RobotoBold);
                this.b.addView(textView0);
                this.post(new m(textView0, 25));
            }
            RecyclerView recyclerView0 = new RecyclerView(this.getContext());
            recyclerView0.setLayoutParams(new LinearLayout.LayoutParams(this.f, this.g));
            recyclerView0.setAdapter(new i());  // 初始化器: LLd/b;-><init>()V
            recyclerView0.setLayoutManager(new LinearLayoutManager(this.getContext()));
            this.b.addView(recyclerView0);
            int v4 = ((int)(((Integer)linkedList1.get(v3)))) + (((v3 > 5 ? 5 : v3) + 1) * 10 - 2);
            recyclerView0.setTag(v4);
            recyclerView0.post(new n(this, v4, recyclerView0, 10));
            this.h.add(recyclerView0);
        }
    }

    public void setDiff(int v) {
        this.i = v;
    }
}

