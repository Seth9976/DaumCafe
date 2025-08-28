package androidx.lifecycle;

import U7.l;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import u.a;

public abstract class Transformations {
    public static final S distinctUntilChanged(S s0) {
        S s1;
        A.checkNotNullParameter(s0, "<this>");
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ref$BooleanRef0.element = true;
        if(s0.isInitialized()) {
            ref$BooleanRef0.element = false;
            s1 = new V(s0.getValue());
        }
        else {
            s1 = new V();
        }
        ((V)s1).addSource(s0, new C0(new l(((V)s1), ref$BooleanRef0) {
            final Ref.BooleanRef $firstTime;
            final V $outputLiveData;

            {
                this.$outputLiveData = v0;
                this.$firstTime = ref$BooleanRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                Object object1 = this.$outputLiveData.getValue();
                if(this.$firstTime.element || object1 == null && object0 != null || object1 != null && !A.areEqual(object1, object0)) {
                    this.$firstTime.element = false;
                    this.$outputLiveData.setValue(object0);
                }
            }
        }));
        return s1;
    }

    public static final S map(S s0, l l0) {
        A.checkNotNullParameter(s0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        S s1 = s0.isInitialized() ? new V(l0.invoke(s0.getValue())) : new V();
        ((V)s1).addSource(s0, new C0(new l(((V)s1), l0) {
            final V $result;
            final l $transform;

            {
                this.$result = v0;
                this.$transform = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                Object object1 = this.$transform.invoke(object0);
                this.$result.setValue(object1);
            }
        }));
        return s1;
    }

    @f
    public static final S map(S s0, a a0) {
        A.checkNotNullParameter(s0, "<this>");
        A.checkNotNullParameter(a0, "mapFunction");
        S s1 = new V();
        ((V)s1).addSource(s0, new C0(new l(((V)s1), a0) {
            final a $mapFunction;
            final V $result;

            {
                this.$result = v0;
                this.$mapFunction = a0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                Object object1 = this.$mapFunction.apply(object0);
                this.$result.setValue(object1);
            }
        }));
        return s1;
    }

    public static final S switchMap(S s0, l l0) {
        S s2;
        A.checkNotNullParameter(s0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        if(s0.isInitialized()) {
            S s1 = (S)l0.invoke(s0.getValue());
            s2 = s1 == null || !s1.isInitialized() ? new V() : new V(s1.getValue());
        }
        else {
            s2 = new V();
        }
        ((V)s2).addSource(s0, new C0(new l(l0, ref$ObjectRef0, ((V)s2)) {
            final Ref.ObjectRef $liveData;
            final V $result;
            final l $transform;

            {
                this.$transform = l0;
                this.$liveData = ref$ObjectRef0;
                this.$result = v0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                S s0 = (S)this.$transform.invoke(object0);
                Object object1 = this.$liveData.element;
                if(object1 != s0) {
                    if(object1 != null) {
                        A.checkNotNull(object1);
                        this.$result.removeSource(((S)object1));
                    }
                    this.$liveData.element = s0;
                    if(s0 != null) {
                        A.checkNotNull(s0);
                        C0 c00 = new C0(new l() {
                            final V $result;

                            {
                                this.$result = v0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(object0);
                                return L.INSTANCE;
                            }

                            public final void invoke(Object object0) {
                                this.$result.setValue(object0);
                            }
                        });
                        this.$result.addSource(s0, c00);
                    }
                }
            }
        }));
        return s2;
    }

    @f
    public static final S switchMap(S s0, a a0) {
        A.checkNotNullParameter(s0, "<this>");
        A.checkNotNullParameter(a0, "switchMapFunction");
        S s1 = new V();
        ((V)s1).addSource(s0, new Transformations.switchMap.2(((V)s1), a0));
        return s1;
    }
}

