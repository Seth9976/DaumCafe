package nc;

import A9.a;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import java.util.List;
import java.util.function.Consumer;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.schedule.calendar.DateViewState;
import net.daum.android.cafe.util.z;

public final class c extends z1 {
    public final TextView b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;
    public final GradientDrawable g;
    public final GradientDrawable h;
    public final GradientDrawable i;
    public final View j;
    public final View k;

    public c(View view0, Consumer consumer0) {
        super(view0);
        this.b = (TextView)view0.findViewById(T0.item_date_title);
        this.j = view0.findViewById(T0.item_date_selected);
        this.k = view0.findViewById(T0.item_calendar_layout_events);
        View view1 = view0.findViewById(T0.item_calendar_dot_1);
        this.c = view1;
        View view2 = view0.findViewById(T0.item_calendar_dot_2);
        this.d = view2;
        View view3 = view0.findViewById(T0.item_calendar_dot_3);
        this.e = view3;
        this.g = (GradientDrawable)view1.getBackground();
        this.h = (GradientDrawable)view2.getBackground();
        this.i = (GradientDrawable)view3.getBackground();
        this.f = view0.findViewById(T0.item_calendar_dot_more);
        view0.setOnClickListener(new a(26, this, consumer0));
    }

    public void bind(DateViewState dateViewState0) {
        int v3;
        int v2;
        this.itemView.setClickable(true);
        TextView textView0 = this.b;
        textView0.setText(String.format("%d", dateViewState0.getDate()));
        Context context0 = this.itemView.getContext();
        this.itemView.setContentDescription(z.getTemplateMessage(context0, ((dateViewState0.getEventColors() == null ? 0 : dateViewState0.getEventColors().size()) <= 0 ? Z0.ScheduleListView_mon_date_no_schedule_description : Z0.ScheduleListView_mon_date_have_schedule_description), new String[]{"" + dateViewState0.getDate()}));
        List list0 = dateViewState0.getEventColors();
        int v = list0 == null ? 0 : list0.size();
        this.f.setVisibility((v <= 3 ? 8 : 0));
        int v1 = -1;
        View view0 = this.e;
        if(v == 3) {
            String s = (String)list0.get(2);
            try {
                v2 = -1;
                v2 = Color.parseColor(s);
            }
            catch(IllegalArgumentException unused_ex) {
            }
            this.i.setColor(v2);
            view0.setVisibility(0);
        }
        else {
            view0.setVisibility(8);
        }
        View view1 = this.d;
        if(v > 1) {
            String s1 = (String)list0.get(1);
            try {
                v3 = -1;
                v3 = Color.parseColor(s1);
            }
            catch(IllegalArgumentException unused_ex) {
            }
            this.h.setColor(v3);
            view1.setVisibility(0);
        }
        else {
            view1.setVisibility(8);
        }
        View view2 = this.c;
        if(v > 0) {
            String s2 = (String)list0.get(0);
            try {
                v1 = Color.parseColor(s2);
            }
            catch(IllegalArgumentException unused_ex) {
            }
            this.g.setColor(v1);
            view2.setVisibility(0);
        }
        else {
            view2.setVisibility(8);
        }
        boolean z = dateViewState0.isToday();
        textView0.setTypeface(null, ((int)z));
        View view3 = this.k;
        View view4 = this.j;
        if(dateViewState0.isSelected()) {
            textView0.setTypeface(null, 0);
            textView0.setTextColor(this.itemView.getResources().getColor(Q0.type_only_white));
            view4.setVisibility(0);
            view3.setVisibility(8);
            return;
        }
        if(z) {
            textView0.setTypeface(null, 1);
            textView0.setTextColor(this.itemView.getResources().getColor(Q0.type_blue));
            view4.setVisibility(8);
            view3.setVisibility(0);
            return;
        }
        textView0.setTypeface(null, 0);
        textView0.setTextColor(this.itemView.getResources().getColor(Q0.type_1));
        view4.setVisibility(8);
        view3.setVisibility(0);
    }

    public void clear() {
        this.b.setText("");
        this.k.setVisibility(8);
        this.j.setVisibility(8);
        this.itemView.setClickable(false);
    }
}

