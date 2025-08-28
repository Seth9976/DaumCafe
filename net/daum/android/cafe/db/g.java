package net.daum.android.cafe.db;

import android.database.sqlite.SQLiteDatabase;
import bc.a;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import jeb.synthetic.TWR;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.write.TempWriteArticle.ArticleAttach;
import net.daum.android.cafe.model.write.TempWriteArticle;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import yb.b;

public final class g {
    public f a;
    public SQLiteDatabase b;

    public g() {
        super();
        this.a = null;
        this.b = null;
    }

    public void RemoveTempWriteArticle(int v) {
        try {
            this.open();
            m.delete(this.getDatabase(), v);
        }
        catch(Exception throwable0) {
            TWR.safeClose$NT(this, throwable0);
            throw throwable0;
        }
        catch(Throwable unused_ex) {
        }
        this.close();
    }

    public void close() {
        f f0 = this.a;
        if(f0 != null) {
            f0.close();
            this.a = null;
        }
    }

    public SQLiteDatabase getDatabase() {
        if(this.b == null) {
            this.open();
        }
        return this.b;
    }

    public static g getInstance() {
        return new g();
    }

    public ArrayList getSavedTempWriteArticleList(boolean z) {
        ArrayList arrayList0;
        try {
            try {
                this.open();
                arrayList0 = m.getTmpWriteList(this.getDatabase(), LoginFacade.INSTANCE.getUserId(), z);
            }
            catch(Exception exception0) {
                throw exception0;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(this, throwable0);
            throw throwable0;
        }
        this.close();
        return arrayList0;
    }

    public WriteArticleEntity getTempWriteArticles(int v) {
        TempWriteArticle tempWriteArticle0;
        WriteArticleEntity writeArticleEntity0 = null;
        if(v > -1) {
            try {
                try {
                    this.open();
                    tempWriteArticle0 = m.getTmpWrite(this.getDatabase(), v);
                    goto label_13;
                }
                catch(Exception exception0) {
                }
                a.e(exception0);
            }
            catch(Throwable throwable0) {
                goto label_11;
            }
            this.close();
            tempWriteArticle0 = null;
            goto label_14;
        label_11:
            TWR.safeClose$NT(this, throwable0);
            throw throwable0;
        label_13:
            this.close();
        label_14:
            if(tempWriteArticle0 != null) {
                writeArticleEntity0 = new WriteArticleEntity(tempWriteArticle0);
                ArrayList arrayList0 = new ArrayList();
                boolean z = false;
                for(Object object0: tempWriteArticle0.getAttachs()) {
                    ArticleAttach tempWriteArticle$ArticleAttach0 = (ArticleAttach)object0;
                    WriteContentType writeContentType0 = WriteContentType.convertTempWriteAttachTypeToWriteContentType(tempWriteArticle$ArticleAttach0.getType());
                    try {
                        arrayList0.add(WritableDataInfo.createWritableData(b.createWritableData(tempWriteArticle$ArticleAttach0.getPlainAttachInfo(), writeContentType0)));
                    }
                    catch(JsonSyntaxException unused_ex) {
                        z = true;
                    }
                }
                if(!z && tempWriteArticle0.getAttachs().isEmpty()) {
                    z = true;
                }
                if(z) {
                    arrayList0.add(0, WritableDataInfo.createWritableData(new WritableContent(tempWriteArticle0.getContent())));
                }
                writeArticleEntity0.setWritableDataInfoList(arrayList0);
            }
            return writeArticleEntity0;
        }
        return null;
    }

    public int getTempWriteCount(boolean z) {
        int v;
        try {
            try {
                this.open();
                v = m.getTmpWriteSize(this.getDatabase(), LoginFacade.INSTANCE.getUserId(), z);
                goto label_10;
            }
            catch(Exception exception0) {
            }
            exception0.printStackTrace();
        }
        catch(Throwable throwable0) {
            goto label_8;
        }
        this.close();
        return 0;
    label_8:
        TWR.safeClose$NT(this, throwable0);
        throw throwable0;
    label_10:
        this.close();
        return v;
    }

    public g open() {
        if(this.a == null) {
            f f0 = new f(MainApplication.getInstance(), "daumcafe", null, 317);  // 初始化器: Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V
            this.a = f0;
            this.b = f0.getWritableDatabase();
        }
        return this;
    }

    public TempWriteArticle saveTempWriteArticle(TempWriteArticle tempWriteArticle0) {
        int v;
        try {
            try {
                this.open();
                v = m.insert(this.getDatabase(), tempWriteArticle0, LoginFacade.INSTANCE.getUserId());
            }
            catch(Exception exception0) {
                throw exception0;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(this, throwable0);
            throw throwable0;
        }
        this.close();
        if(v <= -1) {
            throw new RuntimeException();
        }
        tempWriteArticle0.set_id(v);
        return tempWriteArticle0;
    }
}

