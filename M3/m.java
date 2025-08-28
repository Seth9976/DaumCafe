package m3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;
import f3.E;
import n3.p;
import n3.r;
import o3.a;

public final class m implements p, a {
    public final long b;
    public final Object c;
    public final Object d;

    public m(long v, Object object0, Object object1) {
        this.c = object0;
        this.d = object1;
        this.b = v;
        super();
    }

    @Override  // n3.p
    public Object apply(Object object0) {
        LogEventDropped.Reason logEventDropped$Reason0 = (LogEventDropped.Reason)this.d;
        String s = (String)this.c;
        boolean z = ((Boolean)r.g(((SQLiteDatabase)object0).rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{s, Integer.toString(logEventDropped$Reason0.getNumber())}), new androidx.glance.session.m(16))).booleanValue();
        long v = this.b;
        if(!z) {
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("log_source", s);
            contentValues0.put("reason", logEventDropped$Reason0.getNumber());
            contentValues0.put("events_dropped_count", v);
            ((SQLiteDatabase)object0).insert("log_event_dropped", null, contentValues0);
            return null;
        }
        ((SQLiteDatabase)object0).execSQL(androidx.compose.ui.contentcapture.a.j(v, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{s, Integer.toString(logEventDropped$Reason0.getNumber())});
        return null;
    }

    @Override  // o3.a
    public Object execute() {
        long v = ((n)this.c).g.getTime();
        ((r)((n)this.c).c).recordNextCallTime(((E)this.d), v + this.b);
        return null;
    }
}

