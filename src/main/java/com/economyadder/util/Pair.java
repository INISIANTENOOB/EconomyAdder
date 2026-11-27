package com.economyadder.util;

import lombok.AllArgsConstructor;

/**
 * @author INISIANTENOOB
 */
@AllArgsConstructor(staticName = "of")
public class Pair<K, T> {

    private final K key;
    private final T value;

    public K getLeft() { return key; }

    public T getRight() { return value; }

}
