package com.kakao.emoticon.controller;

import G6.c;
import J6.g;
import S6.h;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.kakao.digitalitem.image.lib.b;
import com.kakao.emoticon.cache.module.MemoryLruCache;
import com.kakao.emoticon.model.DrawType;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.ui.widget.EmoticonView;
import com.kakao.emoticon.ui.widget.s;
import com.kakao.emoticon.util.DigitalItemSoundPlay;
import java.io.File;
import java.util.WeakHashMap;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public final class e {
    public static final e INSTANCE;
    public static final g a;
    public static final WeakHashMap b;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.a = new g();
        e.b = new WeakHashMap();
    }

    public static Object a(ImageView imageView0, int v, SuspendLambda suspendLambda0) {
        if(imageView0 != null && v != -1) {
            Object object0 = j.withContext(j0.getMain(), new EmoticonResourceLoader.drawImageRes.2(imageView0, v, null), suspendLambda0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public static final g access$getDiskCacheFactory$p(e e0) {
        return e.a;
    }

    public static final boolean access$isSameKeySet(e e0, Object object0, String s) {
        e0.getClass();
        return A.areEqual(((String)e.b.get(object0)), s);
    }

    public static final void access$setupSoundView(e e0, File file0, b b0) {
        e0.getClass();
        if(file0 == null || !file0.exists()) {
            b0.setPlayMethod(null);
            b0.setSoundPath(null);
        }
        else {
            b0.setPlayMethod(DigitalItemSoundPlay.INSTANCE);
            b0.setSoundPath(file0.getPath());
        }
        if(b0 instanceof EmoticonView && ((EmoticonView)b0).isAutoSoundPlay()) {
            b0.playSoundIfSoundEmoticon();
            return;
        }
        if(b0 instanceof s && ((s)b0).isAutoSoundPlay()) {
            b0.playSoundIfSoundEmoticon();
        }
    }

    public static void b(ImageView imageView0, T6.b b0, h h0) {
        String s = b0.getKey();
        e.b.put(imageView0, s);
        EmoticonResourceLoader.executeLoadResource.1 emoticonResourceLoader$executeLoadResource$10 = new EmoticonResourceLoader.executeLoadResource.1(imageView0, b0, null);
        EmoticonResourceLoader.executeLoadResource.2 emoticonResourceLoader$executeLoadResource$20 = new EmoticonResourceLoader.executeLoadResource.2(imageView0, b0, h0, null);
        EmoticonResourceLoader.executeLoadResource.3 emoticonResourceLoader$executeLoadResource$30 = new EmoticonResourceLoader.executeLoadResource.3(imageView0, b0, h0, null);
        EmoticonLoadLauncher.launch$default(EmoticonLoadLauncher.INSTANCE, emoticonResourceLoader$executeLoadResource$10, emoticonResourceLoader$executeLoadResource$20, emoticonResourceLoader$executeLoadResource$30, null, 8, null);
    }

    public static Object c(L6.a a0, String s, ContinuationImpl continuationImpl0) {
        byte[] arr_b = MemoryLruCache.INSTANCE.getFromMemCache(a0);
        return arr_b != null ? com.kakao.emoticon.util.h.decodeByteArray(arr_b, arr_b.length) : j.withContext(j0.getIO(), new EmoticonResourceLoader.getBitmapFromCache.3(s, a0, null), continuationImpl0);
    }

    public final Object d(String s, ContinuationImpl continuationImpl0) {
        e e0;
        Object object2;
        Ref.ObjectRef ref$ObjectRef0;
        EmoticonResourceLoader.getBitmapFromExternalUrl.1 emoticonResourceLoader$getBitmapFromExternalUrl$10;
        if(continuationImpl0 instanceof EmoticonResourceLoader.getBitmapFromExternalUrl.1) {
            emoticonResourceLoader$getBitmapFromExternalUrl$10 = (EmoticonResourceLoader.getBitmapFromExternalUrl.1)continuationImpl0;
            int v = emoticonResourceLoader$getBitmapFromExternalUrl$10.label;
            if((v & 0x80000000) == 0) {
                emoticonResourceLoader$getBitmapFromExternalUrl$10 = new EmoticonResourceLoader.getBitmapFromExternalUrl.1(this, continuationImpl0);
            }
            else {
                emoticonResourceLoader$getBitmapFromExternalUrl$10.label = v ^ 0x80000000;
            }
        }
        else {
            emoticonResourceLoader$getBitmapFromExternalUrl$10 = new EmoticonResourceLoader.getBitmapFromExternalUrl.1(this, continuationImpl0);
        }
        Object object0 = emoticonResourceLoader$getBitmapFromExternalUrl$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(emoticonResourceLoader$getBitmapFromExternalUrl$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                ref$ObjectRef0 = new Ref.ObjectRef();
                L6.a a0 = new L6.a(s, 0);
                ref$ObjectRef0.element = a0;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.L$0 = this;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.L$1 = s;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.L$2 = ref$ObjectRef0;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.label = 1;
                object2 = e.c(a0, "external", emoticonResourceLoader$getBitmapFromExternalUrl$10);
                if(object2 == object1) {
                    return object1;
                }
                e0 = this;
                goto label_33;
            }
            case 1: {
                Ref.ObjectRef ref$ObjectRef1 = (Ref.ObjectRef)emoticonResourceLoader$getBitmapFromExternalUrl$10.L$2;
                String s1 = (String)emoticonResourceLoader$getBitmapFromExternalUrl$10.L$1;
                e0 = (e)emoticonResourceLoader$getBitmapFromExternalUrl$10.L$0;
                r.throwOnFailure(object0);
                ref$ObjectRef0 = ref$ObjectRef1;
                s = s1;
                object2 = object0;
            label_33:
                if(((Bitmap)object2) != null) {
                    return (Bitmap)object2;
                }
                EmoticonResourceLoader.getBitmapFromExternalUrl.3 emoticonResourceLoader$getBitmapFromExternalUrl$30 = new EmoticonResourceLoader.getBitmapFromExternalUrl.3(s, ref$ObjectRef0, null);
                emoticonResourceLoader$getBitmapFromExternalUrl$10.L$0 = e0;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.L$1 = s;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.L$2 = ref$ObjectRef0;
                emoticonResourceLoader$getBitmapFromExternalUrl$10.label = 2;
                object0 = j.withContext(j0.getIO(), emoticonResourceLoader$getBitmapFromExternalUrl$30, emoticonResourceLoader$getBitmapFromExternalUrl$10);
                if(object0 == object1) {
                    return object1;
                }
                A.checkNotNullExpressionValue(object0, "withContext(Dispatchers.…es, bytes.size)\n        }");
                return object0;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Ref.ObjectRef ref$ObjectRef2 = (Ref.ObjectRef)emoticonResourceLoader$getBitmapFromExternalUrl$10.L$2;
        String s2 = (String)emoticonResourceLoader$getBitmapFromExternalUrl$10.L$1;
        e e1 = (e)emoticonResourceLoader$getBitmapFromExternalUrl$10.L$0;
        r.throwOnFailure(object0);
        A.checkNotNullExpressionValue(object0, "withContext(Dispatchers.…es, bytes.size)\n        }");
        return object0;
    }

    public final void downloadEmoticon(EmoticonViewParam emoticonViewParam0, h h0) {
        A.checkNotNullParameter(emoticonViewParam0, "viewParam");
        EmoticonResourceLoader.executeDownloadEmoticon.1 emoticonResourceLoader$executeDownloadEmoticon$10 = new EmoticonResourceLoader.executeDownloadEmoticon.1(new T6.b(emoticonViewParam0, DrawType.EMOTICON), null);
        EmoticonResourceLoader.executeDownloadEmoticon.2 emoticonResourceLoader$executeDownloadEmoticon$20 = new EmoticonResourceLoader.executeDownloadEmoticon.2(h0, null);
        EmoticonResourceLoader.executeDownloadEmoticon.3 emoticonResourceLoader$executeDownloadEmoticon$30 = new EmoticonResourceLoader.executeDownloadEmoticon.3(h0, null);
        EmoticonLoadLauncher.launch$default(EmoticonLoadLauncher.INSTANCE, emoticonResourceLoader$executeDownloadEmoticon$10, emoticonResourceLoader$executeDownloadEmoticon$20, emoticonResourceLoader$executeDownloadEmoticon$30, null, 8, null);
    }

    public final Object e(String s, L6.a a0, String s1, ContinuationImpl continuationImpl0) {
        e e1;
        EmoticonResourceLoader.getRemoteBitmap.1 emoticonResourceLoader$getRemoteBitmap$10;
        if(continuationImpl0 instanceof EmoticonResourceLoader.getRemoteBitmap.1) {
            emoticonResourceLoader$getRemoteBitmap$10 = (EmoticonResourceLoader.getRemoteBitmap.1)continuationImpl0;
            int v = emoticonResourceLoader$getRemoteBitmap$10.label;
            if((v & 0x80000000) == 0) {
                emoticonResourceLoader$getRemoteBitmap$10 = new EmoticonResourceLoader.getRemoteBitmap.1(this, continuationImpl0);
            }
            else {
                emoticonResourceLoader$getRemoteBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            emoticonResourceLoader$getRemoteBitmap$10 = new EmoticonResourceLoader.getRemoteBitmap.1(this, continuationImpl0);
        }
        Object object0 = emoticonResourceLoader$getRemoteBitmap$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(emoticonResourceLoader$getRemoteBitmap$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                emoticonResourceLoader$getRemoteBitmap$10.L$0 = this;
                emoticonResourceLoader$getRemoteBitmap$10.L$1 = s;
                emoticonResourceLoader$getRemoteBitmap$10.L$2 = a0;
                emoticonResourceLoader$getRemoteBitmap$10.L$3 = s1;
                emoticonResourceLoader$getRemoteBitmap$10.label = 1;
                object0 = e.c(a0, s1, emoticonResourceLoader$getRemoteBitmap$10);
                if(object0 == object1) {
                    return object1;
                }
                e1 = this;
                break;
            }
            case 1: {
                s1 = (String)emoticonResourceLoader$getRemoteBitmap$10.L$3;
                a0 = (c)emoticonResourceLoader$getRemoteBitmap$10.L$2;
                s = (String)emoticonResourceLoader$getRemoteBitmap$10.L$1;
                e1 = (e)emoticonResourceLoader$getRemoteBitmap$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                String s2 = (String)emoticonResourceLoader$getRemoteBitmap$10.L$3;
                c c0 = (c)emoticonResourceLoader$getRemoteBitmap$10.L$2;
                String s3 = (String)emoticonResourceLoader$getRemoteBitmap$10.L$1;
                e e0 = (e)emoticonResourceLoader$getRemoteBitmap$10.L$0;
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((Bitmap)object0) != null) {
            return (Bitmap)object0;
        }
        EmoticonResourceLoader.getRemoteBitmap.3 emoticonResourceLoader$getRemoteBitmap$30 = new EmoticonResourceLoader.getRemoteBitmap.3(s, s1, a0, null);
        emoticonResourceLoader$getRemoteBitmap$10.L$0 = e1;
        emoticonResourceLoader$getRemoteBitmap$10.L$1 = s;
        emoticonResourceLoader$getRemoteBitmap$10.L$2 = a0;
        emoticonResourceLoader$getRemoteBitmap$10.L$3 = s1;
        emoticonResourceLoader$getRemoteBitmap$10.label = 2;
        object0 = j.withContext(j0.getIO(), emoticonResourceLoader$getRemoteBitmap$30, emoticonResourceLoader$getRemoteBitmap$10);
        return object0 == object1 ? object1 : object0;
    }

    public final boolean isCachedItem(c c0, String s) {
        A.checkNotNullParameter(c0, "key");
        A.checkNotNullParameter(s, "dirKey");
        J6.c c1 = e.a.build(s);
        return (c1 == null ? null : ((J6.e)c1).get(c0)) != null;
    }

    public final void loadEmoticon(b b0, EmoticonViewParam emoticonViewParam0, h h0) {
        A.checkNotNullParameter(b0, "view");
        A.checkNotNullParameter(emoticonViewParam0, "viewParam");
        T6.b b1 = new T6.b(emoticonViewParam0, DrawType.EMOTICON);
        String s = b1.getKey();
        e.b.put(b0, s);
        EmoticonResourceLoader.executeLoadEmoticon.1 emoticonResourceLoader$executeLoadEmoticon$10 = new EmoticonResourceLoader.executeLoadEmoticon.1(b1, null);
        EmoticonResourceLoader.executeLoadEmoticon.2 emoticonResourceLoader$executeLoadEmoticon$20 = new EmoticonResourceLoader.executeLoadEmoticon.2(b0, b1, h0, null);
        EmoticonResourceLoader.executeLoadEmoticon.3 emoticonResourceLoader$executeLoadEmoticon$30 = new EmoticonResourceLoader.executeLoadEmoticon.3(b0, h0, null);
        EmoticonLoadLauncher.launch$default(EmoticonLoadLauncher.INSTANCE, emoticonResourceLoader$executeLoadEmoticon$10, emoticonResourceLoader$executeLoadEmoticon$20, emoticonResourceLoader$executeLoadEmoticon$30, null, 8, null);
    }

    public static void loadEmoticon$default(e e0, b b0, EmoticonViewParam emoticonViewParam0, h h0, int v, Object object0) {
        if((v & 4) != 0) {
            h0 = null;
        }
        e0.loadEmoticon(b0, emoticonViewParam0, h0);
    }

    public final void loadOffIcon(ImageView imageView0, Emoticon emoticon0) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(emoticon0, "emoticon");
        e.b(imageView0, new T6.b(emoticon0, DrawType.ICON_OFF), null);
    }

    public final void loadOnIcon(ImageView imageView0, Emoticon emoticon0) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(emoticon0, "emoticon");
        e.b(imageView0, new T6.b(emoticon0, DrawType.ICON_ON), null);
    }

    public final void loadThumbnail(ImageView imageView0, EmoticonViewParam emoticonViewParam0, h h0) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(emoticonViewParam0, "viewParam");
        e.b(imageView0, new T6.b(emoticonViewParam0, DrawType.THUMB), h0);
    }

    public static void loadThumbnail$default(e e0, ImageView imageView0, EmoticonViewParam emoticonViewParam0, h h0, int v, Object object0) {
        if((v & 4) != 0) {
            h0 = null;
        }
        e0.loadThumbnail(imageView0, emoticonViewParam0, h0);
    }

    public final void loadTitle(ImageView imageView0, Emoticon emoticon0) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(emoticon0, "emoticon");
        e.b(imageView0, new T6.b(emoticon0, DrawType.TITLE), null);
    }

    public final void loadUrl(ImageView imageView0, String s, h h0) {
        A.checkNotNullParameter(imageView0, "view");
        A.checkNotNullParameter(s, "url");
        if(TextUtils.isEmpty(s)) {
            if(h0 != null) {
                h0.onLoadFailed();
            }
            return;
        }
        e.b.put(imageView0, s);
        EmoticonResourceLoader.executeLoadUrl.1 emoticonResourceLoader$executeLoadUrl$10 = new EmoticonResourceLoader.executeLoadUrl.1(s, null);
        EmoticonResourceLoader.executeLoadUrl.2 emoticonResourceLoader$executeLoadUrl$20 = new EmoticonResourceLoader.executeLoadUrl.2(imageView0, s, h0, null);
        EmoticonResourceLoader.executeLoadUrl.3 emoticonResourceLoader$executeLoadUrl$30 = new EmoticonResourceLoader.executeLoadUrl.3(imageView0, h0, null);
        EmoticonLoadLauncher.launch$default(EmoticonLoadLauncher.INSTANCE, emoticonResourceLoader$executeLoadUrl$10, emoticonResourceLoader$executeLoadUrl$20, emoticonResourceLoader$executeLoadUrl$30, null, 8, null);
    }

    public static void loadUrl$default(e e0, ImageView imageView0, String s, h h0, int v, Object object0) {
        if((v & 4) != 0) {
            h0 = null;
        }
        e0.loadUrl(imageView0, s, h0);
    }
}

