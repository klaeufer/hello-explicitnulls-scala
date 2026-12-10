/** Checks the greeting example under explicit nulls. */
class Test extends munit.FunSuite:

  test("An alpha word even when trimmed should have length 5"):
    assert(Main.hello.length == 5)

