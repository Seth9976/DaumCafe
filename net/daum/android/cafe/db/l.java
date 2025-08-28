package net.daum.android.cafe.db;

import B.e;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import jeb.synthetic.TWR;
import net.daum.android.cafe.model.SearchHistoryCompat;

public final class l {
    public l() {
        super();
    }

    public static int deleteRecentSearchHistoryAll(SQLiteDatabase sQLiteDatabase0, String s) {
        return sQLiteDatabase0.delete("search_content_history", "userid = ?", new String[]{s});
    }

    public static List getRecentSearchHistoryList(SQLiteDatabase sQLiteDatabase0, String s) {
        Cursor cursor0;
        List list0 = new ArrayList();
        StringBuilder stringBuilder0 = e.y(" SELECT _id, date, query FROM search_content_history WHERE userid = \'", s, "\' ORDER BY _id DESC LIMIT 20");
        try {
            cursor0 = sQLiteDatabase0.rawQuery(stringBuilder0.toString(), null);
        }
        catch(Exception unused_ex) {
            return list0;
        }
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    do {
                        SearchHistoryCompat searchHistoryCompat0 = new SearchHistoryCompat();
                        searchHistoryCompat0.set_id(cursor0.getInt(0));
                        searchHistoryCompat0.setDate(cursor0.getString(1));
                        searchHistoryCompat0.setQuery(cursor0.getString(2));
                        ((ArrayList)list0).add(searchHistoryCompat0);
                    }
                    while(cursor0.moveToNext());
                }
            }
            catch(Throwable throwable0) {
                try {
                    TWR.safeClose$NT(cursor0, throwable0);
                    throw throwable0;
                label_15:
                    if(cursor0 != null) {
                        cursor0.close();
                    }
                }
                catch(Exception unused_ex) {
                }
                return list0;
            }
        }
        goto label_15;
    }
}

