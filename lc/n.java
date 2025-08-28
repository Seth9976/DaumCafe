package lc;

import android.content.Context;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDate;
import java.util.List;
import l9.f;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.schedule.ScheduleViewData;
import net.daum.android.cafe.util.z0;

public final class n extends FrameLayout {
    public final RecyclerView b;
    public final c c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final LinearLayoutManager g;

    public n(Context context0, c c0) {
        super(context0);
        this.c = c0;
        RecyclerView recyclerView0 = new RecyclerView(context0);
        this.b = recyclerView0;
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(context0, 1, false);
        this.g = linearLayoutManager0;
        recyclerView0.setLayoutManager(linearLayoutManager0);
        recyclerView0.setAdapter(c0);
        recyclerView0.setClipToPadding(false);
        LinearLayout linearLayout0 = new LinearLayout(context0);
        this.d = linearLayout0;
        linearLayout0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout0.setOrientation(1);
        linearLayout0.setGravity(17);
        linearLayout0.setVisibility(4);
        TextView textView0 = new TextView(context0);
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, -2);
        linearLayout$LayoutParams0.gravity = 1;
        linearLayout$LayoutParams0.leftMargin = z0.dp2px(20);
        linearLayout$LayoutParams0.rightMargin = z0.dp2px(20);
        textView0.setLayoutParams(linearLayout$LayoutParams0);
        textView0.setTextSize(15.0f);
        textView0.setTextColor(context0.getResources().getColor(Q0.type_3));
        textView0.setText(Z0.ScheduleListView_empty_event);
        textView0.setGravity(17);
        this.e = textView0;
        TextView textView1 = new TextView(context0);
        LinearLayout.LayoutParams linearLayout$LayoutParams1 = new LinearLayout.LayoutParams(z0.dp2px(100), z0.dp2px(40));
        linearLayout$LayoutParams1.topMargin = z0.dp2px(24);
        linearLayout$LayoutParams1.gravity = 1;
        textView1.setText(Z0.ErrorLayout_button_retry);
        textView1.setLayoutParams(linearLayout$LayoutParams1);
        textView1.setTextSize(15.0f);
        textView1.setGravity(17);
        textView1.setTextColor(context0.getResources().getColor(Q0.type_only_white));
        textView1.setBackgroundResource(S0.comm_btn_create);
        textView1.setVisibility(8);
        this.f = textView1;
        linearLayout0.addView(textView0);
        linearLayout0.addView(textView1);
        textView1.setOnClickListener(new f(c0, 3));
        this.addView(linearLayout0);
        this.addView(recyclerView0);
    }

    public void scrollToDate(LocalDate localDate0) {
        int v = this.c.findFirstItemIndex(localDate0);
        if(v == -1) {
            return;
        }
        this.b.smoothScrollBy(0, 1);
        this.g.scrollToPositionWithOffset(v, 0);
    }

    public ScheduleViewData scrollToScheduleId(long v) {
        return this.c.findItemFromScheduleId(v);
    }

    public void setBottomPadding(int v) {
        int v1 = z0.dp2px(5);
        int v2 = z0.dp2px(25);
        this.b.setPadding(0, v1, 0, v2 + v);
    }

    public void setToggleScheduleList(int v, boolean z, boolean z1, int v1) {
        LinearLayout linearLayout0 = this.d;
        int v2 = 0;
        if(z) {
            linearLayout0.setPadding(0, 0, 0, v1);
            this.e.setText(v);
        }
        this.b.setVisibility((z ? 8 : 0));
        linearLayout0.setVisibility((z ? 0 : 4));
        TextView textView0 = this.f;
        if(!z1) {
            v2 = 8;
        }
        textView0.setVisibility(v2);
    }

    public void showEmptyLayout(int v, boolean z, int v1) {
        this.setToggleScheduleList(v, true, z, v1);
    }

    public void updateScheduleData(List list0, int v) {
        this.c.setScheduleData(list0, v);
    }
}

