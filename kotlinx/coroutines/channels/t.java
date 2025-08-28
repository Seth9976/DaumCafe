package kotlinx.coroutines.channels;

import U7.l;
import U7.p;
import U7.q;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.selects.g;

public abstract class t {
    public static final String DEFAULT_CLOSE_MESSAGE = "Channel was closed";

    @f
    public static final Object any(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.any(a0, d0);
    }

    public static final void cancelConsumed(A a0, Throwable throwable0) {
        ChannelsKt__Channels_commonKt.cancelConsumed(a0, throwable0);
    }

    public static final Object consume(A a0, l l0) {
        return ChannelsKt__Channels_commonKt.consume(a0, l0);
    }

    @f
    public static final Object consume(c c0, l l0) {
        return ChannelsKt__DeprecatedKt.consume(c0, l0);
    }

    public static final Object consumeEach(A a0, l l0, d d0) {
        return ChannelsKt__Channels_commonKt.consumeEach(a0, l0, d0);
    }

    @f
    public static final Object consumeEach(c c0, l l0, d d0) {
        return ChannelsKt__DeprecatedKt.consumeEach(c0, l0, d0);
    }

    public static final l consumes(A a0) {
        return ChannelsKt__DeprecatedKt.consumes(a0);
    }

    public static final l consumesAll(A[] arr_a) {
        return ChannelsKt__DeprecatedKt.consumesAll(arr_a);
    }

    @f
    public static final Object count(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.count(a0, d0);
    }

    @f
    public static final A distinct(A a0) {
        return ChannelsKt__DeprecatedKt.distinct(a0);
    }

    public static final A distinctBy(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.distinctBy(a0, m0, p0);
    }

    public static A distinctBy$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.distinctBy$default(a0, m0, p0, v, object0);
    }

    @f
    public static final A drop(A a0, int v, m m0) {
        return ChannelsKt__DeprecatedKt.drop(a0, v, m0);
    }

    public static A drop$default(A a0, int v, m m0, int v1, Object object0) {
        return ChannelsKt__DeprecatedKt.drop$default(a0, v, m0, v1, object0);
    }

    @f
    public static final A dropWhile(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.dropWhile(a0, m0, p0);
    }

    public static A dropWhile$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.dropWhile$default(a0, m0, p0, v, object0);
    }

    @f
    public static final Object elementAt(A a0, int v, d d0) {
        return ChannelsKt__DeprecatedKt.elementAt(a0, v, d0);
    }

    @f
    public static final Object elementAtOrNull(A a0, int v, d d0) {
        return ChannelsKt__DeprecatedKt.elementAtOrNull(a0, v, d0);
    }

    public static final A filter(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.filter(a0, m0, p0);
    }

    public static A filter$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.filter$default(a0, m0, p0, v, object0);
    }

    @f
    public static final A filterIndexed(A a0, m m0, q q0) {
        return ChannelsKt__DeprecatedKt.filterIndexed(a0, m0, q0);
    }

    public static A filterIndexed$default(A a0, m m0, q q0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.filterIndexed$default(a0, m0, q0, v, object0);
    }

    @f
    public static final A filterNot(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.filterNot(a0, m0, p0);
    }

    public static A filterNot$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.filterNot$default(a0, m0, p0, v, object0);
    }

    public static final A filterNotNull(A a0) {
        return ChannelsKt__DeprecatedKt.filterNotNull(a0);
    }

    @f
    public static final Object filterNotNullTo(A a0, Collection collection0, d d0) {
        return ChannelsKt__DeprecatedKt.filterNotNullTo(a0, collection0, d0);
    }

    @f
    public static final Object filterNotNullTo(A a0, C c0, d d0) {
        return ChannelsKt__DeprecatedKt.filterNotNullTo(a0, c0, d0);
    }

    @f
    public static final Object first(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.first(a0, d0);
    }

    @f
    public static final Object firstOrNull(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.firstOrNull(a0, d0);
    }

    @f
    public static final A flatMap(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.flatMap(a0, m0, p0);
    }

    public static A flatMap$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.flatMap$default(a0, m0, p0, v, object0);
    }

    @f
    public static final Object indexOf(A a0, Object object0, d d0) {
        return ChannelsKt__DeprecatedKt.indexOf(a0, object0, d0);
    }

    @f
    public static final Object last(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.last(a0, d0);
    }

    @f
    public static final Object lastIndexOf(A a0, Object object0, d d0) {
        return ChannelsKt__DeprecatedKt.lastIndexOf(a0, object0, d0);
    }

    @f
    public static final Object lastOrNull(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.lastOrNull(a0, d0);
    }

    public static final A map(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.map(a0, m0, p0);
    }

    public static A map$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.map$default(a0, m0, p0, v, object0);
    }

    public static final A mapIndexed(A a0, m m0, q q0) {
        return ChannelsKt__DeprecatedKt.mapIndexed(a0, m0, q0);
    }

    public static A mapIndexed$default(A a0, m m0, q q0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.mapIndexed$default(a0, m0, q0, v, object0);
    }

    @f
    public static final A mapIndexedNotNull(A a0, m m0, q q0) {
        return ChannelsKt__DeprecatedKt.mapIndexedNotNull(a0, m0, q0);
    }

    public static A mapIndexedNotNull$default(A a0, m m0, q q0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.mapIndexedNotNull$default(a0, m0, q0, v, object0);
    }

    @f
    public static final A mapNotNull(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.mapNotNull(a0, m0, p0);
    }

    public static A mapNotNull$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.mapNotNull$default(a0, m0, p0, v, object0);
    }

    @f
    public static final Object maxWith(A a0, Comparator comparator0, d d0) {
        return ChannelsKt__DeprecatedKt.maxWith(a0, comparator0, d0);
    }

    @f
    public static final Object minWith(A a0, Comparator comparator0, d d0) {
        return ChannelsKt__DeprecatedKt.minWith(a0, comparator0, d0);
    }

    @f
    public static final Object none(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.none(a0, d0);
    }

    @f
    public static final g onReceiveOrNull(A a0) {
        return ChannelsKt__Channels_commonKt.onReceiveOrNull(a0);
    }

    @f
    public static final Object receiveOrNull(A a0, d d0) {
        return ChannelsKt__Channels_commonKt.receiveOrNull(a0, d0);
    }

    @f
    public static final A requireNoNulls(A a0) {
        return ChannelsKt__DeprecatedKt.requireNoNulls(a0);
    }

    @f
    public static final void sendBlocking(C c0, Object object0) {
        ChannelsKt__ChannelsKt.sendBlocking(c0, object0);
    }

    @f
    public static final Object single(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.single(a0, d0);
    }

    @f
    public static final Object singleOrNull(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.singleOrNull(a0, d0);
    }

    @f
    public static final A take(A a0, int v, m m0) {
        return ChannelsKt__DeprecatedKt.take(a0, v, m0);
    }

    public static A take$default(A a0, int v, m m0, int v1, Object object0) {
        return ChannelsKt__DeprecatedKt.take$default(a0, v, m0, v1, object0);
    }

    @f
    public static final A takeWhile(A a0, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.takeWhile(a0, m0, p0);
    }

    public static A takeWhile$default(A a0, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.takeWhile$default(a0, m0, p0, v, object0);
    }

    public static final Object toChannel(A a0, C c0, d d0) {
        return ChannelsKt__DeprecatedKt.toChannel(a0, c0, d0);
    }

    public static final Object toCollection(A a0, Collection collection0, d d0) {
        return ChannelsKt__DeprecatedKt.toCollection(a0, collection0, d0);
    }

    public static final Object toList(A a0, d d0) {
        return ChannelsKt__Channels_commonKt.toList(a0, d0);
    }

    public static final Object toMap(A a0, Map map0, d d0) {
        return ChannelsKt__DeprecatedKt.toMap(a0, map0, d0);
    }

    @f
    public static final Object toMap(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.toMap(a0, d0);
    }

    @f
    public static final Object toMutableList(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.toMutableList(a0, d0);
    }

    public static final Object toMutableSet(A a0, d d0) {
        return ChannelsKt__DeprecatedKt.toMutableSet(a0, d0);
    }

    @f
    public static final Object toSet(A a0, d d0) {
        return t.toMutableSet(a0, d0);
    }

    public static final Object trySendBlocking(C c0, Object object0) {
        return ChannelsKt__ChannelsKt.trySendBlocking(c0, object0);
    }

    @f
    public static final A withIndex(A a0, m m0) {
        return ChannelsKt__DeprecatedKt.withIndex(a0, m0);
    }

    public static A withIndex$default(A a0, m m0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.withIndex$default(a0, m0, v, object0);
    }

    @f
    public static final A zip(A a0, A a1) {
        return ChannelsKt__DeprecatedKt.zip(a0, a1);
    }

    public static final A zip(A a0, A a1, m m0, p p0) {
        return ChannelsKt__DeprecatedKt.zip(a0, a1, m0, p0);
    }

    public static A zip$default(A a0, A a1, m m0, p p0, int v, Object object0) {
        return ChannelsKt__DeprecatedKt.zip$default(a0, a1, m0, p0, v, object0);
    }
}

