package com.kakao.kemoticon;

import U7.a;
import U7.l;
import Z7.B;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.T;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\f\u001A\u00020\u000B2\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001E\u0010\u0011\u001A\u0004\u0018\u00010\u000F*\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000FH\u0082\u0002¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\f\u001A\u00020\u000B*\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000F2\b\u0010\u0013\u001A\u0004\u0018\u00010\u000FH\u0082\u0002¢\u0006\u0004\b\f\u0010\u0014J\u0013\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0011\u0010\u0015J\u0015\u0010\u0017\u001A\u00020\u000B2\u0006\u0010\u0016\u001A\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001A\u0004\b\u001A\u0010\u001BR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001C\u001A\u0004\b\u001D\u0010\u001ER\u001E\u0010 \u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u001F8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b \u0010!R\u001C\u0010%\u001A\n \"*\u0004\u0018\u00010\u000E0\u000E8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b#\u0010$R4\u0010*\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u001F2\u000E\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u001F8G@FX\u0086\u000E¢\u0006\f\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/kakao/kemoticon/EmoticonHistory;", "", "Landroid/content/Context;", "context", "Lcom/kakao/kemoticon/EmoticonRepository;", "repository", "<init>", "(Landroid/content/Context;Lcom/kakao/kemoticon/EmoticonRepository;)V", "", "Lcom/kakao/kemoticon/Emoticon;", "emoticons", "Lkotlin/L;", "set", "(Ljava/util/List;)V", "Landroid/content/SharedPreferences;", "", "key", "get", "(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;", "value", "(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/util/List;", "emoticon", "push", "(Lcom/kakao/kemoticon/Emoticon;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/kakao/kemoticon/EmoticonRepository;", "getRepository", "()Lcom/kakao/kemoticon/EmoticonRepository;", "Lkotlin/Function0;", "_changeListener", "LU7/a;", "kotlin.jvm.PlatformType", "getPreferences", "()Landroid/content/SharedPreferences;", "preferences", "getChangeListener", "()LU7/a;", "setChangeListener", "(LU7/a;)V", "changeListener", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EmoticonHistory {
    private a _changeListener;
    private final Context context;
    private final EmoticonRepository repository;

    public EmoticonHistory(Context context0, EmoticonRepository emoticonRepository0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(emoticonRepository0, "repository");
        super();
        this.context = context0;
        this.repository = emoticonRepository0;
        this.getPreferences().registerOnSharedPreferenceChangeListener(new com.kakao.kemoticon.a(this));
    }

    private static final void _init_$lambda$0(EmoticonHistory emoticonHistory0, SharedPreferences sharedPreferences0, String s) {
        A.checkNotNullParameter(emoticonHistory0, "this$0");
        if(s != null && s.hashCode() == 0x373FE494 && s.equals("history")) {
            a a0 = emoticonHistory0._changeListener;
            if(a0 != null) {
                a0.invoke();
            }
        }
    }

    private final String get(SharedPreferences sharedPreferences0, String s) {
        A.checkNotNullParameter(sharedPreferences0, "<this>");
        return sharedPreferences0.getString(s, null);
    }

    public final List get() {
        SharedPreferences sharedPreferences0 = this.getPreferences();
        A.checkNotNullExpressionValue(sharedPreferences0, "<get-preferences>(...)");
        String s = this.get(sharedPreferences0, "history");
        if(s != null) {
            List list0 = T.split$default(s, new String[]{","}, false, 0, 6, null);
            if(list0 != null) {
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    arrayList0.add(T.split$default(((String)object0), new char[]{':'}, false, 2, 2, null));
                }
                ArrayList arrayList1 = new ArrayList();
                for(Object object1: arrayList0) {
                    if(((List)object1).size() == 2) {
                        arrayList1.add(object1);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for(Object object2: arrayList1) {
                    if(this.repository.getValidPackIds().contains(((List)object2).get(0))) {
                        arrayList2.add(object2);
                    }
                }
                List list1 = new ArrayList(i0.collectionSizeOrDefault(arrayList2, 10));
                for(Object object3: arrayList2) {
                    String s1 = (String)((List)object3).get(0);
                    String s2 = (String)((List)object3).get(1);
                    String s3 = (String)((List)object3).get(0);
                    String s4 = (String)((List)object3).get(1);
                    list1.add(new Emoticon(s1, s2, this.repository.getEmoticonResourceUrl(s3, s4)));
                }
                return list1;
            }
        }
        return h0.emptyList();
    }

    @f
    public final a getChangeListener() {
        throw new UnsupportedOperationException();
    }

    public final Context getContext() {
        return this.context;
    }

    private final SharedPreferences getPreferences() {
        return this.context.getSharedPreferences("com.kakao.kemoticon", 0);
    }

    public final EmoticonRepository getRepository() {
        return this.repository;
    }

    public final void push(Emoticon emoticon0) {
        A.checkNotNullParameter(emoticon0, "emoticon");
        List list0 = s0.toMutableList(this.get());
        list0.remove(emoticon0);
        list0.add(0, emoticon0);
        this.set(list0.subList(0, B.coerceAtMost(50, list0.size())));
    }

    private final void set(SharedPreferences sharedPreferences0, String s, String s1) {
        A.checkNotNullParameter(sharedPreferences0, "<this>");
        sharedPreferences0.edit().putString(s, s1).apply();
    }

    private final void set(List list0) {
        SharedPreferences sharedPreferences0 = this.getPreferences();
        A.checkNotNullExpressionValue(sharedPreferences0, "<get-preferences>(...)");
        this.set(sharedPreferences0, "history", s0.joinToString$default(list0, ",", null, null, 0, null, com.kakao.kemoticon.EmoticonHistory.set.1.INSTANCE, 30, null));
        a a0 = this._changeListener;
        if(a0 != null) {
            a0.invoke();
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/kemoticon/Emoticon;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kemoticon.EmoticonHistory.set.1 extends Lambda implements l {
            public static final com.kakao.kemoticon.EmoticonHistory.set.1 INSTANCE;

            static {
                com.kakao.kemoticon.EmoticonHistory.set.1.INSTANCE = new com.kakao.kemoticon.EmoticonHistory.set.1();
            }

            public com.kakao.kemoticon.EmoticonHistory.set.1() {
                super(1);
            }

            public final CharSequence invoke(Emoticon emoticon0) {
                A.checkNotNullParameter(emoticon0, "it");
                return j0.p(emoticon0.getPackId(), ":", emoticon0.getId());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Emoticon)object0));
            }
        }

    }

    public final void setChangeListener(a a0) {
        this._changeListener = a0;
    }
}

