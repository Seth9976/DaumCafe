package Q6;

import P6.a;
import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import jeb.synthetic.TWR;

public final class c extends a {
    public static c b;

    public List getAll() {
        List list0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            cursor0 = this.getDAO().getDB().query("emoticon_logs", null, null, null, null, null, "_id ASC");
            if(cursor0 != null && cursor0.getCount() != 0) {
                cursor0.moveToFirst();
                while(true) {
                    if(cursor0.isAfterLast()) {
                        goto label_14;
                    }
                    ((ArrayList)list0).add(this.populateObject(cursor0));
                    cursor0.moveToNext();
                }
            }
            goto label_16;
        }
        catch(Exception unused_ex) {
            if(cursor0 == null) {
                return list0;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_14:
        cursor0.close();
        return list0;
    label_16:
        if(cursor0 != null) {
            cursor0.close();
        }
        return list0;
    }

    @Override  // P6.a
    public String getPrimaryColumnName() [...] // Inlined contents

    public String getPrimaryCondition(b b0) {
        return "_id=\'" + b0.getId() + "\'";
    }

    @Override  // P6.a
    public String getPrimaryCondition(Object object0) {
        return this.getPrimaryCondition(((b)object0));
    }

    public String getPrimarykey(b b0) {
        return b0.getId();
    }

    @Override  // P6.a
    public String getPrimarykey(Object object0) {
        return this.getPrimarykey(((b)object0));
    }

    public int getRowCount() {
        Cursor cursor0;
        int v = 0;
        try {
            cursor0 = null;
            cursor0 = this.getDAO().getDB().query("emoticon_logs", null, null, null, null, null, "_id ASC");
            if(cursor0 != null) {
                v = cursor0.getCount();
            }
        }
        catch(Exception unused_ex) {
            if(cursor0 != null) {
                goto label_12;
            }
            return 0;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        if(cursor0 != null) {
        label_12:
            cursor0.close();
            return v;
        }
        return v;
    }

    public void insertOrUpdate(b b0) {
        this.insertOrUpdate(b0, this.toContentValues(b0));
    }

    public static c instance() {
        if(c.b == null) {
            Class class0 = c.class;
            __monitor_enter(class0);
            try {
                if(c.b == null) {
                    c.b = new c("emoticon_logs");  // 初始化器: LP6/a;-><init>(Ljava/lang/String;)V
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return c.b;
    }

    public b populateObject(Cursor cursor0) {
        return new b(cursor0);
    }

    @Override  // P6.a
    public Object populateObject(Cursor cursor0) {
        return this.populateObject(cursor0);
    }

    public boolean remove(String s) {
        return this.getDAO().getDB().delete("emoticon_logs", "_id =?", new String[]{s}) >= 1;
    }

    public boolean removeRange(String s, String s1) {
        return this.getDAO().getDB().delete("emoticon_logs", "_id >=? AND _id <=?", new String[]{s, s1}) >= 1;
    }

    public ContentValues toContentValues(b b0) {
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("log", b0.getLog());
        return contentValues0;
    }

    @Override  // P6.a
    public ContentValues toContentValues(Object object0) {
        return this.toContentValues(((b)object0));
    }
}

