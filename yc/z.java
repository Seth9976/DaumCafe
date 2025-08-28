package yc;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import net.daum.android.cafe.schedule.detail.ScheduleDetailActivity;
import net.daum.android.cafe.schedule.list.ScheduleListActivity;

public final class z extends f {
    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        Uri uri0 = this.a;
        String s = uri0.getQueryParameter("grpcode");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = uri0.getQueryParameter("fldid");
        if(s2 == null) {
            s2 = "";
        }
        String s3 = uri0.getQueryParameter("type");
        if(s3 == null) {
            s3 = "";
        }
        String s4 = uri0.getQueryParameter("scheduleid");
        if(s4 != null) {
            s1 = s4;
        }
        if("list".equals(s3) || "create".equals(s3) || "delete".equals(s3)) {
            Intent intent1 = new Intent(context0, ScheduleListActivity.class);
            intent1.putExtra("grpcode", s);
            intent1.putExtra("fldid", s2);
            intent1.putExtra("fromShortcut", true);
            context0.startActivity(intent1);
        }
        else if("modify".equals(s3)) {
            Intent intent0 = new Intent(context0, ScheduleDetailActivity.class);
            intent0.putExtra("grpcode", s);
            intent0.putExtra("fldid", s2);
            intent0.putExtra("scheduleId", Long.parseLong(s1));
            context0.startActivity(intent0);
        }
    }
}

