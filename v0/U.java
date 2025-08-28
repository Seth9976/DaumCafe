package V0;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.collection.h;
import androidx.core.util.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class u {
    public static final String EDITOR_INFO_METAVERSION_KEY = "android.support.text.emoji.emojiCompat_metadataVersion";
    public static final String EDITOR_INFO_REPLACE_ALL_KEY = "android.support.text.emoji.emojiCompat_replaceAll";
    public static final int EMOJI_FALLBACK = 2;
    public static final int EMOJI_SUPPORTED = 1;
    public static final int EMOJI_UNSUPPORTED = 0;
    public static final int LOAD_STATE_DEFAULT = 3;
    public static final int LOAD_STATE_FAILED = 2;
    public static final int LOAD_STATE_LOADING = 0;
    public static final int LOAD_STATE_SUCCEEDED = 1;
    public static final int LOAD_STRATEGY_DEFAULT = 0;
    public static final int LOAD_STRATEGY_MANUAL = 1;
    public static final int REPLACE_STRATEGY_ALL = 1;
    public static final int REPLACE_STRATEGY_DEFAULT = 0;
    public static final int REPLACE_STRATEGY_NON_EXISTENT = 2;
    public final ReentrantReadWriteLock a;
    public final h b;
    public volatile int c;
    public final Handler d;
    public final k e;
    public final r f;
    public final t g;
    public final boolean h;
    public final boolean i;
    public final int[] j;
    public final boolean k;
    public final int l;
    public final int m;
    public final o n;
    public static final Object o;
    public static final Object p;
    public static volatile u q;
    public static volatile boolean r;

    static {
        u.o = new Object();
        u.p = new Object();
    }

    public u(m m0) {
        super();
        ReentrantReadWriteLock reentrantReadWriteLock0 = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock0;
        this.c = 3;
        this.h = m0.c;
        this.i = m0.d;
        this.j = m0.e;
        this.k = m0.g;
        this.l = m0.h;
        r r0 = m0.a;
        this.f = r0;
        int v = m0.i;
        this.m = v;
        this.n = m0.j;
        this.d = new Handler(Looper.getMainLooper());
        h h0 = new h();
        this.b = h0;
        t t0 = m0.b;
        if(t0 == null) {
            t0 = new n();
        }
        this.g = t0;
        if(m0.f != null && !m0.f.isEmpty()) {
            h0.addAll(m0.f);
        }
        k k0 = new k(this);  // 初始化器: LV0/l;-><init>(LV0/u;)V
        this.e = k0;
        reentrantReadWriteLock0.writeLock().lock();
        if(v == 0) {
            this.c = 0;
        }
        reentrantReadWriteLock0.writeLock().unlock();
        if(this.getLoadState() == 0) {
            try {
                r0.load(new j(k0));
            }
            catch(Throwable throwable0) {
                this.b(throwable0);
            }
        }
    }

    public final boolean a() {
        return this.getLoadState() == 1;
    }

    public final void b(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList0.addAll(this.b);
            this.b.clear();
        }
        catch(Throwable throwable1) {
            this.a.writeLock().unlock();
            throw throwable1;
        }
        this.a.writeLock().unlock();
        q q0 = new q(arrayList0, this.c, throwable0);
        this.d.post(q0);
    }

    public static u get() {
        u u0;
        Object object0 = u.o;
        __monitor_enter(object0);
        try {
            u0 = u.q;
            l.checkState(u0 != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK\'s manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return u0;
    }

    public String getAssetSignature() {
        l.checkState(this.a(), "Not initialized yet");
        String s = this.e.c.getMetadataList().sourceSha();
        return s == null ? "" : s;
    }

    public int getEmojiEnd(CharSequence charSequence0, int v) {
        G g0 = this.e.b;
        g0.getClass();
        if(v >= 0 && v < charSequence0.length()) {
            if(charSequence0 instanceof Spanned) {
                H[] arr_h = (H[])((Spanned)charSequence0).getSpans(v, v + 1, H.class);
                return arr_h.length <= 0 ? ((D)g0.f(charSequence0, Math.max(0, v - 16), Math.min(charSequence0.length(), v + 16), 0x7FFFFFFF, true, new D(v))).end : ((Spanned)charSequence0).getSpanEnd(arr_h[0]);
            }
            return ((D)g0.f(charSequence0, Math.max(0, v - 16), Math.min(charSequence0.length(), v + 16), 0x7FFFFFFF, true, new D(v))).end;
        }
        return -1;
    }

    public int getEmojiMatch(CharSequence charSequence0, int v) {
        l.checkState(this.a(), "Not initialized yet");
        l.checkNotNull(charSequence0, "sequence cannot be null");
        return this.e.getEmojiMatch(charSequence0, v);
    }

    public int getEmojiSpanIndicatorColor() {
        return this.l;
    }

    public int getEmojiStart(CharSequence charSequence0, int v) {
        G g0 = this.e.b;
        g0.getClass();
        if(v >= 0 && v < charSequence0.length()) {
            if(charSequence0 instanceof Spanned) {
                H[] arr_h = (H[])((Spanned)charSequence0).getSpans(v, v + 1, H.class);
                return arr_h.length <= 0 ? ((D)g0.f(charSequence0, Math.max(0, v - 16), Math.min(charSequence0.length(), v + 16), 0x7FFFFFFF, true, new D(v))).start : ((Spanned)charSequence0).getSpanStart(arr_h[0]);
            }
            return ((D)g0.f(charSequence0, Math.max(0, v - 16), Math.min(charSequence0.length(), v + 16), 0x7FFFFFFF, true, new D(v))).start;
        }
        return -1;
    }

    public int getLoadState() {
        this.a.readLock().lock();
        int v = this.c;
        this.a.readLock().unlock();
        return v;
    }

    public static boolean handleDeleteSurroundingText(InputConnection inputConnection0, Editable editable0, int v, int v1, boolean z) {
        boolean z2;
        int v7;
        boolean z1;
        if(editable0 != null && inputConnection0 != null && v >= 0 && v1 >= 0) {
            int v2 = Selection.getSelectionStart(editable0);
            int v3 = Selection.getSelectionEnd(editable0);
            if(v2 != -1 && v3 != -1 && v2 == v3) {
                if(z) {
                    int v4 = Math.max(v, 0);
                    if(v2 >= 0 && editable0.length() >= v2 && v4 >= 0) {
                        while(true) {
                            z1 = false;
                        label_8:
                            if(v4 == 0) {
                                goto label_26;
                            }
                            --v2;
                            if(v2 < 0) {
                                if(z1) {
                                    goto label_25;
                                }
                                v2 = 0;
                                goto label_26;
                            }
                            int v5 = editable0.charAt(v2);
                            if(!z1) {
                                break;
                            }
                            if(!Character.isHighSurrogate(((char)v5))) {
                                goto label_25;
                            }
                            --v4;
                        }
                        if(!Character.isSurrogate(((char)v5))) {
                            --v4;
                            goto label_8;
                        }
                        else if(!Character.isHighSurrogate(((char)v5))) {
                            z1 = true;
                            goto label_8;
                        }
                    }
                label_25:
                    v2 = -1;
                label_26:
                    int v6 = Math.max(v1, 0);
                    v7 = editable0.length();
                    if(v3 >= 0 && v7 >= v3 && v6 >= 0) {
                        while(true) {
                            z2 = false;
                        label_30:
                            if(v6 == 0) {
                                v7 = v3;
                                goto label_51;
                            }
                            if(v3 >= v7) {
                                if(!z2) {
                                    goto label_51;
                                }
                                goto label_50;
                            }
                            int v8 = editable0.charAt(v3);
                            if(!z2) {
                                break;
                            }
                            if(!Character.isLowSurrogate(((char)v8))) {
                                goto label_50;
                            }
                            --v6;
                            ++v3;
                        }
                        if(!Character.isSurrogate(((char)v8))) {
                            --v6;
                            ++v3;
                            goto label_30;
                        }
                        else if(!Character.isLowSurrogate(((char)v8))) {
                            ++v3;
                            z2 = true;
                            goto label_30;
                        }
                    }
                label_50:
                    v7 = -1;
                label_51:
                    if(v2 == -1 || v7 == -1) {
                        return false;
                    }
                }
                else {
                    v2 = Math.max(v2 - v, 0);
                    v7 = Math.min(v3 + v1, editable0.length());
                }
                H[] arr_h = (H[])editable0.getSpans(v2, v7, H.class);
                if(arr_h != null && arr_h.length > 0) {
                    for(int v9 = 0; v9 < arr_h.length; ++v9) {
                        H h0 = arr_h[v9];
                        v2 = Math.min(editable0.getSpanStart(h0), v2);
                        v7 = Math.max(editable0.getSpanEnd(h0), v7);
                    }
                    int v10 = Math.min(v7, editable0.length());
                    inputConnection0.beginBatchEdit();
                    editable0.delete(Math.max(v2, 0), v10);
                    inputConnection0.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean handleOnKeyDown(Editable editable0, int v, KeyEvent keyEvent0) {
        boolean z;
        switch(v) {
            case 67: {
                z = G.a(editable0, keyEvent0, false);
                break;
            }
            case 0x70: {
                z = G.a(editable0, keyEvent0, true);
                break;
            }
            default: {
                z = false;
            }
        }
        if(z) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable0);
            return true;
        }
        return false;
    }

    @Deprecated
    public boolean hasEmojiGlyph(CharSequence charSequence0) {
        l.checkState(this.a(), "Not initialized yet");
        l.checkNotNull(charSequence0, "sequence cannot be null");
        G g0 = this.e.b;
        return g0.b(charSequence0, ((U)g0.c).a.version()) == 1;
    }

    @Deprecated
    public boolean hasEmojiGlyph(CharSequence charSequence0, int v) {
        l.checkState(this.a(), "Not initialized yet");
        l.checkNotNull(charSequence0, "sequence cannot be null");
        return this.e.b.b(charSequence0, v) == 1;
    }

    public static u init(m m0) {
        u u0 = u.q;
        if(u0 == null) {
            Object object0 = u.o;
            __monitor_enter(object0);
            try {
                u0 = u.q;
                if(u0 == null) {
                    u0 = new u(m0);
                    u.q = u0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return u0;
    }

    public static u init(Context context0) {
        return u.init(context0, null);
    }

    public static u init(Context context0, d d0) {
        if(u.r) {
            return u.q;
        }
        if(d0 == null) {
            d0 = new d(null);
        }
        m m0 = d0.create(context0);
        Object object0 = u.p;
        __monitor_enter(object0);
        try {
            if(!u.r) {
                if(m0 != null) {
                    u.init(m0);
                }
                u.r = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return u.q;
    }

    public static boolean isConfigured() {
        return u.q != null;
    }

    public boolean isEmojiSpanIndicatorEnabled() {
        return this.k;
    }

    public void load() {
        l.checkState(this.m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if(this.a()) {
            return;
        }
        this.a.writeLock().lock();
        if(this.c == 0) {
            this.a.writeLock().unlock();
            return;
        }
        this.c = 0;
        this.a.writeLock().unlock();
        u u0 = this.e.a;
        try {
            j j0 = new j(this.e);
            u0.f.load(j0);
        }
        catch(Throwable throwable0) {
            u0.b(throwable0);
        }
    }

    public CharSequence process(CharSequence charSequence0) {
        return charSequence0 == null ? this.process(null, 0, 0) : this.process(charSequence0, 0, charSequence0.length());
    }

    public CharSequence process(CharSequence charSequence0, int v, int v1) {
        return this.process(charSequence0, v, v1, 0x7FFFFFFF);
    }

    public CharSequence process(CharSequence charSequence0, int v, int v1, int v2) {
        return this.process(charSequence0, v, v1, v2, 0);
    }

    public CharSequence process(CharSequence charSequence0, int v, int v1, int v2, int v3) {
        Z z2;
        boolean z1;
        l.checkState(this.a(), "Not initialized yet");
        l.checkArgumentNonnegative(v, "start cannot be negative");
        l.checkArgumentNonnegative(v1, "end cannot be negative");
        l.checkArgumentNonnegative(v2, "maxEmojiCount cannot be negative");
        l.checkArgument(v <= v1, "start should be <= than end");
        Z z0 = null;
        if(charSequence0 == null) {
            return null;
        }
        l.checkArgument(v <= charSequence0.length(), "start should be < than charSequence length");
        l.checkArgument(v1 <= charSequence0.length(), "end should be < than charSequence length");
        if(charSequence0.length() != 0 && v != v1) {
            switch(v3) {
                case 1: {
                    z1 = true;
                    break;
                }
                case 2: {
                    z1 = false;
                    break;
                }
                default: {
                    z1 = this.h;
                }
            }
            G g0 = this.e.b;
            g0.getClass();
            if(charSequence0 instanceof W) {
                ((W)charSequence0).beginBatchEdit();
            }
            try {
                Class class0 = H.class;
                if(charSequence0 instanceof W) {
                    z0 = new Z(((Spannable)charSequence0));
                }
                else if(charSequence0 instanceof Spannable) {
                    z0 = new Z(((Spannable)charSequence0));
                }
                else if(charSequence0 instanceof Spanned && ((Spanned)charSequence0).nextSpanTransition(v - 1, v1 + 1, class0) <= v1) {
                    z0 = new Z();  // 初始化器: Ljava/lang/Object;-><init>()V
                    z0.b = false;
                    z0.c = new SpannableString(charSequence0);
                }
                if(z0 != null) {
                    H[] arr_h = (H[])z0.getSpans(v, v1, class0);
                    if(arr_h != null && arr_h.length > 0) {
                        for(int v4 = 0; v4 < arr_h.length; ++v4) {
                            H h0 = arr_h[v4];
                            int v5 = z0.getSpanStart(h0);
                            int v6 = z0.getSpanEnd(h0);
                            if(v5 != v1) {
                                z0.removeSpan(h0);
                            }
                            v = Math.min(v5, v);
                            v1 = Math.max(v6, v1);
                        }
                    }
                }
                if(v == v1 || v >= charSequence0.length()) {
                    goto label_60;
                }
                else {
                    z2 = (Z)g0.f(charSequence0, v, v1, (v2 == 0x7FFFFFFF || z0 == null ? v2 : v2 - ((H[])z0.getSpans(0, z0.length(), class0)).length), z1, new B(z0, ((t)g0.b)));
                    if(z2 != null) {
                        goto label_54;
                    label_51:
                        if(!(charSequence0 instanceof W)) {
                            throw throwable0;
                        }
                        goto label_52;
                    }
                    goto label_58;
                }
                goto label_62;
            }
            catch(Throwable throwable0) {
                goto label_51;
            }
        label_52:
            ((W)charSequence0).endBatchEdit();
            throw throwable0;
        label_54:
            Spannable spannable0 = z2.c;
            if(charSequence0 instanceof W) {
                ((W)charSequence0).endBatchEdit();
            }
            return spannable0;
        label_58:
            if(!(charSequence0 instanceof W)) {
                return charSequence0;
            }
            goto label_62;
        label_60:
            if(!(charSequence0 instanceof W)) {
                return charSequence0;
            }
        label_62:
            ((W)charSequence0).endBatchEdit();
            return charSequence0;
        }
        return charSequence0;
    }

    public void registerInitCallback(p p0) {
        l.checkNotNull(p0, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if(this.c == 1 || this.c == 2) {
                int v = this.c;
                q q0 = new q(Arrays.asList(new p[]{((p)l.checkNotNull(p0, "initCallback cannot be null"))}), v, null);
                this.d.post(q0);
            }
            else {
                this.b.add(p0);
            }
        }
        catch(Throwable throwable0) {
            this.a.writeLock().unlock();
            throw throwable0;
        }
        this.a.writeLock().unlock();
    }

    public static u reset(m m0) {
        u u0;
        Object object0 = u.o;
        __monitor_enter(object0);
        try {
            u0 = new u(m0);
            u.q = u0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return u0;
    }

    public static u reset(u u0) {
        __monitor_enter(u.o);
        u.q = u0;
        __monitor_exit(u.o);
        return u.q;
    }

    public static void skipDefaultConfigurationLookup(boolean z) {
        __monitor_enter(u.p);
        u.r = z;
        __monitor_exit(u.p);
    }

    public void unregisterInitCallback(p p0) {
        l.checkNotNull(p0, "initCallback cannot be null");
        ReentrantReadWriteLock reentrantReadWriteLock0 = this.a;
        reentrantReadWriteLock0.writeLock().lock();
        try {
            this.b.remove(p0);
        }
        catch(Throwable throwable0) {
            reentrantReadWriteLock0.writeLock().unlock();
            throw throwable0;
        }
        reentrantReadWriteLock0.writeLock().unlock();
    }

    public void updateEditorInfo(EditorInfo editorInfo0) {
        if(this.a() && editorInfo0 != null) {
            if(editorInfo0.extras == null) {
                editorInfo0.extras = new Bundle();
            }
            this.e.getClass();
            editorInfo0.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.e.c.a.version());
            editorInfo0.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.e.a.h);
        }
    }
}

