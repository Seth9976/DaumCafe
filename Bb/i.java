package Bb;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;

public final class i implements l {
    public final int b;
    public final j c;

    public i(j j0, int v) {
        this.b = v;
        this.c = j0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        boolean z = ((Boolean)object0).booleanValue();
        if(this.b != 0) {
            j j0 = this.c;
            WriteArticleSettingInfo writeArticleSettingInfo0 = j0.i;
            if(writeArticleSettingInfo0 == null) {
                A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
                writeArticleSettingInfo0 = null;
            }
            writeArticleSettingInfo0.setHiddenyn(z);
            if(z) {
                j0.b(false);
            }
            return L.INSTANCE;
        }
        WriteArticleSettingInfo writeArticleSettingInfo1 = this.c.i;
        if(writeArticleSettingInfo1 == null) {
            A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
            writeArticleSettingInfo1 = null;
        }
        writeArticleSettingInfo1.setMustreadnoti(z);
        return L.INSTANCE;
    }
}

