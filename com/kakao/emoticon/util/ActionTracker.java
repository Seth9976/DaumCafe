package com.kakao.emoticon.util;

import Q6.b;
import U7.p;
import Zd.c;
import android.app.Application;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.EmoticonApiLauncher;
import com.kakao.emoticon.net.f;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.text.e;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;
import org.json.JSONArray;
import org.json.JSONObject;

public final class ActionTracker {
    public static final String A001 = "01";
    public static final String A002 = "02";
    public static final String A003 = "03";
    public static final String A004 = "04";
    public static final String A005 = "05";
    public static final String A006 = "06";
    public static final String A007 = "07";
    public static final String A008 = "08";
    public static final String A009 = "09";
    public static final String A010 = "10";
    public static final String A011 = "11";
    public static final String A012 = "12";
    public static final String A013 = "13";
    public static final String A014 = "14";
    public static final String A015 = "15";
    public static final String A016 = "16";
    public static final ActionTracker INSTANCE = null;
    public static final String P001 = "A001";
    public static final String P002 = "A002";
    public static final String P003 = "A003";
    public static final SharedPreferences a;
    public static final AtomicInteger b;
    public static final AtomicInteger c;
    public static volatile boolean d;

    static {
        ActionTracker.INSTANCE = new ActionTracker();  // 初始化器: Ljava/lang/Object;-><init>()V
        ActionTracker.b = new AtomicInteger(0);
        ActionTracker.c = new AtomicInteger(0);
        Application application0 = KakaoEmoticon.getApplication();
        A.checkNotNull(application0);
        SharedPreferences sharedPreferences0 = application0.getSharedPreferences("ActionTrackerPref", 0);
        A.checkNotNullExpressionValue(sharedPreferences0, "application!!.getSharedP…ME, Context.MODE_PRIVATE)");
        ActionTracker.a = sharedPreferences0;
    }

    public static JSONObject a(String s, String s1, JSONObject jSONObject0) {
        JSONObject jSONObject1 = new JSONObject();
        jSONObject1.put("date", String.valueOf(System.currentTimeMillis()));
        jSONObject1.put("pid", s);
        jSONObject1.put("aid", s1);
        if(jSONObject0 != null) {
            jSONObject1.put("value", jSONObject0);
        }
        return jSONObject1;
    }

    public static final b access$convertLog(ActionTracker actionTracker0, String s, String s1, JSONObject jSONObject0) {
        actionTracker0.getClass();
        try {
            boolean z = A.areEqual(s, "A001");
            AtomicInteger atomicInteger0 = ActionTracker.b;
            AtomicInteger atomicInteger1 = ActionTracker.c;
            if(z && A.areEqual(s1, "02")) {
                atomicInteger1.set(0);
                atomicInteger0.set(0);
            }
            else if(A.areEqual(s, "A001") && A.areEqual(s1, "01")) {
                atomicInteger1.set(0);
                atomicInteger0.set(0);
                JSONObject jSONObject1 = new JSONObject();
                jSONObject1.put("m", (ScreenUtils.INSTANCE.isLandscape() ? "l" : "p"));
                return new b(ActionTracker.a(s, s1, jSONObject1).toString());
            }
            return new b(ActionTracker.a(s, s1, jSONObject0).toString());
        }
        catch(Exception unused_ex) {
        }
        return null;
    }

    public static final JSONObject access$getHeader$p(ActionTracker actionTracker0) {
        actionTracker0.getClass();
        JSONObject jSONObject0 = new JSONObject();
        SharedPreferences sharedPreferences0 = ActionTracker.a;
        String s = sharedPreferences0.getString("pref_action_uuid", "");
        if(TextUtils.isEmpty(s)) {
            String s1 = UUID.randomUUID().toString() + System.currentTimeMillis();
            try {
                MessageDigest messageDigest0 = MessageDigest.getInstance("SHA-256");
                Charset charset0 = e.UTF_8;
                if(s1 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] arr_b = s1.getBytes(charset0);
                A.checkNotNullExpressionValue(arr_b, "(this as java.lang.String).getBytes(charset)");
                messageDigest0.update(arr_b);
                byte[] arr_b1 = messageDigest0.digest();
                StringBuilder stringBuilder0 = new StringBuilder();
                for(int v = 0; v < arr_b1.length; ++v) {
                    String s2 = Integer.toString(c.and(arr_b1[v], ((byte)0xFF)) + 0x100, 16);
                    A.checkNotNullExpressionValue(s2, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                    if(s2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String s3 = s2.substring(1);
                    A.checkNotNullExpressionValue(s3, "(this as java.lang.String).substring(startIndex)");
                    stringBuilder0.append(s3);
                }
                s = stringBuilder0.toString();
            }
            catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
                noSuchAlgorithmException0.printStackTrace();
                s = null;
            }
            SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
            sharedPreferences$Editor0.putString("pref_action_uuid", s);
            sharedPreferences$Editor0.apply();
        }
        jSONObject0.put("id", s);
        jSONObject0.put("os", "aos");
        Application application0 = KakaoEmoticon.getApplication();
        A.checkNotNull(application0);
        jSONObject0.put("pname", application0.getPackageName());
        return jSONObject0;
    }

    public static final boolean access$getSendLock$p(ActionTracker actionTracker0) {
        return ActionTracker.d;
    }

    public static final void access$pushLog(ActionTracker actionTracker0, b b0) {
        actionTracker0.getClass();
        if(b0 != null) {
            stringBuilder0.toString();
            Q6.c.instance().insertOrUpdate(b0);
        }
        SharedPreferences sharedPreferences0 = ActionTracker.a;
        if(sharedPreferences0.getLong("pref_action_latest_time", -1L) == -1L) {
            SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
            sharedPreferences$Editor0.putLong("pref_action_latest_time", System.currentTimeMillis());
            sharedPreferences$Editor0.apply();
            return;
        }
        if(System.currentTimeMillis() - sharedPreferences0.getLong("pref_action_latest_time", System.currentTimeMillis()) < 900000L) {
            Q6.c c0 = Q6.c.instance();
            A.checkNotNullExpressionValue(c0, "EmoticonLogDAO.instance()");
            if(c0.getRowCount() >= 2) {
                actionTracker0.sendLog();
            }
        }
        else {
            actionTracker0.sendLog();
        }
    }

    public static final void access$saveSendTime(ActionTracker actionTracker0) {
        actionTracker0.getClass();
        SharedPreferences.Editor sharedPreferences$Editor0 = ActionTracker.a.edit();
        sharedPreferences$Editor0.putLong("pref_action_latest_time", System.currentTimeMillis());
        sharedPreferences$Editor0.apply();
    }

    public static final void access$setSendLock$p(ActionTracker actionTracker0, boolean z) {
        ActionTracker.d = z;
    }

    public static final void incrementContentCount() {
        ActionTracker.c.incrementAndGet();
    }

    public static final void incrementTabCount() {
        ActionTracker.b.incrementAndGet();
    }

    public static final void pushLog(String s, String s1, JSONObject jSONObject0) {
        A.checkNotNullParameter(s, "pid");
        A.checkNotNullParameter(s1, "aid");
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p(s, s1, jSONObject0, null) {
            final String $aid;
            final String $pid;
            final JSONObject $value;
            int label;
            private V p$;

            {
                this.$pid = s;
                this.$aid = s1;
                this.$value = jSONObject0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.util.ActionTracker.pushLog.1(this.$pid, this.$aid, this.$value, d0);
                d1.p$ = (V)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.util.ActionTracker.pushLog.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                b b0 = ActionTracker.access$convertLog(ActionTracker.INSTANCE, this.$pid, this.$aid, this.$value);
                ActionTracker.access$pushLog(ActionTracker.INSTANCE, b0);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final void pushLog(EmoticonViewParam emoticonViewParam0, Map map0) {
        A.checkNotNullParameter(emoticonViewParam0, "emoticonViewParam");
        try {
            JSONObject jSONObject0 = new JSONObject();
            String s = String.format(Locale.US, "%s_%03d", Arrays.copyOf(new Object[]{emoticonViewParam0.getEmoticonId(), emoticonViewParam0.getResourceId()}, 2));
            A.checkNotNullExpressionValue(s, "java.lang.String.format(locale, format, *args)");
            jSONObject0.put("id", s);
            jSONObject0.put("t", ActionTracker.b.get());
            jSONObject0.put("c", ActionTracker.c.get());
            jSONObject0.put("m", (ScreenUtils.INSTANCE.isLandscape() ? "l" : "p"));
            if(map0 != null) {
                jSONObject0.put("ex", new JSONObject(map0));
            }
            ActionTracker.pushLog("A001", "02", jSONObject0);
        }
        catch(Exception unused_ex) {
        }
    }

    public static void pushLog$default(String s, String s1, JSONObject jSONObject0, int v, Object object0) {
        if((v & 4) != 0) {
            jSONObject0 = null;
        }
        ActionTracker.pushLog(s, s1, jSONObject0);
    }

    public final void sendLog() {
        if(ActionTracker.d) {
            return;
        }
        ActionTracker.d = true;
        com.kakao.emoticon.util.ActionTracker.sendLog.1 actionTracker$sendLog$10 = new U7.l() {
            Object L$0;
            int label;

            {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.emoticon.util.ActionTracker.sendLog.1(d0);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return ((com.kakao.emoticon.util.ActionTracker.sendLog.1)this.create(((d)object0))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Ref.ObjectRef ref$ObjectRef1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                        ref$ObjectRef0.element = null;
                        com.kakao.emoticon.util.ActionTracker.sendLog.1.1 actionTracker$sendLog$1$10 = new p(null) {
                            final Ref.ObjectRef $emoticonLogList;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;
                            private V p$;

                            {
                                this.$emoticonLogList = ref$ObjectRef0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                A.checkNotNullParameter(d0, "completion");
                                d d1 = new com.kakao.emoticon.util.ActionTracker.sendLog.1.1(this.$emoticonLogList, d0);
                                d1.p$ = (V)object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public final Object invoke(Object object0, Object object1) {
                                return ((com.kakao.emoticon.util.ActionTracker.sendLog.1.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        V v0 = this.p$;
                                        JSONObject jSONObject0 = new JSONObject();
                                        JSONArray jSONArray0 = new JSONArray();
                                        jSONObject0.put("header", ActionTracker.access$getHeader$p(ActionTracker.INSTANCE));
                                        Q6.c c0 = Q6.c.instance();
                                        A.checkNotNullExpressionValue(c0, "EmoticonLogDAO.instance()");
                                        this.$emoticonLogList.element = c0.getAll();
                                        List list0 = (List)this.$emoticonLogList.element;
                                        if(list0 != null && !list0.isEmpty() == 1) {
                                            List list1 = (List)this.$emoticonLogList.element;
                                            if(list1 != null) {
                                                for(Object object2: list1) {
                                                    jSONArray0.put(new JSONObject(((b)object2).getLog()));
                                                }
                                            }
                                            jSONObject0.put("logs", jSONArray0);
                                            com.kakao.emoticon.net.e e0 = f.INSTANCE.getApiClass();
                                            String s = jSONObject0.toString();
                                            A.checkNotNullExpressionValue(s, "logObject.toString()");
                                            this.L$0 = v0;
                                            this.L$1 = jSONObject0;
                                            this.L$2 = jSONArray0;
                                            this.label = 1;
                                            if(e0.sendEmoticonLog(s, this) == object1) {
                                                return object1;
                                            }
                                        }
                                        return L.INSTANCE;
                                    }
                                    case 1: {
                                        JSONArray jSONArray1 = (JSONArray)this.L$2;
                                        JSONObject jSONObject1 = (JSONObject)this.L$1;
                                        V v1 = (V)this.L$0;
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.L$0 = ref$ObjectRef0;
                        this.label = 1;
                        if(j.withContext(j0.getIO(), actionTracker$sendLog$1$10, this) == object1) {
                            return object1;
                        }
                        ref$ObjectRef1 = ref$ObjectRef0;
                        break;
                    }
                    case 1: {
                        ref$ObjectRef1 = (Ref.ObjectRef)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                Object object2 = (List)ref$ObjectRef1.element;
                A.checkNotNull(object2);
                return object2;
            }
        };
        com.kakao.emoticon.util.ActionTracker.sendLog.2 actionTracker$sendLog$20 = new p() {
            int label;
            private List p$0;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.util.ActionTracker.sendLog.2(d0);
                d1.p$0 = (List)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.util.ActionTracker.sendLog.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                List list0 = this.p$0;
                Q6.c.instance().removeRange(((b)list0.get(0)).getId(), ((b)androidx.compose.animation.j0.l(1, list0)).getId());
                ActionTracker.access$saveSendTime(ActionTracker.INSTANCE);
                return L.INSTANCE;
            }
        };
        com.kakao.emoticon.util.ActionTracker.sendLog.3 actionTracker$sendLog$30 = new U7.l() {
            int label;

            {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.emoticon.util.ActionTracker.sendLog.3(d0);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return ((com.kakao.emoticon.util.ActionTracker.sendLog.3)this.create(((d)object0))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                ActionTracker.access$setSendLock$p(ActionTracker.INSTANCE, false);
                return L.INSTANCE;
            }
        };
        EmoticonApiLauncher.launchMain$default(EmoticonApiLauncher.INSTANCE, actionTracker$sendLog$10, actionTracker$sendLog$20, null, actionTracker$sendLog$30, 4, null);
    }
}

