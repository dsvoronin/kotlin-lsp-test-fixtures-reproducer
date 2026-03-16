package sample

import org.junit.jupiter.api.Test

class FooTest {
    @Test
    fun referencesTestFixture() {
        val foo: Foo = FooStub()
        foo.bar()
    }
}
