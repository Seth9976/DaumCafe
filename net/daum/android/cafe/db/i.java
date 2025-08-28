package net.daum.android.cafe.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import jeb.synthetic.TWR;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.legacy.SavedBoard;

public final class i {
    public i() {
        super();
    }

    public static boolean addRecentBoard(SQLiteDatabase sQLiteDatabase0, SavedBoard savedBoard0) {
        long v;
        SQLiteStatement sQLiteStatement0;
        try {
            try {
                sQLiteStatement0 = sQLiteDatabase0.compileStatement("INSERT INTO recent_board (userid, grpcode, fldid, fldname, fldtype) VALUES (?, ?, ?, ?, ?)");
                sQLiteStatement0.bindString(1, savedBoard0.getUserid());
                sQLiteStatement0.bindString(2, savedBoard0.getGrpcode());
                sQLiteStatement0.bindString(3, savedBoard0.getFldid());
                sQLiteStatement0.bindString(4, savedBoard0.getFldname());
                if(savedBoard0.getFldtype() == null) {
                    sQLiteStatement0.bindNull(5);
                }
                else {
                    sQLiteStatement0.bindString(5, savedBoard0.getFldtype());
                }
                v = sQLiteStatement0.executeInsert();
            }
            catch(Exception unused_ex) {
                return false;
            }
            try {
                sQLiteStatement0.clearBindings();
            }
            catch(Exception unused_ex) {
            }
            return v != -1L;
        }
        catch(Throwable throwable0) {
            try {
                throw throwable0;
            }
            catch(Exception unused_ex) {
                return false;
            }
            catch(Throwable throwable0) {
            }
        }
        throw throwable0;
    }

    public static ArrayList getRecentBoardList(SQLiteDatabase sQLiteDatabase0, String s, String s1, int v) {
        Cursor cursor0;
        ArrayList arrayList0 = new ArrayList();
        StringBuilder stringBuilder0 = a.w(" SELECT _id, userid, grpcode, fldid, fldname, fldtype  FROM recent_board  WHERE userid = \'", s, "\' AND grpcode = \'", s1, "\' ORDER BY _id DESC LIMIT ");
        stringBuilder0.append(v);
        try {
            cursor0 = sQLiteDatabase0.rawQuery(stringBuilder0.toString(), null);
        }
        catch(Exception unused_ex) {
            return arrayList0;
        }
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    do {
                        Board board0 = new Board();
                        board0.setFldid(cursor0.getString(3));
                        board0.setName(cursor0.getString(4));
                        board0.setBoardType(cursor0.getString(5));
                        board0.setHasNewChild(false);
                        arrayList0.add(board0);
                    }
                    while(cursor0.moveToNext());
                }
            }
            catch(Throwable throwable0) {
                try {
                    TWR.safeClose$NT(cursor0, throwable0);
                    throw throwable0;
                label_17:
                    if(cursor0 != null) {
                        cursor0.close();
                    }
                }
                catch(Exception unused_ex) {
                }
                return arrayList0;
            }
        }
        goto label_17;
    }
}

