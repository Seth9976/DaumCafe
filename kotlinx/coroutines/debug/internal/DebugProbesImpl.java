package kotlinx.coroutines.debug.internal;

import B.e;
import N7.b;
import O7.c;
import U7.l;
import Z7.B;
import androidx.compose.animation.j0;
import c.a;
import com.google.common.base.z;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.F0;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.M;
import kotlin.r;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.t;
import kotlin.text.G;
import kotlin.text.N;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.S;
import kotlinx.coroutines.U;
import kotlinx.coroutines.internal.J;

public final class DebugProbesImpl {
    public static final DebugProbesImpl INSTANCE;
    public static final StackTraceElement a;
    public static final SimpleDateFormat b;
    public static Thread c;
    public static final ConcurrentWeakMap d;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public static final l h;
    public static final ConcurrentWeakMap i;
    public static final j j;

    static {
        Object object1;
        DebugProbesImpl.INSTANCE = new DebugProbesImpl();  // 初始化器: Ljava/lang/Object;-><init>()V
        DebugProbesImpl.a = new a().coroutineCreation();
        DebugProbesImpl.b = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        DebugProbesImpl.d = new ConcurrentWeakMap(false, 1, null);
        DebugProbesImpl.e = true;
        DebugProbesImpl.g = true;
        try {
            Object object0 = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            object1 = Result.constructor-impl(((l)M.beforeCheckcastToFunctionOfArity(object0, 1)));
        }
        catch(Throwable throwable0) {
            object1 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object1)) {
            object1 = null;
        }
        DebugProbesImpl.h = (l)object1;
        DebugProbesImpl.i = new ConcurrentWeakMap(true);
        DebugProbesImpl.j = new j(null);
    }

    public static void a(N0 n00, LinkedHashMap linkedHashMap0, StringBuilder stringBuilder0, String s) {
        h h0 = (h)linkedHashMap0.get(n00);
        if(h0 != null) {
            StackTraceElement stackTraceElement0 = (StackTraceElement)s0.firstOrNull(h0.lastObservedStackTrace$kotlinx_coroutines_core());
            StringBuilder stringBuilder2 = j0.s(s);
            z.z(stringBuilder2, (n00 instanceof JobSupport ? ((JobSupport)n00).toDebugString() : n00.toString()), ", continuation is ", h0.getState$kotlinx_coroutines_core(), " at line ");
            stringBuilder2.append(stackTraceElement0);
            stringBuilder2.append('\n');
            stringBuilder0.append(stringBuilder2.toString());
            s = s + '\t';
        }
        else if(!(n00 instanceof J)) {
            StringBuilder stringBuilder1 = j0.s(s);
            stringBuilder1.append((n00 instanceof JobSupport ? ((JobSupport)n00).toDebugString() : n00.toString()));
            stringBuilder1.append('\n');
            stringBuilder0.append(stringBuilder1.toString());
            s = s + '\t';
        }
        for(Object object0: n00.getChildren()) {
            DebugProbesImpl.a(((N0)object0), linkedHashMap0, stringBuilder0, s);
        }
    }

    public static final ConcurrentWeakMap access$getCallerInfoCache$p() {
        return DebugProbesImpl.i;
    }

    public static final boolean access$isFinished(DebugProbesImpl debugProbesImpl0, i i0) {
        debugProbesImpl0.getClass();
        m m0 = i0.info.getContext();
        if(m0 != null) {
            N0 n00 = (N0)m0.get(N0.Key);
            if(n00 != null && n00.isCompleted()) {
                DebugProbesImpl.d.remove(i0);
                return true;
            }
        }
        return false;
    }

    public static final void access$probeCoroutineCompleted(DebugProbesImpl debugProbesImpl0, i i0) {
        debugProbesImpl0.getClass();
        DebugProbesImpl.d.remove(i0);
        c c0 = i0.info.getLastObservedFrame$kotlinx_coroutines_core();
        if(c0 != null) {
            do {
                c0 = c0.getCallerFrame();
                if(c0 == null) {
                    c0 = null;
                    break;
                }
            }
            while(c0.getStackTraceElement() == null);
            if(c0 != null) {
                DebugProbesImpl.i.remove(c0);
            }
        }
    }

    public final void b(PrintStream printStream0) {
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        printStream0.print("Coroutines dump " + DebugProbesImpl.b.format(System.currentTimeMillis()));
        for(Object object0: SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(s0.asSequence(DebugProbesImpl.d.keySet()), DebugProbesImpl.dumpCoroutinesSynchronized.2.INSTANCE), new kotlinx.coroutines.debug.internal.l())) {
            h h0 = ((i)object0).info;
            List list0 = h0.lastObservedStackTrace$kotlinx_coroutines_core();
            Thread thread0 = h0.lastObservedThread;
            DebugProbesImpl.INSTANCE.getClass();
            List list1 = DebugProbesImpl.c(h0.getState$kotlinx_coroutines_core(), thread0, list0);
            String s = !A.areEqual(h0.getState$kotlinx_coroutines_core(), "RUNNING") || list1 != list0 ? h0.getState$kotlinx_coroutines_core() : h0.getState$kotlinx_coroutines_core() + " (Last suspension stacktrace, not an actual stacktrace)";
            printStream0.print("\n\nCoroutine " + ((i)object0).delegate + ", state: " + s);
            if(list0.isEmpty()) {
                printStream0.print("\n\tat " + DebugProbesImpl.a);
                DebugProbesImpl.d(printStream0, h0.getCreationStackTrace());
            }
            else {
                DebugProbesImpl.d(printStream0, list1);
            }
        }
    }

    public static List c(String s, Thread thread0, List list0) {
        Pair pair0;
        int v3;
        Object object0;
        if(A.areEqual(s, "RUNNING") && thread0 != null) {
            try {
                object0 = Result.constructor-impl(thread0.getStackTrace());
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(r.createFailure(throwable0));
            }
            if(Result.isFailure-impl(object0)) {
                object0 = null;
            }
            if(((StackTraceElement[])object0) == null) {
                return list0;
            }
            int v1;
            for(v1 = 0; true; ++v1) {
                if(v1 >= ((StackTraceElement[])object0).length) {
                    v1 = -1;
                    break;
                }
                StackTraceElement stackTraceElement0 = ((StackTraceElement[])object0)[v1];
                if(A.areEqual(stackTraceElement0.getClassName(), "kotlin.coroutines.jvm.internal.BaseContinuationImpl") && A.areEqual(stackTraceElement0.getMethodName(), "resumeWith") && A.areEqual(stackTraceElement0.getFileName(), "ContinuationImpl.kt")) {
                    break;
                }
            }
            int v2 = 0;
            while(true) {
                if(v2 >= 3) {
                    pair0 = t.to(-1, 0);
                    break;
                }
                DebugProbesImpl.INSTANCE.getClass();
                StackTraceElement stackTraceElement1 = (StackTraceElement)b0.getOrNull(((StackTraceElement[])object0), v1 - 1 - v2);
                if(stackTraceElement1 != null) {
                    v3 = 0;
                    for(Object object1: list0) {
                        StackTraceElement stackTraceElement2 = (StackTraceElement)object1;
                        if(A.areEqual(stackTraceElement2.getFileName(), stackTraceElement1.getFileName()) && A.areEqual(stackTraceElement2.getClassName(), stackTraceElement1.getClassName()) && A.areEqual(stackTraceElement2.getMethodName(), stackTraceElement1.getMethodName())) {
                            goto label_32;
                        }
                        ++v3;
                    }
                }
                v3 = -1;
            label_32:
                if(v3 == -1) {
                    ++v2;
                    continue;
                }
                else {
                    pair0 = t.to(v3, v2);
                }
                break;
            }
            int v4 = ((Number)pair0.component1()).intValue();
            int v5 = ((Number)pair0.component2()).intValue();
            if(v4 == -1) {
                return list0;
            }
            List list1 = new ArrayList(list0.size() + v1 - v4 - 1 - v5);
            for(int v = 0; v < v1 - v5; ++v) {
                ((ArrayList)list1).add(((StackTraceElement[])object0)[v]);
            }
            int v6 = v4 + 1;
            int v7 = list0.size();
            while(v6 < v7) {
                ((ArrayList)list1).add(list0.get(v6));
                ++v6;
            }
            return list1;
        }
        return list0;
    }

    public static void d(PrintStream printStream0, List list0) {
        for(Object object0: list0) {
            printStream0.print("\n\tat " + ((StackTraceElement)object0));
        }
    }

    public final void dumpCoroutines(PrintStream printStream0) {
        __monitor_enter(printStream0);
        try {
            DebugProbesImpl.INSTANCE.b(printStream0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(printStream0);
            throw throwable0;
        }
        __monitor_exit(printStream0);
    }

    public final List dumpCoroutinesInfo() {
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.sortedWith(s0.asSequence(DebugProbesImpl.d.keySet()), new k()), new kotlinx.coroutines.debug.internal.DebugProbesImpl.dumpCoroutinesInfo..inlined.dumpCoroutinesInfoImpl.1()));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0003\u001A\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "R", "Lkotlinx/coroutines/debug/internal/i;", "owner", "invoke", "(Lkotlinx/coroutines/debug/internal/i;)Ljava/lang/Object;", "kotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class kotlinx.coroutines.debug.internal.DebugProbesImpl.dumpCoroutinesInfo..inlined.dumpCoroutinesInfoImpl.1 extends Lambda implements l {
            public kotlinx.coroutines.debug.internal.DebugProbesImpl.dumpCoroutinesInfo..inlined.dumpCoroutinesInfoImpl.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final Object invoke(i i0) {
                if(!DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, i0)) {
                    m m0 = i0.info.getContext();
                    if(m0 != null) {
                        return new g(i0.info, m0);
                    }
                }
                return null;
            }
        }

    }

    public final Object[] dumpCoroutinesInfoAsJsonAndReferences() {
        String s1;
        List list0 = this.dumpCoroutinesInfo();
        int v = list0.size();
        ArrayList arrayList0 = new ArrayList(v);
        ArrayList arrayList1 = new ArrayList(v);
        ArrayList arrayList2 = new ArrayList(v);
        for(Object object0: list0) {
            m m0 = ((g)object0).getContext();
            U u0 = (U)m0.get(U.Key);
            Long long0 = null;
            if(u0 == null) {
                s1 = null;
            }
            else {
                String s = u0.getName();
                if(s != null) {
                    s1 = kotlinx.coroutines.debug.internal.m.access$repr(s.toString());
                }
            }
            L l0 = (L)m0.get(L.Key);
            String s2 = l0 == null ? null : kotlinx.coroutines.debug.internal.m.access$repr(l0.toString());
            StringBuilder stringBuilder0 = e.y("\n                {\n                    \"name\": ", s1, ",\n                    \"id\": ");
            S s3 = (S)m0.get(S.Key);
            if(s3 != null) {
                long0 = s3.getId();
            }
            stringBuilder0.append(long0);
            stringBuilder0.append(",\n                    \"dispatcher\": ");
            stringBuilder0.append(s2);
            stringBuilder0.append(",\n                    \"sequenceNumber\": ");
            stringBuilder0.append(((g)object0).getSequenceNumber());
            stringBuilder0.append(",\n                    \"state\": \"");
            stringBuilder0.append(((g)object0).getState());
            stringBuilder0.append("\"\n                } \n                ");
            arrayList2.add(G.trimIndent(stringBuilder0.toString()));
            arrayList1.add(((g)object0).getLastObservedFrame());
            arrayList0.add(((g)object0).getLastObservedThread());
        }
        return new Object[]{j0.q(new StringBuilder("["), s0.joinToString$default(arrayList2, null, null, null, 0, null, null, 0x3F, null), ']'), arrayList0.toArray(new Thread[0]), arrayList1.toArray(new c[0]), list0.toArray(new g[0])};
    }

    public final List dumpDebuggerInfo() {
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.sortedWith(s0.asSequence(DebugProbesImpl.d.keySet()), new k()), new kotlinx.coroutines.debug.internal.DebugProbesImpl.dumpDebuggerInfo..inlined.dumpCoroutinesInfoImpl.1()));

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0003\u001A\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "R", "Lkotlinx/coroutines/debug/internal/i;", "owner", "invoke", "(Lkotlinx/coroutines/debug/internal/i;)Ljava/lang/Object;", "kotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class kotlinx.coroutines.debug.internal.DebugProbesImpl.dumpDebuggerInfo..inlined.dumpCoroutinesInfoImpl.1 extends Lambda implements l {
            public kotlinx.coroutines.debug.internal.DebugProbesImpl.dumpDebuggerInfo..inlined.dumpCoroutinesInfoImpl.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final Object invoke(i i0) {
                if(!DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, i0)) {
                    m m0 = i0.info.getContext();
                    if(m0 != null) {
                        return new DebuggerInfo(i0.info, m0);
                    }
                }
                return null;
            }
        }

    }

    public final void e(String s, d d0) {
        i i0;
        c c0 = null;
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            return;
        }
        if(DebugProbesImpl.g && d0.getContext() == EmptyCoroutineContext.INSTANCE) {
            return;
        }
        if(A.areEqual(s, "RUNNING")) {
            c c1 = d0 instanceof c ? ((c)d0) : null;
            if(c1 == null) {
                return;
            }
            if(this.isInstalled$kotlinx_coroutines_debug()) {
                ConcurrentWeakMap concurrentWeakMap0 = DebugProbesImpl.i;
                h h0 = (h)concurrentWeakMap0.remove(c1);
                if(h0 == null) {
                    c c2 = c1;
                    while(true) {
                        if(c2 instanceof i) {
                            i0 = (i)c2;
                            break;
                        }
                        c2 = c2.getCallerFrame();
                        if(c2 == null) {
                            i0 = null;
                            break;
                        }
                    }
                    if(i0 != null) {
                        h0 = i0.info;
                        if(h0 != null) {
                            c c3 = h0.getLastObservedFrame$kotlinx_coroutines_core();
                            if(c3 == null) {
                            label_34:
                                c3 = null;
                            }
                            else {
                                do {
                                    c3 = c3.getCallerFrame();
                                    if(c3 == null) {
                                        goto label_34;
                                    }
                                }
                                while(c3.getStackTraceElement() == null);
                            }
                            if(c3 != null) {
                                concurrentWeakMap0.remove(c3);
                            }
                            A.checkNotNull(c1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
                            h0.updateState$kotlinx_coroutines_core(s, ((d)c1), true);
                            while(true) {
                            label_39:
                                c1 = c1.getCallerFrame();
                                if(c1 == null) {
                                    break;
                                }
                                if(c1.getStackTraceElement() != null) {
                                    c0 = c1;
                                    break;
                                }
                            }
                            if(c0 != null) {
                                concurrentWeakMap0.put(c0, h0);
                            }
                        }
                    }
                }
                else {
                    A.checkNotNull(c1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
                    h0.updateState$kotlinx_coroutines_core(s, ((d)c1), false);
                    goto label_39;
                }
            }
            return;
        }
        c c4 = d0 instanceof c ? ((c)d0) : null;
        if(c4 != null) {
            while(true) {
                if(c4 instanceof i) {
                    c0 = (i)c4;
                    break;
                }
                c4 = c4.getCallerFrame();
                if(c4 == null) {
                    break;
                }
            }
        }
        if(c0 == null) {
            return;
        }
        if(this.isInstalled$kotlinx_coroutines_debug()) {
            c0.info.updateState$kotlinx_coroutines_core(s, d0, true);
        }
    }

    public final List enhanceStackTraceWithThreadDump(g g0, List list0) {
        return DebugProbesImpl.c(g0.getState(), g0.getLastObservedThread(), list0);
    }

    public final String enhanceStackTraceWithThreadDumpAsJson(g g0) {
        List list0 = this.enhanceStackTraceWithThreadDump(g0, g0.lastObservedStackTrace());
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            String s = ((StackTraceElement)object0).getFileName();
            arrayList0.add(G.trimIndent(("\n                {\n                    \"declaringClass\": \"" + ((StackTraceElement)object0).getClassName() + "\",\n                    \"methodName\": \"" + ((StackTraceElement)object0).getMethodName() + "\",\n                    \"fileName\": " + (s == null ? null : kotlinx.coroutines.debug.internal.m.access$repr(s.toString())) + ",\n                    \"lineNumber\": " + ((StackTraceElement)object0).getLineNumber() + "\n                }\n                ")));
        }
        return j0.q(new StringBuilder("["), s0.joinToString$default(arrayList0, null, null, null, 0, null, null, 0x3F, null), ']');
    }

    public final boolean getEnableCreationStackTraces$kotlinx_coroutines_core() {
        return DebugProbesImpl.f;
    }

    public final boolean getIgnoreCoroutinesWithEmptyContext() {
        return DebugProbesImpl.g;
    }

    public final boolean getSanitizeStackTraces$kotlinx_coroutines_core() {
        return DebugProbesImpl.e;
    }

    public final String hierarchyToString$kotlinx_coroutines_core(N0 n00) {
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        Iterable iterable0 = DebugProbesImpl.d.keySet();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((i)object0).delegate.getContext().get(N0.Key) != null) {
                arrayList0.add(object0);
            }
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(arrayList0, 10)), 16));
        for(Object object1: arrayList0) {
            linkedHashMap0.put(Q0.getJob(((i)object1).delegate.getContext()), ((i)object1).info);
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        DebugProbesImpl.INSTANCE.getClass();
        DebugProbesImpl.a(n00, linkedHashMap0, stringBuilder0, "");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public final void install$kotlinx_coroutines_core() {
        if(j.access$getInstallations$volatile$FU().incrementAndGet(DebugProbesImpl.j) > 1) {
            return;
        }
        DebugProbesImpl.c = b.thread$default(false, true, null, "Coroutines Debugger Cleaner", 0, DebugProbesImpl.startWeakRefCleanerThread.1.INSTANCE, 21, null);
        if(kotlinx.coroutines.debug.internal.a.INSTANCE.isInstalledStatically$kotlinx_coroutines_core()) {
            return;
        }
        l l0 = DebugProbesImpl.h;
        if(l0 != null) {
            l0.invoke(Boolean.TRUE);
        }
    }

    public final boolean isInstalled$kotlinx_coroutines_debug() {
        return j.access$getInstallations$volatile$FU().get(DebugProbesImpl.j) > 0;
    }

    public final d probeCoroutineCreated$kotlinx_coroutines_core(d d0) {
        ArrayList arrayList0;
        i i0;
        p p0 = null;
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            return d0;
        }
        if(DebugProbesImpl.g && d0.getContext() == EmptyCoroutineContext.INSTANCE) {
            return d0;
        }
        c c0 = d0 instanceof c ? ((c)d0) : null;
        if(c0 != null) {
            while(true) {
                if(c0 instanceof i) {
                    i0 = (i)c0;
                    goto label_13;
                }
                c0 = c0.getCallerFrame();
                if(c0 == null) {
                    break;
                }
            }
        }
        i0 = null;
    label_13:
        if(i0 != null) {
            return d0;
        }
        if(DebugProbesImpl.f) {
            StackTraceElement[] arr_stackTraceElement = new Exception().getStackTrace();
            int v = -1;
            int v1 = arr_stackTraceElement.length - 1;
            if(v1 >= 0) {
                while(true) {
                    if(A.areEqual(arr_stackTraceElement[v1].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
                        v = v1;
                        break;
                    }
                    if(v1 - 1 < 0) {
                        break;
                    }
                    --v1;
                }
            }
            int v2 = v + 1;
            if(DebugProbesImpl.e) {
                ArrayList arrayList1 = new ArrayList(arr_stackTraceElement.length - v2 + 1);
                while(v2 < arr_stackTraceElement.length) {
                    if(N.startsWith$default(arr_stackTraceElement[v2].getClassName(), "kotlinx.coroutines", false, 2, null)) {
                        arrayList1.add(arr_stackTraceElement[v2]);
                        int v5;
                        for(v5 = v2 + 1; v5 < arr_stackTraceElement.length && N.startsWith$default(arr_stackTraceElement[v5].getClassName(), "kotlinx.coroutines", false, 2, null); ++v5) {
                        }
                        int v6;
                        for(v6 = v5 - 1; v6 > v2 && arr_stackTraceElement[v6].getFileName() == null; --v6) {
                        }
                        if(v6 > v2 && v6 < v5 - 1) {
                            arrayList1.add(arr_stackTraceElement[v6]);
                        }
                        arrayList1.add(arr_stackTraceElement[v5 - 1]);
                        v2 = v5;
                    }
                    else {
                        arrayList1.add(arr_stackTraceElement[v2]);
                        ++v2;
                    }
                }
                arrayList0 = arrayList1;
            }
            else {
                int v4 = arr_stackTraceElement.length - v2;
                arrayList0 = new ArrayList(v4);
                for(int v3 = 0; v3 < v4; ++v3) {
                    arrayList0.add(arr_stackTraceElement[v3 + v2]);
                }
            }
            if(!arrayList0.isEmpty()) {
                ListIterator listIterator0 = arrayList0.listIterator(arrayList0.size());
                while(listIterator0.hasPrevious()) {
                    p0 = new p(p0, ((StackTraceElement)listIterator0.previous()));
                }
            }
            p0 = new p(p0, DebugProbesImpl.a);
        }
        if(this.isInstalled$kotlinx_coroutines_debug()) {
            i i1 = new i(d0, new h(d0.getContext(), p0, j.access$getSequenceNumber$volatile$FU().incrementAndGet(DebugProbesImpl.j)));
            ConcurrentWeakMap concurrentWeakMap0 = DebugProbesImpl.d;
            concurrentWeakMap0.put(i1, Boolean.TRUE);
            if(!this.isInstalled$kotlinx_coroutines_debug()) {
                concurrentWeakMap0.clear();
            }
            return i1;
        }
        return d0;
    }

    public final void probeCoroutineResumed$kotlinx_coroutines_core(d d0) {
        this.e("RUNNING", d0);
    }

    public final void probeCoroutineSuspended$kotlinx_coroutines_core(d d0) {
        this.e("SUSPENDED", d0);
    }

    public final void setEnableCreationStackTraces$kotlinx_coroutines_core(boolean z) {
        DebugProbesImpl.f = z;
    }

    public final void setIgnoreCoroutinesWithEmptyContext(boolean z) {
        DebugProbesImpl.g = z;
    }

    public final void setSanitizeStackTraces$kotlinx_coroutines_core(boolean z) {
        DebugProbesImpl.e = z;
    }

    public final void uninstall$kotlinx_coroutines_core() {
        if(!this.isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Agent was not installed");
        }
        if(j.access$getInstallations$volatile$FU().decrementAndGet(DebugProbesImpl.j) != 0) {
            return;
        }
        Thread thread0 = DebugProbesImpl.c;
        if(thread0 != null) {
            DebugProbesImpl.c = null;
            thread0.interrupt();
            thread0.join();
        }
        DebugProbesImpl.d.clear();
        DebugProbesImpl.i.clear();
        if(kotlinx.coroutines.debug.internal.a.INSTANCE.isInstalledStatically$kotlinx_coroutines_core()) {
            return;
        }
        l l0 = DebugProbesImpl.h;
        if(l0 != null) {
            l0.invoke(Boolean.FALSE);
        }
    }
}

