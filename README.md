# Reproducer: `enumUnknownDefaultCase` does not update `fromValue()` in `JavaMicronautClientCodegen`

## Summary

When `enumUnknownDefaultCase` is set to `true` via `additionalProperties`, the generator correctly adds the
`UNKNOWN_DEFAULT_OPEN_API` constant to the enum, but the `fromValue()` method is **not updated** to return it
for unknown values. It still throws `IllegalArgumentException`, making the constant useless for its intended
purpose.

## Steps to reproduce

```bash
./gradlew generateTestClientOpenApiModels
```

Then inspect the generated `Status.java`:

```
build/generated/openapi/generateTestClientOpenApiModels/src/main/java/com/example/models/Status.java
```

## Actual generated `fromValue()`

```java
@JsonCreator
public static Status fromValue(String value) {
    if (!VALUE_MAPPING.containsKey(value)) {
        throw new IllegalArgumentException("Unexpected value '" + value + "'");  // always throws
    }
    return VALUE_MAPPING.get(value);
}
```

`UNKNOWN_DEFAULT_OPEN_API` is present in the enum but never returned.

## Expected generated `fromValue()`

```java
@JsonCreator
public static Status fromValue(String value) {
    Status result = VALUE_MAPPING.get(value);
    if (result == null) {
        return UNKNOWN_DEFAULT_OPEN_API;  // safe fallback for unknown values
    }
    return result;
}
```

## Environment

- Plugin: `io.micronaut.openapi` version `4.6.1`
- Generator: `JavaMicronautClientCodegen`
- Gradle: `9.3.0`
