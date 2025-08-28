package net.daum.android.cafe.activity.write.memo;

import Ab.o;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.WriteType;

public final class g implements DialogInterface.OnClickListener {
    public final int b;
    public final WriteFragment c;

    public g(WriteFragment writeFragment0, int v) {
        this.b = v;
        this.c = writeFragment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        WriteFragment writeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                writeFragment0.saveTempWriteArticle(true);
                return;
            }
            case 1: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                o o0 = writeFragment0.z;
                if(o0 != null) {
                    o0.writeArticle(writeFragment0.t);
                }
                return;
            }
            case 2: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                O o1 = writeFragment0.getActivity();
                if(o1 != null) {
                    WriteType writeType0 = writeFragment0.q;
                    if(writeType0 == null) {
                        A.throwUninitializedPropertyAccessException("writeType");
                        writeType0 = null;
                    }
                    if(writeType0 == WriteType.Modify) {
                        ((WriteMemoActivity)o1).finishAndReloadView();
                        return;
                    }
                    o1.finish();
                }
                return;
            }
            default: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                writeFragment0.requestArticleTemplateBoard(writeFragment0.C);
            }
        }
    }
}

