# Red build (I0.2)

I deliberately included a bug in `toString` method in `Version` record. Instead of formatting using the major, minor and patch components, the minor was duplicated in the place of patch.

The round-trip test shows the minor (2) repeated in place of the patch: expected 1.2.3, but was 1.2.2.
Based on this report, I would notice in the test name what are the methods that are being called and inspect the behavior of each one.

This run was recorded before the class was renamed to `VersionTest` and test method changed to `toStringThenParse_returnsSameVersion`.

## Maven output
```
./mvnw verify
...
[ERROR] Tests run: 3, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.095 s <<< FAILURE! -- in com.acme.conveyor.AppTest
[ERROR] com.acme.conveyor.AppTest.ParseVersion_ToStringParse_Roundtrip -- Time elapsed: 0.055 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <1.2.3> but was: <1.2.2>
...
	at com.acme.conveyor.AppTest.ParseVersion_ToStringParse_Roundtrip(AppTest.java:25)
...
[ERROR]   AppTest.ParseVersion_ToStringParse_Roundtrip:25 expected: <1.2.3> but was: <1.2.2>
...
[INFO] BUILD FAILURE
```
