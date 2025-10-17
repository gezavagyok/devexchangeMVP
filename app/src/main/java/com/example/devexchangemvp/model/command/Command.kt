package com.example.devexchangemvp.model.command

/**
 * Commands represent operations that mutate the model.
 */
interface Command {
    fun execute()
}