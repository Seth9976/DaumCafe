package net.daum.android.cafe.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import jeb.synthetic.TWR;
import net.daum.android.cafe.model.SearchHistoryCompat;

public final class k {
    public k() {
        super();
    }

    public static int deleteRecentSearchHistoryAll(SQLiteDatabase sQLiteDatabase0) {
        return sQLiteDatabase0.delete("overall_search_content_history", "", new String[0]);
    }

    public static List getRecentSearchHistoryList(SQLiteDatabase sQLiteDatabase0) {
        List list0 = new ArrayList();
        Cursor cursor0 = sQLiteDatabase0.rawQuery(" SELECT _id, date, query FROM overall_search_content_history ORDER BY _id DESC LIMIT 20", null);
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
                goto label_14;
            }
            catch(Exception throwable0) {
            }
            catch(Throwable unused_ex) {
                goto label_14;
            }
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_14:
        cursor0.close();
        return list0;
    }
}

