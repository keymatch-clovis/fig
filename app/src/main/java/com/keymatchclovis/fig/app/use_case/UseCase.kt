package com.keymatchclovis.fig.app.use_case

interface UseCase<I, O> {
    fun exec(input: I): Result<O>
}