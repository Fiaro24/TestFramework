import unittest


class TestFramework:
    def __init__(self):
        self.results = []

    def assert_equal(self, left, right, message=""):
        if left != right:
            raise AssertionError(message or f"{left!r} != {right!r}")

    def assert_true(self, value, message=""):
        if not value:
            raise AssertionError(message or f"{value!r} is not truthy")

    def run(self, tests):
        self.results = []
        for test in tests:
            try:
                test()
                self.results.append((test.__name__, True, ""))
            except AssertionError as err:
                self.results.append((test.__name__, False, str(err)))
        return self.results


class TestMyFramework(unittest.TestCase):
    def test_assert_equal_success(self):
        framework = TestFramework()
        framework.assert_equal(2 + 2, 4)

    def test_assert_equal_failure_raises(self):
        framework = TestFramework()
        with self.assertRaises(AssertionError):
            framework.assert_equal("foo", "bar")

    def test_run_collects_success_and_failure(self):
        framework = TestFramework()

        def ok():
            framework.assert_true(True)

        def ko():
            framework.assert_equal(1, 2, "expected failure")

        results = framework.run([ok, ko])

        self.assertEqual(results[0], ("ok", True, ""))
        self.assertEqual(results[1], ("ko", False, "expected failure"))


if __name__ == "__main__":
    unittest.main()
