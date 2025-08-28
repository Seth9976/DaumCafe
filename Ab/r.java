package Ab;

import L5.e;
import L5.v;
import W1.k;
import W1.l;
import com.google.firebase.installations.a;
import com.kakao.kphotopicker.PickerViewModel;
import f6.f;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import jeb.synthetic.TWR;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.photo.CropPhotoActivity;
import net.daum.android.cafe.activity.photo.h;
import net.daum.android.cafe.activity.write.memo.TempWriteListActivity;
import net.daum.android.cafe.db.g;
import net.daum.android.cafe.db.i;
import net.daum.android.cafe.model.legacy.SavedBoard;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.widget.commentwriter.CommentWriterView;

public final class r implements Callable {
    public final int b;
    public final Object c;

    public r(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final Object call() {
        Map map0;
        String s;
        boolean z = false;
        switch(this.b) {
            case 0: {
                ((u)this.c).a.RemoveTempWriteArticle(0);
                return true;
            }
            case 1: {
                V.deleteTempFiles(((CommentWriterView)this.c).b);
                return true;
            }
            case 2: {
                v v0 = (v)this.c;
                AtomicMarkableReference atomicMarkableReference0 = v0.g;
                __monitor_enter(atomicMarkableReference0);
                try {
                    if(v0.g.isMarked()) {
                        s = v0.getUserId();
                        v0.g.set(s, false);
                        z = true;
                    }
                    else {
                        s = null;
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(atomicMarkableReference0);
                    throw throwable0;
                }
                __monitor_exit(atomicMarkableReference0);
                if(z) {
                    v0.a.writeUserData(v0.c, s);
                }
                return null;
            }
            case 3: {
                L5.u u0 = (L5.u)this.c;
                u0.b.set(null);
                __monitor_enter(u0);
                try {
                    if(u0.a.isMarked()) {
                        map0 = ((e)u0.a.getReference()).getKeys();
                        e e0 = (e)u0.a.getReference();
                        u0.a.set(e0, false);
                    }
                    else {
                        map0 = null;
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(u0);
                    throw throwable1;
                }
                __monitor_exit(u0);
                if(map0 != null) {
                    u0.d.a.writeKeyData(u0.d.c, map0, u0.c);
                }
                return null;
            }
            case 4: {
                A.checkNotNullParameter(((k)this.c), "this$0");
                return l.access$nextId(((k)this.c).a, "next_alarm_manager_id");
            }
            case 5: {
                return PickerViewModel.loadFolders$lambda$0(((PickerViewModel)this.c));
            }
            case 6: {
                a a0 = (a)this.c;
                __monitor_enter(a0);
                a0.j = null;
                __monitor_exit(a0);
                f f0 = a0.c();
                if(f0.isRegistered()) {
                    String s1 = a0.a.getOptions().getApiKey();
                    String s2 = f0.getFirebaseInstallationId();
                    String s3 = a0.a.getOptions().getProjectId();
                    String s4 = f0.getRefreshToken();
                    a0.b.deleteFirebaseInstallation(s1, s2, s3, s4);
                }
                a0.d(f0.withNoGeneratedFid());
                return null;
            }
            case 7: {
                ((CropPhotoActivity)this.c).getClass();
                return new h().crop(((CropPhotoActivity)this.c).t.getImageEditInfo());
            }
            case 8: {
                return ((net.daum.android.cafe.activity.setting.history.article.k)this.c).e.getArticleList();
            }
            case 9: {
                return g.getInstance().getSavedTempWriteArticleList(((TempWriteListActivity)this.c).v);
            }
            case 10: {
                SavedBoard savedBoard0 = (SavedBoard)this.c;
                g g0 = g.getInstance();
                try {
                    g0.open();
                    z = i.addRecentBoard(g0.getDatabase(), savedBoard0);
                }
                catch(Exception throwable2) {
                    TWR.safeClose$NT(g0, throwable2);
                    throw throwable2;
                }
                catch(Throwable unused_ex) {
                }
                g0.close();
                return Boolean.valueOf(z);
            }
            default: {
                return com.kakao.adfit.f.a.a(((com.kakao.adfit.f.a)this.c));
            }
        }
    }
}

