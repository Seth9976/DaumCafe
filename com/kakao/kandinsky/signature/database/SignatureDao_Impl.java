package com.kakao.kandinsky.signature.database;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.i;
import androidx.room.m0;
import androidx.room.n;
import androidx.room.p0;
import androidx.room.util.b;
import androidx.room.util.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import jeb.synthetic.TWR;
import kotlinx.coroutines.flow.h;

public final class SignatureDao_Impl implements SignatureDao {
    private final RoomDatabase __db;
    private final n __insertionAdapterOfSignatureEntity;
    private final p0 __preparedStmtOfDelete;
    private final p0 __preparedStmtOfDeleteOldData;

    public SignatureDao_Impl(RoomDatabase roomDatabase0) {
        super();
        this.__db = roomDatabase0;
        this.__insertionAdapterOfSignatureEntity = new n(roomDatabase0) {
            {
                SignatureDao_Impl.this = signatureDao_Impl0;
                super(roomDatabase0);
            }

            public void bind(C1.n n0, SignatureEntity signatureEntity0) {
                n0.bindLong(1, ((long)signatureEntity0.getUid()));
                n0.bindString(2, signatureEntity0.getType());
                n0.bindLong(3, signatureEntity0.getUpdatedTime());
                n0.bindString(4, signatureEntity0.getData());
                n0.bindDouble(5, ((double)signatureEntity0.getSize()));
                n0.bindDouble(6, ((double)signatureEntity0.getAngle()));
                n0.bindDouble(7, ((double)signatureEntity0.getHorizontalPaddingRatio()));
                n0.bindDouble(8, ((double)signatureEntity0.getVerticalPaddingRatio()));
                n0.bindString(9, signatureEntity0.getOriginalSize());
                n0.bindDouble(10, ((double)signatureEntity0.getFontSize()));
                n0.bindDouble(11, ((double)signatureEntity0.getLineHeight()));
                n0.bindLong(12, ((long)signatureEntity0.getColor()));
                n0.bindDouble(13, ((double)signatureEntity0.getAlpha()));
                n0.bindLong(14, ((long)signatureEntity0.getBackground()));
                n0.bindDouble(15, ((double)signatureEntity0.getBackgroundAlpha()));
                n0.bindString(16, signatureEntity0.getBoundsSize());
                n0.bindString(17, signatureEntity0.getTextPadding());
                n0.bindLong(18, ((long)signatureEntity0.getBold()));
                n0.bindLong(19, ((long)signatureEntity0.getItalic()));
                n0.bindLong(20, ((long)signatureEntity0.getUnderLine()));
                n0.bindLong(21, ((long)signatureEntity0.getAlign()));
                if(signatureEntity0.getFont() == null) {
                    n0.bindNull(22);
                }
                else {
                    n0.bindLong(22, ((long)(((int)signatureEntity0.getFont()))));
                }
                n0.bindLong(23, ((long)signatureEntity0.getWatermark()));
            }

            @Override  // androidx.room.n
            public void bind(C1.n n0, Object object0) {
                this.bind(n0, ((SignatureEntity)object0));
            }

            @Override  // androidx.room.p0
            public String createQuery() {
                return "INSERT OR REPLACE INTO `signature` (`uid`,`type`,`updatedTime`,`data`,`size`,`angle`,`horizontalPaddingRatio`,`verticalPaddingRatio`,`originalSize`,`fontSize`,`lineHeight`,`color`,`alpha`,`background`,`backgroundAlpha`,`boundsSize`,`textPadding`,`bold`,`italic`,`underLine`,`align`,`font`,`watermark`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__preparedStmtOfDelete = new p0(roomDatabase0) {
            {
                SignatureDao_Impl.this = signatureDao_Impl0;
                super(roomDatabase0);
            }

            @Override  // androidx.room.p0
            public String createQuery() {
                return "DELETE FROM signature WHERE uid = ?";
            }
        };
        this.__preparedStmtOfDeleteOldData = new p0(roomDatabase0) {
            {
                SignatureDao_Impl.this = signatureDao_Impl0;
                super(roomDatabase0);
            }

            @Override  // androidx.room.p0
            public String createQuery() {
                return "DELETE FROM signature where updatedTime NOT IN (SELECT updatedTime FROM signature ORDER BY updatedTime DESC LIMIT 100)";
            }
        };
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDao
    public void delete(int v) {
        this.__db.assertNotSuspendingTransaction();
        C1.n n0 = this.__preparedStmtOfDelete.acquire();
        n0.bindLong(1, ((long)v));
        try {
            this.__db.beginTransaction();
            try {
                n0.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            }
            catch(Throwable throwable1) {
                this.__db.endTransaction();
                throw throwable1;
            }
            this.__db.endTransaction();
        }
        catch(Throwable throwable0) {
            this.__preparedStmtOfDelete.release(n0);
            throw throwable0;
        }
        this.__preparedStmtOfDelete.release(n0);
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDao
    public void deleteOldData() {
        this.__db.assertNotSuspendingTransaction();
        C1.n n0 = this.__preparedStmtOfDeleteOldData.acquire();
        try {
            this.__db.beginTransaction();
            try {
                n0.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            }
            catch(Throwable throwable1) {
                this.__db.endTransaction();
                throw throwable1;
            }
            this.__db.endTransaction();
        }
        catch(Throwable throwable0) {
            this.__preparedStmtOfDeleteOldData.release(n0);
            throw throwable0;
        }
        this.__preparedStmtOfDeleteOldData.release(n0);
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDao
    public List getAll() {
        boolean z3;
        Integer integer0;
        int v31;
        boolean z2;
        int v29;
        boolean z1;
        int v28;
        boolean z;
        int v27;
        List list0;
        m0 m00 = m0.acquire("SELECT * FROM signature ORDER BY updatedTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.__db, m00, false, null);
        try {
            int v = b.getColumnIndexOrThrow(cursor0, "uid");
            int v1 = b.getColumnIndexOrThrow(cursor0, "type");
            int v2 = b.getColumnIndexOrThrow(cursor0, "updatedTime");
            int v3 = b.getColumnIndexOrThrow(cursor0, "data");
            int v4 = b.getColumnIndexOrThrow(cursor0, "size");
            int v5 = b.getColumnIndexOrThrow(cursor0, "angle");
            int v6 = b.getColumnIndexOrThrow(cursor0, "horizontalPaddingRatio");
            int v7 = b.getColumnIndexOrThrow(cursor0, "verticalPaddingRatio");
            int v8 = b.getColumnIndexOrThrow(cursor0, "originalSize");
            int v9 = b.getColumnIndexOrThrow(cursor0, "fontSize");
            int v10 = b.getColumnIndexOrThrow(cursor0, "lineHeight");
            int v11 = b.getColumnIndexOrThrow(cursor0, "color");
            int v12 = b.getColumnIndexOrThrow(cursor0, "alpha");
            int v13 = b.getColumnIndexOrThrow(cursor0, "background");
            int v14 = b.getColumnIndexOrThrow(cursor0, "backgroundAlpha");
            int v15 = b.getColumnIndexOrThrow(cursor0, "boundsSize");
            int v16 = b.getColumnIndexOrThrow(cursor0, "textPadding");
            int v17 = b.getColumnIndexOrThrow(cursor0, "bold");
            int v18 = b.getColumnIndexOrThrow(cursor0, "italic");
            int v19 = b.getColumnIndexOrThrow(cursor0, "underLine");
            int v20 = b.getColumnIndexOrThrow(cursor0, "align");
            int v21 = b.getColumnIndexOrThrow(cursor0, "font");
            int v22 = b.getColumnIndexOrThrow(cursor0, "watermark");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                int v23 = cursor0.getInt(v);
                String s = cursor0.getString(v1);
                long v24 = cursor0.getLong(v2);
                String s1 = cursor0.getString(v3);
                float f = cursor0.getFloat(v4);
                float f1 = cursor0.getFloat(v5);
                float f2 = cursor0.getFloat(v6);
                float f3 = cursor0.getFloat(v7);
                String s2 = cursor0.getString(v8);
                float f4 = cursor0.getFloat(v9);
                float f5 = cursor0.getFloat(v10);
                int v25 = cursor0.getInt(v11);
                float f6 = cursor0.getFloat(v12);
                int v26 = cursor0.getInt(v13);
                float f7 = cursor0.getFloat(v14);
                String s3 = cursor0.getString(v15);
                String s4 = cursor0.getString(v16);
                if(cursor0.getInt(v17) == 0) {
                    v27 = v18;
                    z = false;
                }
                else {
                    v27 = v18;
                    z = true;
                }
                if(cursor0.getInt(v27) == 0) {
                    v18 = v27;
                    v28 = v19;
                    z1 = false;
                }
                else {
                    v18 = v27;
                    v28 = v19;
                    z1 = true;
                }
                if(cursor0.getInt(v28) == 0) {
                    v19 = v28;
                    v29 = v20;
                    z2 = false;
                }
                else {
                    v19 = v28;
                    v29 = v20;
                    z2 = true;
                }
                int v30 = cursor0.getInt(v29);
                v20 = v29;
                if(cursor0.isNull(v21)) {
                    v31 = v22;
                    integer0 = null;
                }
                else {
                    integer0 = cursor0.getInt(v21);
                    v31 = v22;
                }
                if(cursor0.getInt(v31) == 0) {
                    v22 = v31;
                    z3 = false;
                }
                else {
                    v22 = v31;
                    z3 = true;
                }
                ((ArrayList)list0).add(new SignatureEntity(v23, s, v24, s1, f, f1, f2, f3, s2, f4, f5, v25, f6, v26, f7, s3, s4, z, z1, z2, v30, integer0, z3));
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return list0;
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDao
    public h getAllFlow() {
        com.kakao.kandinsky.signature.database.SignatureDao_Impl.4 signatureDao_Impl$40 = new Callable(m0.acquire("SELECT * FROM signature ORDER BY updatedTime DESC", 0)) {
            final m0 val$_statement;

            {
                SignatureDao_Impl.this = signatureDao_Impl0;
                this.val$_statement = m00;
                super();
            }

            @Override
            public Object call() {
                return this.call();
            }

            public List call() {
                boolean z3;
                Integer integer0;
                int v31;
                boolean z2;
                int v29;
                boolean z1;
                int v28;
                boolean z;
                int v27;
                List list0;
                Cursor cursor0 = c.query(SignatureDao_Impl.this.__db, this.val$_statement, false, null);
                try {
                    int v = b.getColumnIndexOrThrow(cursor0, "uid");
                    int v1 = b.getColumnIndexOrThrow(cursor0, "type");
                    int v2 = b.getColumnIndexOrThrow(cursor0, "updatedTime");
                    int v3 = b.getColumnIndexOrThrow(cursor0, "data");
                    int v4 = b.getColumnIndexOrThrow(cursor0, "size");
                    int v5 = b.getColumnIndexOrThrow(cursor0, "angle");
                    int v6 = b.getColumnIndexOrThrow(cursor0, "horizontalPaddingRatio");
                    int v7 = b.getColumnIndexOrThrow(cursor0, "verticalPaddingRatio");
                    int v8 = b.getColumnIndexOrThrow(cursor0, "originalSize");
                    int v9 = b.getColumnIndexOrThrow(cursor0, "fontSize");
                    int v10 = b.getColumnIndexOrThrow(cursor0, "lineHeight");
                    int v11 = b.getColumnIndexOrThrow(cursor0, "color");
                    int v12 = b.getColumnIndexOrThrow(cursor0, "alpha");
                    int v13 = b.getColumnIndexOrThrow(cursor0, "background");
                    int v14 = b.getColumnIndexOrThrow(cursor0, "backgroundAlpha");
                    int v15 = b.getColumnIndexOrThrow(cursor0, "boundsSize");
                    int v16 = b.getColumnIndexOrThrow(cursor0, "textPadding");
                    int v17 = b.getColumnIndexOrThrow(cursor0, "bold");
                    int v18 = b.getColumnIndexOrThrow(cursor0, "italic");
                    int v19 = b.getColumnIndexOrThrow(cursor0, "underLine");
                    int v20 = b.getColumnIndexOrThrow(cursor0, "align");
                    int v21 = b.getColumnIndexOrThrow(cursor0, "font");
                    int v22 = b.getColumnIndexOrThrow(cursor0, "watermark");
                    list0 = new ArrayList(cursor0.getCount());
                    while(cursor0.moveToNext()) {
                        int v23 = cursor0.getInt(v);
                        String s = cursor0.getString(v1);
                        long v24 = cursor0.getLong(v2);
                        String s1 = cursor0.getString(v3);
                        float f = cursor0.getFloat(v4);
                        float f1 = cursor0.getFloat(v5);
                        float f2 = cursor0.getFloat(v6);
                        float f3 = cursor0.getFloat(v7);
                        String s2 = cursor0.getString(v8);
                        float f4 = cursor0.getFloat(v9);
                        float f5 = cursor0.getFloat(v10);
                        int v25 = cursor0.getInt(v11);
                        float f6 = cursor0.getFloat(v12);
                        int v26 = cursor0.getInt(v13);
                        float f7 = cursor0.getFloat(v14);
                        String s3 = cursor0.getString(v15);
                        String s4 = cursor0.getString(v16);
                        if(cursor0.getInt(v17) == 0) {
                            v27 = v18;
                            z = false;
                        }
                        else {
                            v27 = v18;
                            z = true;
                        }
                        if(cursor0.getInt(v27) == 0) {
                            v18 = v27;
                            v28 = v19;
                            z1 = false;
                        }
                        else {
                            v18 = v27;
                            v28 = v19;
                            z1 = true;
                        }
                        if(cursor0.getInt(v28) == 0) {
                            v19 = v28;
                            v29 = v20;
                            z2 = false;
                        }
                        else {
                            v19 = v28;
                            v29 = v20;
                            z2 = true;
                        }
                        int v30 = cursor0.getInt(v29);
                        v20 = v29;
                        if(cursor0.isNull(v21)) {
                            v31 = v22;
                            integer0 = null;
                        }
                        else {
                            integer0 = cursor0.getInt(v21);
                            v31 = v22;
                        }
                        if(cursor0.getInt(v31) == 0) {
                            v22 = v31;
                            z3 = false;
                        }
                        else {
                            v22 = v31;
                            z3 = true;
                        }
                        ((ArrayList)list0).add(new SignatureEntity(v23, s, v24, s1, f, f1, f2, f3, s2, f4, f5, v25, f6, v26, f7, s3, s4, z, z1, z2, v30, integer0, z3));
                    }
                }
                catch(Throwable throwable0) {
                    TWR.safeClose$NT(cursor0, throwable0);
                    throw throwable0;
                }
                cursor0.close();
                return list0;
            }

            @Override
            public void finalize() {
                this.val$_statement.release();
            }
        };
        return i.createFlow(this.__db, false, new String[]{"signature"}, signatureDao_Impl$40);
    }

    public static List getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDao
    public long insert(SignatureEntity signatureEntity0) {
        long v;
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            v = this.__insertionAdapterOfSignatureEntity.insertAndReturnId(signatureEntity0);
            this.__db.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            this.__db.endTransaction();
            throw throwable0;
        }
        this.__db.endTransaction();
        return v;
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDao
    public int insertOrUpdate(SignatureEntity signatureEntity0) {
        int v;
        this.__db.beginTransaction();
        try {
            v = DefaultImpls.insertOrUpdate(this, signatureEntity0);
            this.__db.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            this.__db.endTransaction();
            throw throwable0;
        }
        this.__db.endTransaction();
        return v;
    }
}

