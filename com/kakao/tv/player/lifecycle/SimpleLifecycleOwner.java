package com.kakao.tv.player.lifecycle;

import U7.a;
import androidx.lifecycle.F;
import androidx.lifecycle.J;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001A\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000B\u001A\u00020\u0007¢\u0006\u0004\b\u000B\u0010\u0003R\u001B\u0010\u0011\u001A\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "Landroidx/lifecycle/F;", "<init>", "()V", "Landroidx/lifecycle/y;", "getLifecycle", "()Landroidx/lifecycle/y;", "Lkotlin/L;", "onCreated", "onStart", "onStop", "onDestroy", "Landroidx/lifecycle/J;", "lifecycleRegistry$delegate", "Lkotlin/l;", "getLifecycleRegistry", "()Landroidx/lifecycle/J;", "lifecycleRegistry", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class SimpleLifecycleOwner implements F {
    private final l lifecycleRegistry$delegate;

    public SimpleLifecycleOwner() {
        super();
        this.lifecycleRegistry$delegate = n.lazy(new a() {
            {
                SimpleLifecycleOwner.this = simpleLifecycleOwner0;
                super(0);
            }

            public final J invoke() {
                return new J(SimpleLifecycleOwner.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    @Override  // androidx.lifecycle.F
    public y getLifecycle() {
        return this.getLifecycleRegistry();
    }

    private final J getLifecycleRegistry() {
        return (J)this.lifecycleRegistry$delegate.getValue();
    }

    public final void onCreated() {
        this.getLifecycleRegistry().setCurrentState(Lifecycle.State.CREATED);
    }

    public final void onDestroy() {
        this.getLifecycleRegistry().setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void onStart() {
        this.getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
    }

    public final void onStop() {
        this.getLifecycleRegistry().setCurrentState(Lifecycle.State.CREATED);
    }
}

