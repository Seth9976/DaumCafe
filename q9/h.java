package Q9;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.os.Binder;
import android.util.Log;
import android.widget.ImageView;
import com.kakao.adfit.d.g.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterView;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator;

public final class h implements Runnable {
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public h(Object object0, Object object1, boolean z, int v) {
        this.b = v;
        this.d = object0;
        this.e = object1;
        this.c = z;
        super();
    }

    public h(Object object0, boolean z, Object object1, int v) {
        this.b = v;
        this.d = object0;
        this.c = z;
        this.e = object1;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                ImageView imageView0 = ((k)this.d).b.ivAttachImageGif;
                A.checkNotNullExpressionValue(imageView0, "ivAttachImageGif");
                k.a(imageView0, this.c && ((Comment)this.e).hasGifImage());
                return;
            }
            case 1: {
                com.kakao.adfit.d.h.a(((com.kakao.adfit.d.h)this.d), ((a)this.e), this.c);
                return;
            }
            case 2: {
                Context context0 = (Context)this.d;
                N4.k k0 = (N4.k)this.e;
                try {
                    if(Binder.getCallingUid() == context0.getApplicationInfo().uid) {
                        Context context1 = context0.getApplicationContext();
                        if(context1 == null) {
                            context1 = context0;
                        }
                        SharedPreferences.Editor sharedPreferences$Editor0 = context1.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                        sharedPreferences$Editor0.putBoolean("proxy_notification_initialized", true);
                        sharedPreferences$Editor0.apply();
                        NotificationManager notificationManager0 = (NotificationManager)context0.getSystemService(NotificationManager.class);
                        if(this.c) {
                            com.kakao.adfit.n.A.m(notificationManager0);
                        }
                        else if("com.google.android.gms".equals(notificationManager0.getNotificationDelegate())) {
                            com.kakao.adfit.n.A.B(notificationManager0);
                        }
                    }
                    else {
                        Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context0.getPackageName());
                    }
                }
                catch(Throwable throwable0) {
                    k0.trySetResult(null);
                    throw throwable0;
                }
                k0.trySetResult(null);
                return;
            }
            default: {
                ((OtableCommentWriterViewDelegator)this.d).e.setOriginComment(((OtablePostComment)this.e));
                OtableCommentWriterView otableCommentWriterView0 = ((OtableCommentWriterViewDelegator)this.d).e;
                if(this.c) {
                    otableCommentWriterView0.showKeyboard(true);
                    return;
                }
                otableCommentWriterView0.requestEditTextFocus();
            }
        }
    }
}

