package androidx.work.impl;

import androidx.work.impl.model.p0;
import androidx.work.impl.model.w0;
import com.google.firebase.concurrent.g;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import net.daum.android.cafe.activity.photo.di.e;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.Z;
import net.daum.android.cafe.util.setting.SettingManager;
import vb.b;

public final class r implements Callable {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    public r(String s, b b0, e e0) {
        this.b = 2;
        super();
        this.e = s;
        this.c = b0;
        this.d = e0;
    }

    @Override
    public final Object call() {
        switch(this.b) {
            case 0: {
                List list0 = ((w0)((s)this.c).e.workTagDao()).getTagsForWorkSpecId(((String)this.e));
                ((ArrayList)this.d).addAll(list0);
                return ((p0)((s)this.c).e.workSpecDao()).getWorkSpec(((String)this.e));
            }
            case 1: {
                ((com.google.firebase.concurrent.e)this.c).getClass();
                Bd.e e1 = new Bd.e(22, ((Callable)this.d), ((g)this.e));
                return ((com.google.firebase.concurrent.e)this.c).b.submit(e1);
            }
            default: {
                b b0 = (b)this.c;
                e e0 = (e)this.d;
                Object object0 = (String)this.e;
                if(!Z.isGifOrWebpFile(((String)object0))) {
                    try {
                        e0.getClass();
                        return b0.getScaledBitmapPath(((String)object0), SettingManager.getWriteAttachImageSetting().getSize());
                    }
                    catch(FileNotFoundException fileNotFoundException0) {
                        AppStateSender.INSTANCE.sendGrantedPermissionsLog(((String)object0));
                        throw fileNotFoundException0;
                    }
                }
                return object0;
            }
        }
    }
}

