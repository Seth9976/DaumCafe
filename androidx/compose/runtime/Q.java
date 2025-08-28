package androidx.compose.runtime;

import U7.p;
import androidx.compose.runtime.internal.h;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.m;
import kotlin.jvm.internal.M;

public final class q extends v {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final H d;
    public Set e;
    public final LinkedHashSet f;
    public final D0 g;
    public final s h;

    public q(s s0, int v, boolean z, boolean z1, H h0) {
        this.h = s0;
        super();
        this.a = v;
        this.b = z;
        this.c = z1;
        this.d = h0;
        this.f = new LinkedHashSet();
        this.g = N1.mutableStateOf(h.persistentCompositionLocalHashMapOf(), N1.referentialEqualityPolicy());
    }

    @Override  // androidx.compose.runtime.v
    public void composeInitial$runtime_release(N n0, p p0) {
        s.access$getParentContext$p(this.h).composeInitial$runtime_release(n0, p0);
    }

    @Override  // androidx.compose.runtime.v
    public void deletedMovableContent$runtime_release(x0 x00) {
        s.access$getParentContext$p(this.h).deletedMovableContent$runtime_release(x00);
    }

    public final void dispose() {
        LinkedHashSet linkedHashSet0 = this.f;
        if(!linkedHashSet0.isEmpty()) {
            Set set0 = this.e;
            if(set0 != null) {
                for(Object object0: linkedHashSet0) {
                    s s0 = (s)object0;
                    for(Object object1: set0) {
                        ((Set)object1).remove(s.access$getSlotTable$p(s0));
                    }
                }
            }
            linkedHashSet0.clear();
        }
    }

    @Override  // androidx.compose.runtime.v
    public void doneComposing$runtime_release() {
        s.access$setChildrenComposing$p(this.h, s.access$getChildrenComposing$p(this.h) - 1);
    }

    @Override  // androidx.compose.runtime.v
    public boolean getCollectingCallByInformation$runtime_release() {
        return s.access$getParentContext$p(this.h).getCollectingCallByInformation$runtime_release();
    }

    @Override  // androidx.compose.runtime.v
    public boolean getCollectingParameterInformation$runtime_release() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.v
    public boolean getCollectingSourceInformation$runtime_release() {
        return this.c;
    }

    public final Set getComposers() {
        return this.f;
    }

    @Override  // androidx.compose.runtime.v
    public S0 getCompositionLocalScope$runtime_release() {
        return (S0)this.g.getValue();
    }

    @Override  // androidx.compose.runtime.v
    public int getCompoundHashKey$runtime_release() {
        return this.a;
    }

    @Override  // androidx.compose.runtime.v
    public m getEffectCoroutineContext() {
        return s.access$getParentContext$p(this.h).getEffectCoroutineContext();
    }

    public final Set getInspectionTables() {
        return this.e;
    }

    @Override  // androidx.compose.runtime.v
    public H getObserverHolder$runtime_release() {
        return this.d;
    }

    @Override  // androidx.compose.runtime.v
    public m getRecomposeCoroutineContext$runtime_release() {
        return A.getRecomposeCoroutineContext(this.h.getComposition());
    }

    public static void getRecomposeCoroutineContext$runtime_release$annotations() {
    }

    @Override  // androidx.compose.runtime.v
    public void insertMovableContent$runtime_release(x0 x00) {
        s.access$getParentContext$p(this.h).insertMovableContent$runtime_release(x00);
    }

    @Override  // androidx.compose.runtime.v
    public void invalidate$runtime_release(N n0) {
        s.access$getParentContext$p(this.h).invalidate$runtime_release(this.h.getComposition());
        s.access$getParentContext$p(this.h).invalidate$runtime_release(n0);
    }

    @Override  // androidx.compose.runtime.v
    public void invalidateScope$runtime_release(RecomposeScopeImpl recomposeScopeImpl0) {
        s.access$getParentContext$p(this.h).invalidateScope$runtime_release(recomposeScopeImpl0);
    }

    @Override  // androidx.compose.runtime.v
    public void movableContentStateReleased$runtime_release(x0 x00, w0 w00) {
        s.access$getParentContext$p(this.h).movableContentStateReleased$runtime_release(x00, w00);
    }

    @Override  // androidx.compose.runtime.v
    public w0 movableContentStateResolve$runtime_release(x0 x00) {
        return s.access$getParentContext$p(this.h).movableContentStateResolve$runtime_release(x00);
    }

    @Override  // androidx.compose.runtime.v
    public void recordInspectionTable$runtime_release(Set set0) {
        Set set1 = this.e;
        if(set1 == null) {
            set1 = new HashSet();
            this.e = set1;
        }
        set1.add(set0);
    }

    @Override  // androidx.compose.runtime.v
    public void registerComposer$runtime_release(o o0) {
        kotlin.jvm.internal.A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
        super.registerComposer$runtime_release(((s)o0));
        this.f.add(o0);
    }

    @Override  // androidx.compose.runtime.v
    public void registerComposition$runtime_release(N n0) {
        s.access$getParentContext$p(this.h).registerComposition$runtime_release(n0);
    }

    @Override  // androidx.compose.runtime.v
    public void reportRemovedComposition$runtime_release(N n0) {
        s.access$getParentContext$p(this.h).reportRemovedComposition$runtime_release(n0);
    }

    public final void setInspectionTables(Set set0) {
        this.e = set0;
    }

    @Override  // androidx.compose.runtime.v
    public void startComposing$runtime_release() {
        s.access$setChildrenComposing$p(this.h, s.access$getChildrenComposing$p(this.h) + 1);
    }

    @Override  // androidx.compose.runtime.v
    public void unregisterComposer$runtime_release(o o0) {
        Set set0 = this.e;
        if(set0 != null) {
            for(Object object0: set0) {
                kotlin.jvm.internal.A.checkNotNull(o0, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                ((Set)object0).remove(s.access$getSlotTable$p(((s)o0)));
            }
        }
        M.asMutableCollection(this.f).remove(o0);
    }

    @Override  // androidx.compose.runtime.v
    public void unregisterComposition$runtime_release(N n0) {
        s.access$getParentContext$p(this.h).unregisterComposition$runtime_release(n0);
    }

    public final void updateCompositionLocalScope(S0 s00) {
        this.g.setValue(s00);
    }
}

