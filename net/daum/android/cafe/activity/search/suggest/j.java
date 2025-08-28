package net.daum.android.cafe.activity.search.suggest;

import Bc.d;
import U7.l;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.CheckBox;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.keditor.widget.extention.a;
import gb.m;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.i;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.CafeCalendar;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;
import net.daum.android.cafe.schedule.edit.ScheduleEditActivity;
import net.daum.android.cafe.schedule.edit.ScheduleEditSelectTimeZoneActivity;
import net.daum.android.cafe.schedule.edit.y;
import net.daum.android.cafe.schedule.list.ScheduleListActivity;
import o9.b;
import s5.C;
import sc.c;
import t9.f;
import v9.g;
import v9.r;

public final class j implements View.OnClickListener {
    public final int b;
    public final Object c;
    public final Object d;

    public j(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    public j(String s, g g0) {
        this.b = 7;
        super();
        this.d = s;
        this.c = g0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        Object object0 = this.d;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                net.daum.android.cafe.activity.search.suggest.g g0 = ((k)object1).c.d;
                if(g0 != null) {
                    g0.onKeywordSelect(((String)object0));
                }
                return;
            }
            case 1: {
                ((net.daum.android.cafe.activity.write.article.draftlist.j)object1).c.invoke(((DraftEntry)object0));
                return;
            }
            case 2: {
                ((ScheduleEditActivity)object1).r.etTitle.clearFocus();
                ((ScheduleEditActivity)object1).r.etDescription.clearFocus();
                ((ScheduleEditActivity)object1).r.etPlace.clearFocus();
                t.click(Section.calendar, Page.write_page_2, Layer.time_zone_option);
                Intent intent0 = new Intent(((ScheduleEditActivity)object1), ScheduleEditSelectTimeZoneActivity.class);
                intent0.putExtra("ScheduleTimeZone", ((String)object0));
                intent0.setFlags(0x24000000);
                ((ScheduleEditActivity)object1).startActivityForResult(intent0, RequestCode.SELECT_LOCATION.getCode());
                return;
            }
            case 3: {
                ((y)object1).getClass();
                ((y)object1).c.getClass();
                Intent intent1 = new Intent();
                intent1.putExtra("timezone", ((ScheduleTimeZone)object0));
                ((y)object1).c.setResult(-1, intent1);
                ((y)object1).c.finish();
                return;
            }
            case 4: {
                Context context0 = ((b)object1).itemView.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                c.showUnblockDialog(context0, new a(19, ((b)object1), ((Article)object0)));
                return;
            }
            case 5: {
                ((s5.y)object1).getClass();
                ((View.OnClickListener)object0).onClick(view0);
                C.b().dismiss(((s5.y)object1).z, 1);
                return;
            }
            case 6: {
                ((f)object1).getClass();
                if(((View)object0) instanceof AbsListView) {
                    ((AbsListView)(((View)object0))).scrollBy(0, 0);
                    ((AbsListView)(((View)object0))).setSelection(0);
                }
                else if(((View)object0) instanceof WebView) {
                    ((WebView)(((View)object0))).post(new m(((WebView)(((View)object0))), 20));
                }
                else if(((View)object0) instanceof RecyclerView) {
                    ((RecyclerView)(((View)object0))).scrollToPosition(0);
                }
                View.OnClickListener view$OnClickListener0 = ((f)object1).e;
                if(view$OnClickListener0 != null) {
                    view$OnClickListener0.onClick(view0);
                }
                return;
            }
            case 7: {
                i i0 = new i(((String)object0), "");
                t.click(Section.cafe, Page.cafe_home, Layer.mplus_banner, i0);
                Context context1 = ((g)object1).itemView.getContext();
                A.checkNotNullExpressionValue(context1, "getContext(...)");
                ComponentActivity componentActivity0 = net.daum.android.cafe.extension.k.scanForActivity(context1);
                if(componentActivity0 != null) {
                    d.INSTANCE.openCafeSchemeOrWebBrowserActivity(componentActivity0, ((String)object0));
                }
                return;
            }
            case 8: {
                ((r)object1).getClass();
                t.click$default(Section.cafe, Page.cafe_home, Layer.calendar_shortcut, null, null, null, 56, null);
                Intent intent2 = new Intent(((r)object1).getContext(), ScheduleListActivity.class);
                intent2.putExtra("grpcode", ((r)object1).b);
                intent2.putExtra("fldid", ((CafeCalendar)object0).getFldid());
                Context context2 = ((r)object1).getContext();
                A.checkNotNullExpressionValue(context2, "getContext(...)");
                ComponentActivity componentActivity1 = net.daum.android.cafe.extension.k.scanForActivity(context2);
                if(componentActivity1 != null) {
                    componentActivity1.startActivityForResult(intent2, RequestCode.SCHEDULE_OPEN.getCode());
                    componentActivity1.overridePendingTransition(N0.slide_up, N0.hold);
                }
                return;
            }
            case 9: {
                if(((l)object1) != null) {
                    ((l)object1).invoke(Boolean.valueOf(((CheckBox)object0).isChecked()));
                }
                return;
            }
            default: {
                ((ya.m)object1).getClass();
                Bundle bundle0 = new Bundle();
                bundle0.putParcelable("TAG_BOOKMARK", ((TagBookmark)object0));
                ((ya.m)object1).getParentFragmentManager().setFragmentResult("REQUEST_KEY_TAG_SELECT", bundle0);
                ((ya.m)object1).getDialog().dismiss();
            }
        }
    }
}

