package com.keymatchclovis.fig.app.use_case

class CreateProductUseCase : UseCase<Unit, Unit> {
    override fun exec(input: Unit): Result<Unit> {
        return Result.success(Unit)
    }
}