package com.kakao.kandinsky.launcher;

import Z7.B;
import android.content.ContentResolver;
import android.content.Context;
import androidx.activity.result.f;
import com.kakao.kandinsky.bitmap.repository.BitmapRepository;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapUseCase;
import com.kakao.kandinsky.core.filter.repository.FilterRepository;
import com.kakao.kandinsky.core.filter.usecase.GetFilteredBitmapUseCase;
import com.kakao.kandinsky.delegate.BitmapLoader;
import com.kakao.kandinsky.delegate.ImageLibrary;
import com.kakao.kandinsky.history.KPhotoKey;
import g7.g;
import g7.h;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import t7.n;
import u7.b;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\u000B\u0010\fJ\u008F\u0001\u0010 \u001A\u00020\n2\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r2\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0013\u001A\u00020\u00122\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\u00142\u000E\b\u0002\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u0019\u001A\u00020\u00152\b\b\u0002\u0010\u001A\u001A\u00020\u00102\u0014\b\u0002\u0010\u001C\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u001B2\u000E\b\u0002\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u001D0\u00142\b\b\u0002\u0010\u001F\u001A\u00020\u0015¢\u0006\u0004\b \u0010!J\u0018\u0010$\u001A\u00020\"2\u0006\u0010#\u001A\u00020\"H\u0086@¢\u0006\u0004\b$\u0010%J\u0018\u0010$\u001A\u00020&2\u0006\u0010#\u001A\u00020&H\u0086@¢\u0006\u0004\b$\u0010\'R$\u0010\t\u001A\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000E¢\u0006\u0012\n\u0004\b\t\u0010(\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000E¢\u0006\u0012\n\u0004\b\u0007\u0010-\u001A\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00103\u001A\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/kakao/kandinsky/launcher/Kandinsky;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/kandinsky/delegate/ImageLibrary;", "imageLibrary", "Lcom/kakao/kandinsky/delegate/BitmapLoader;", "bitmapLoader", "Lkotlin/L;", "initialize", "(Landroid/content/Context;Lcom/kakao/kandinsky/delegate/ImageLibrary;Lcom/kakao/kandinsky/delegate/BitmapLoader;)V", "Landroidx/activity/result/f;", "Lcom/kakao/kandinsky/launcher/KandinskyInput;", "launcher", "", "isAllowGenerateBitmap", "", "index", "", "", "uris", "Lcom/kakao/kandinsky/history/KPhotoKey;", "editingData", "defaultSignature", "allowSystemFont", "", "fontResources", "Lcom/kakao/kandinsky/launcher/KandinskyMenu;", "menu", "referrer", "open", "(Landroidx/activity/result/f;ZILjava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "output", "generateBitmap", "(Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "(Lcom/kakao/kandinsky/launcher/KandinskyOutput;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/delegate/BitmapLoader;", "getBitmapLoader$kandinsky_release", "()Lcom/kakao/kandinsky/delegate/BitmapLoader;", "setBitmapLoader$kandinsky_release", "(Lcom/kakao/kandinsky/delegate/BitmapLoader;)V", "Lcom/kakao/kandinsky/delegate/ImageLibrary;", "getImageLibrary$kandinsky_release", "()Lcom/kakao/kandinsky/delegate/ImageLibrary;", "setImageLibrary$kandinsky_release", "(Lcom/kakao/kandinsky/delegate/ImageLibrary;)V", "Lu7/b;", "saveImageUseCase", "Lu7/b;", "kandinsky_release"}, k = 1, mv = {1, 9, 0})
public final class Kandinsky {
    public static final int $stable;
    public static final Kandinsky INSTANCE;
    private static BitmapLoader bitmapLoader;
    private static ImageLibrary imageLibrary;
    private static b saveImageUseCase;

    static {
        Kandinsky.INSTANCE = new Kandinsky();
        Kandinsky.$stable = 8;
    }

    private Kandinsky() {
        super();
    }

    public final Object generateBitmap(KandinskyOutput kandinskyOutput0, d d0) {
        Map map2;
        Object object2;
        Map map1;
        Iterator iterator0;
        com.kakao.kandinsky.launcher.Kandinsky.generateBitmap.3 kandinsky$generateBitmap$30;
        if(d0 instanceof com.kakao.kandinsky.launcher.Kandinsky.generateBitmap.3) {
            kandinsky$generateBitmap$30 = (com.kakao.kandinsky.launcher.Kandinsky.generateBitmap.3)d0;
            int v = kandinsky$generateBitmap$30.label;
            if((v & 0x80000000) == 0) {
                kandinsky$generateBitmap$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        Kandinsky.this = kandinsky0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Kandinsky.this.generateBitmap(null, this);
                    }
                };
            }
            else {
                kandinsky$generateBitmap$30.label = v ^ 0x80000000;
            }
        }
        else {
            kandinsky$generateBitmap$30 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    Kandinsky.this = kandinsky0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Kandinsky.this.generateBitmap(null, this);
                }
            };
        }
        Object object0 = kandinsky$generateBitmap$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(kandinsky$generateBitmap$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                Map map0 = kandinskyOutput0.getOutput();
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(F0.mapCapacity(map0.size()));
                iterator0 = map0.entrySet().iterator();
                map1 = linkedHashMap0;
                goto label_28;
            }
            case 1: {
                object2 = kandinsky$generateBitmap$30.L$3;
                map1 = (Map)kandinsky$generateBitmap$30.L$2;
                iterator0 = (Iterator)kandinsky$generateBitmap$30.L$1;
                map2 = (Map)kandinsky$generateBitmap$30.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            Object object3 = object2;
            KandinskyOutputItem kandinskyOutputItem0 = (KandinskyOutputItem)object0;
            while(true) {
                map1.put(object3, kandinskyOutputItem0);
                map1 = map2;
            label_28:
                if(!iterator0.hasNext()) {
                    break alab1;
                }
                Object object4 = iterator0.next();
                object3 = ((Map.Entry)object4).getKey();
                KandinskyOutputItem kandinskyOutputItem1 = (KandinskyOutputItem)((Map.Entry)object4).getValue();
                if(kandinskyOutputItem1 != null) {
                    kandinsky$generateBitmap$30.L$0 = map1;
                    kandinsky$generateBitmap$30.L$1 = iterator0;
                    kandinsky$generateBitmap$30.L$2 = map1;
                    kandinsky$generateBitmap$30.L$3 = object3;
                    kandinsky$generateBitmap$30.label = 1;
                    Object object5 = Kandinsky.INSTANCE.generateBitmap(kandinskyOutputItem1, kandinsky$generateBitmap$30);
                    if(object5 == object1) {
                        return object1;
                    }
                    map2 = map1;
                    object0 = object5;
                    object2 = object3;
                    break;
                }
                kandinskyOutputItem0 = null;
                map2 = map1;
            }
        }
        return new KandinskyOutput(map1);
    }

    public final Object generateBitmap(KandinskyOutputItem kandinskyOutputItem0, d d0) {
        KandinskyOutputItem kandinskyOutputItem1;
        String s;
        com.kakao.kandinsky.launcher.Kandinsky.generateBitmap.1 kandinsky$generateBitmap$10;
        if(d0 instanceof com.kakao.kandinsky.launcher.Kandinsky.generateBitmap.1) {
            kandinsky$generateBitmap$10 = (com.kakao.kandinsky.launcher.Kandinsky.generateBitmap.1)d0;
            int v = kandinsky$generateBitmap$10.label;
            if((v & 0x80000000) == 0) {
                kandinsky$generateBitmap$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        Kandinsky.this = kandinsky0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Kandinsky.this.generateBitmap(null, this);
                    }
                };
            }
            else {
                kandinsky$generateBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            kandinsky$generateBitmap$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    Kandinsky.this = kandinsky0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Kandinsky.this.generateBitmap(null, this);
                }
            };
        }
        Object object0 = kandinsky$generateBitmap$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(kandinsky$generateBitmap$10.label) {
            case 0: {
                s = null;
                r.throwOnFailure(object0);
                try {
                    if(kandinskyOutputItem0.getKey() != null) {
                        b b0 = Kandinsky.saveImageUseCase;
                        if(b0 != null) {
                            kandinsky$generateBitmap$10.L$0 = kandinskyOutputItem0;
                            kandinsky$generateBitmap$10.L$1 = kandinskyOutputItem0;
                            kandinsky$generateBitmap$10.label = 1;
                            Object object2 = b0.a(kandinskyOutputItem0.getKey(), kandinsky$generateBitmap$10);
                            if(object2 == object1) {
                                return object1;
                            }
                            s = (String)object2;
                        }
                    }
                    kandinskyOutputItem1 = kandinskyOutputItem0;
                    return KandinskyOutputItem.copy$default(kandinskyOutputItem1, null, s, null, 5, null);
                }
                catch(IllegalArgumentException unused_ex) {
                    break;
                }
            }
            case 1: {
                KandinskyOutputItem kandinskyOutputItem2 = (KandinskyOutputItem)kandinsky$generateBitmap$10.L$1;
                KandinskyOutputItem kandinskyOutputItem3 = (KandinskyOutputItem)kandinsky$generateBitmap$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    kandinskyOutputItem0 = kandinskyOutputItem3;
                }
                catch(IllegalArgumentException unused_ex) {
                    return KandinskyOutputItem.copy$default(kandinskyOutputItem3, null, null, O7.a.boxInt(500), 3, null);
                }
                try {
                    s = (String)object0;
                    kandinskyOutputItem1 = kandinskyOutputItem2;
                    return KandinskyOutputItem.copy$default(kandinskyOutputItem1, null, s, null, 5, null);
                }
                catch(IllegalArgumentException unused_ex) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return KandinskyOutputItem.copy$default(kandinskyOutputItem0, null, null, O7.a.boxInt(500), 3, null);
    }

    public final BitmapLoader getBitmapLoader$kandinsky_release() {
        return Kandinsky.bitmapLoader;
    }

    public final ImageLibrary getImageLibrary$kandinsky_release() {
        return Kandinsky.imageLibrary;
    }

    public final void initialize(Context context0, ImageLibrary imageLibrary0, BitmapLoader bitmapLoader0) {
        A.checkNotNullParameter(context0, "context");
        if(imageLibrary0 == null) {
            throw new Exception("not found ImageLibrary implementation");
        }
        if(bitmapLoader0 == null) {
            throw new Exception("not found BitmapLoader implementation");
        }
        Kandinsky.imageLibrary = imageLibrary0;
        Kandinsky.bitmapLoader = bitmapLoader0;
        g7.b b0 = (g7.b)dagger.internal.d.checkNotNull(new g7.b(context0));
        g7.a a0 = (g7.a)dagger.internal.d.checkNotNull(new g7.a(Kandinsky.bitmapLoader));
        h h0 = (h)dagger.internal.d.checkNotNull(new h(context0));
        dagger.internal.d.checkBuilderRequirement(b0, g7.b.class);
        dagger.internal.d.checkBuilderRequirement(a0, g7.a.class);
        dagger.internal.d.checkBuilderRequirement(h0, h.class);
        g g0 = new g(b0, a0, h0);
        Kandinsky.saveImageUseCase = new b(((Context)dagger.internal.d.checkNotNullFromProvides(b0.a)), ((ContentResolver)g0.a.get()), ((File)g0.b.get()), new u7.a(), new GetBitmapUseCase(new BitmapRepository(((Context)dagger.internal.d.checkNotNullFromProvides(b0.a)), ((ContentResolver)g0.a.get()), a0.a)), new GetFilteredBitmapUseCase(((FilterRepository)g0.c.get())), new n(((t7.b)g0.d.get())));
    }

    public static void initialize$default(Kandinsky kandinsky0, Context context0, ImageLibrary imageLibrary0, BitmapLoader bitmapLoader0, int v, Object object0) {
        if((v & 2) != 0) {
            imageLibrary0 = null;
        }
        if((v & 4) != 0) {
            bitmapLoader0 = null;
        }
        kandinsky0.initialize(context0, imageLibrary0, bitmapLoader0);
    }

    public final void open(f f0, boolean z, int v, List list0, List list1, String s, boolean z1, Map map0, List list2, String s1) {
        A.checkNotNullParameter(f0, "launcher");
        A.checkNotNullParameter(list0, "uris");
        A.checkNotNullParameter(list1, "editingData");
        A.checkNotNullParameter(s, "defaultSignature");
        A.checkNotNullParameter(map0, "fontResources");
        A.checkNotNullParameter(list2, "menu");
        A.checkNotNullParameter(s1, "referrer");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(list1, 10)), 16));
        for(Object object0: list1) {
            linkedHashMap0.put(((KPhotoKey)object0).getUri(), object0);
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(list0, 10)), 16));
        for(Object object1: list0) {
            linkedHashMap1.put(object1, ((KPhotoKey)linkedHashMap0.get(((String)object1))));
        }
        f0.launch(new KandinskyInput(z, v, linkedHashMap1, s, z1, map0, list2, s1));
    }

    public static void open$default(Kandinsky kandinsky0, f f0, boolean z, int v, List list0, List list1, String s, boolean z1, Map map0, List list2, String s1, int v1, Object object0) {
        kandinsky0.open(f0, ((v1 & 2) == 0 ? z : true), ((v1 & 4) == 0 ? v : 0), list0, ((v1 & 16) == 0 ? list1 : h0.emptyList()), s, ((v1 & 0x40) == 0 ? z1 : true), ((v1 & 0x80) == 0 ? map0 : G0.emptyMap()), ((v1 & 0x100) == 0 ? list2 : h0.emptyList()), ((v1 & 0x200) == 0 ? s1 : ""));
    }

    public final void setBitmapLoader$kandinsky_release(BitmapLoader bitmapLoader0) {
        Kandinsky.bitmapLoader = bitmapLoader0;
    }

    public final void setImageLibrary$kandinsky_release(ImageLibrary imageLibrary0) {
        Kandinsky.imageLibrary = imageLibrary0;
    }
}

