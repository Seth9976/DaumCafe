package net.daum.android.cafe.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import bc.a;
import java.util.ArrayList;
import jeb.synthetic.TWR;
import net.daum.android.cafe.model.write.TempWriteArticle;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.d;
import net.daum.android.cafe.util.z;

public final class m {
    public m() {
        super();
    }

    public static void a(int v, SQLiteDatabase sQLiteDatabase0, TempWriteArticle tempWriteArticle0) {
        tempWriteArticle0.makeArticleAttach();
        if(tempWriteArticle0.getAttachSize() == 0) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        d d0 = new d("f0e7912a5b8eea2a7f733b40027dc883");
        int v1 = tempWriteArticle0.getAttachSize();
        for(int v2 = 0; v2 < v1; ++v2) {
            String s = tempWriteArticle0.getAttach(v2).getPlainAttachInfo();
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("write_tmp_id", v);
            contentValues0.put("type", tempWriteArticle0.getAttach(v2).getType());
            contentValues0.put("path", d0.encrypt(s));
            sQLiteDatabase0.insert("tmp_write_attach", null, contentValues0);
            stringBuilder0.setLength(0);
        }
    }

    public static void b(int v, SQLiteDatabase sQLiteDatabase0, TempWriteArticle tempWriteArticle0) {
        Cursor cursor0 = sQLiteDatabase0.rawQuery(" select _id, write_tmp_id, type, path  from tmp_write_attach " + (" where write_tmp_id = " + v + " "), null);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    d d0 = new d("f0e7912a5b8eea2a7f733b40027dc883");
                    do {
                        String s = cursor0.getString(3);
                        String s1 = d0.decrypt(s);
                        tempWriteArticle0.addArticleAttach(cursor0.getString(2), s, s1);
                    }
                    while(cursor0.moveToNext());
                }
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        }
        if(cursor0 != null) {
            cursor0.close();
        }
    }

    public static boolean delete(SQLiteDatabase sQLiteDatabase0, int v) {
        try {
            sQLiteDatabase0.execSQL("delete from tmp_write_attach where write_tmp_id = \'" + v + "\'");
            sQLiteDatabase0.execSQL("delete from tmp_write where _id = \'" + v + "\'");
            return true;
        }
        catch(Exception unused_ex) {
            return false;
        }
    }

    public static TempWriteArticle getTmpWrite(SQLiteDatabase sQLiteDatabase0, int v) {
        TempWriteArticle tempWriteArticle0 = new TempWriteArticle();
        Cursor cursor0 = sQLiteDatabase0.rawQuery(" select _id, grpcode, grpid, grpname, node, fldid, fldname, boardtype, subject, content, isscrap, iscopy, ishidden, isnotice, parid, parbbsdepth, pardataregdttm, isreplayfromdaum, mapkey, headCont, mustreadnoti  from tmp_write " + (" where _id = " + v + " "), null);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    tempWriteArticle0.set_id(cursor0.getInt(0));
                    tempWriteArticle0.setGrpcode(cursor0.getString(1));
                    tempWriteArticle0.setGrpid(cursor0.getString(2));
                    tempWriteArticle0.setGrpName(cursor0.getString(3));
                    tempWriteArticle0.setNode(cursor0.getString(4));
                    tempWriteArticle0.setFldid(cursor0.getString(5));
                    tempWriteArticle0.setFldName(cursor0.getString(6));
                    tempWriteArticle0.setBoardType(cursor0.getString(7));
                    tempWriteArticle0.setSubject(cursor0.getString(8));
                    tempWriteArticle0.setContent(cursor0.getString(9));
                    tempWriteArticle0.setScrap(cursor0.getString(10));
                    tempWriteArticle0.setCopy(cursor0.getString(11));
                    tempWriteArticle0.setHidden(cursor0.getString(12));
                    tempWriteArticle0.setNotice(cursor0.getString(13));
                    tempWriteArticle0.setParid(cursor0.getString(14));
                    tempWriteArticle0.setParbbsDepth(cursor0.getString(15));
                    tempWriteArticle0.setPardataRegdttm(cursor0.getString(16));
                    tempWriteArticle0.setReplyFromDaum(cursor0.getString(17));
                    tempWriteArticle0.setMapkeys(cursor0.getString(18));
                    tempWriteArticle0.setHeadCont(cursor0.getString(19));
                    tempWriteArticle0.setMustreadnoti(cursor0.getString(20));
                }
            }
            catch(Exception unused_ex) {
                cursor0.close();
                return tempWriteArticle0;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        try {
            m.b(v, sQLiteDatabase0, tempWriteArticle0);
        }
        catch(Exception exception0) {
            a.e(exception0);
        }
        return tempWriteArticle0;
    }

    public static ArrayList getTmpWriteList(SQLiteDatabase sQLiteDatabase0, String s, boolean z) {
        ArrayList arrayList0 = new ArrayList();
        Cursor cursor0 = sQLiteDatabase0.rawQuery(" select _id, grpcode, grpid, node, fldid, boardtype, subject, content, isscrap, iscopy, ishidden, isnotice, parid, parbbsdepth, pardataregdttm, createdate, headCont ,after316, mustreadnoti from tmp_write " + (" where userid = \'" + s + "\' " + (z ? "AND after316 != \'true\' " : "")) + " order by _id DESC ", null);
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    do {
                        TempWriteArticle tempWriteArticle0 = new TempWriteArticle();
                        tempWriteArticle0.set_id(cursor0.getInt(0));
                        tempWriteArticle0.setGrpcode(cursor0.getString(1));
                        tempWriteArticle0.setGrpid(cursor0.getString(2));
                        tempWriteArticle0.setNode(cursor0.getString(3));
                        tempWriteArticle0.setFldid(cursor0.getString(4));
                        tempWriteArticle0.setBoardType(cursor0.getString(5));
                        tempWriteArticle0.setSubject(cursor0.getString(6));
                        tempWriteArticle0.setContent(cursor0.getString(7));
                        tempWriteArticle0.setScrap(cursor0.getString(8));
                        tempWriteArticle0.setCopy(cursor0.getString(9));
                        tempWriteArticle0.setHidden(cursor0.getString(10));
                        tempWriteArticle0.setNotice(cursor0.getString(11));
                        tempWriteArticle0.setParid(cursor0.getString(12));
                        tempWriteArticle0.setParbbsDepth(cursor0.getString(13));
                        tempWriteArticle0.setPardataRegdttm(cursor0.getString(14));
                        tempWriteArticle0.setDate(cursor0.getString(15));
                        tempWriteArticle0.setHeadCont(cursor0.getString(16));
                        tempWriteArticle0.setAfter316(cursor0.getString(17));
                        tempWriteArticle0.setMustreadnoti(cursor0.getString(18));
                        arrayList0.add(tempWriteArticle0);
                    }
                    while(cursor0.moveToNext());
                }
            }
            catch(Exception unused_ex) {
                cursor0.close();
                return arrayList0;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return arrayList0;
    }

    public static int getTmpWriteSize(SQLiteDatabase sQLiteDatabase0, String s, boolean z) {
        Cursor cursor0 = sQLiteDatabase0.rawQuery((" select count(_id) from tmp_write where userid = \'" + s + "\' " + (z ? "AND after316 != \'true\' " : "")).toString(), null);
        int v = 0;
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    v = cursor0.getInt(0);
                }
            }
            catch(Exception unused_ex) {
                cursor0.close();
                return 0;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return v;
    }

    public static int insert(SQLiteDatabase sQLiteDatabase0, TempWriteArticle tempWriteArticle0, String s) {
        int v1;
        if(tempWriteArticle0.get_id() > -1) {
            m.delete(sQLiteDatabase0, tempWriteArticle0.get_id());
        }
        String s1 = K.getDateStringForLocalDB();
        StringBuffer stringBuffer0 = new StringBuffer(" INSERT INTO tmp_write (userid, grpcode, grpid, grpname, node, fldid, fldname, boardtype, parid, parbbsdepth, pardataregdttm, subject, content, isscrap, iscopy, ishidden, isnotice, isreplayfromdaum, mapkey, headCont, createdate, after316, mustreadnoti)  VALUES(");
        stringBuffer0.append("\'" + s + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getGrpcode() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getGrpid() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getGrpName() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getNode() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getFldid() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getFldName() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getBoardType() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getParid() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getParbbsDepth() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getPardataRegdttm() + "\',");
        stringBuffer0.append("\'" + z.escapeSingleQuoteForSQLLite(tempWriteArticle0.getSubject()) + "\',");
        stringBuffer0.append("\'" + z.escapeSingleQuoteForSQLLite(tempWriteArticle0.getContent()) + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getScrap() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getCopy() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getHidden() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getNotice() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getReplyFromDaum() + "\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getMapkeys() + "\',");
        stringBuffer0.append("\'" + z.escapeSingleQuoteForSQLLite(tempWriteArticle0.getHeadCont()) + "\',");
        stringBuffer0.append("\'" + s1 + "\',");
        stringBuffer0.append("\'true\',");
        stringBuffer0.append("\'" + tempWriteArticle0.getMustreadnoti() + "\'");
        stringBuffer0.append(")");
        try {
            sQLiteDatabase0.execSQL(stringBuffer0.toString());
        }
        catch(Exception unused_ex) {
            return -1;
        }
        Cursor cursor0 = sQLiteDatabase0.rawQuery("SELECT last_insert_rowid() FROM tmp_write;", null);
        int v = 0;
        if(cursor0 == null) {
            goto label_37;
        label_39:
            cursor0.close();
            return -1;
        label_42:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        else {
            try {
                if(cursor0.moveToFirst()) {
                    v1 = cursor0.getInt(0);
                }
                else {
                    v1 = 0;
                    goto label_44;
                label_37:
                    v1 = 0;
                }
            }
            catch(Exception unused_ex) {
                goto label_39;
            }
            catch(Throwable throwable0) {
                goto label_42;
            }
        }
    label_44:
        cursor0.close();
        if(tempWriteArticle0.isAutoSave()) {
            try {
                sQLiteDatabase0.execSQL("UPDATE tmp_write SET _id = 0 where _id = " + v1);
                goto label_49;
            label_48:
                v = v1;
            }
            catch(Exception unused_ex) {
            }
        }
        else {
            goto label_48;
        }
        try {
        label_49:
            m.a(v, sQLiteDatabase0, tempWriteArticle0);
            return v;
        }
        catch(Exception unused_ex) {
            return -1;
        }
    }
}

