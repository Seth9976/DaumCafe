package n3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import f3.E;
import q3.a;

public final class n implements p {
    public final long b;
    public final E c;

    public n(E e0, long v) {
        super();
        this.b = v;
        this.c = e0;
    }

    @Override  // n3.p
    public final Object apply(Object object0) {
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("next_request_ms", this.b);
        E e0 = this.c;
        if(((SQLiteDatabase)object0).update("transport_contexts", contentValues0, "backend_name = ? and priority = ?", new String[]{e0.getBackendName(), String.valueOf(a.toInt(e0.getPriority()))}) < 1) {
            contentValues0.put("backend_name", e0.getBackendName());
            contentValues0.put("priority", a.toInt(e0.getPriority()));
            ((SQLiteDatabase)object0).insert("transport_contexts", null, contentValues0);
        }
        return null;
    }
}

