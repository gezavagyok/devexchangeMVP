package com.example.devexchangemvp.model.selection

/**
 * A selection is a “view” on part of the model.
 */
interface Selection<T> {
    fun get(): T
    fun set(value: T)
}