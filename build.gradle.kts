plugins {
    alias(libs.plugins.micronaut.openapi)
    alias(libs.plugins.micronaut.library)
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.micronaut.serde:micronaut-serde-api")
}

micronaut {
    version("4.10.8")
    openapi {
        client("testClient", file("src/main/resources/api/api.yaml")) {
            apiPackageName = "com.example.client"
            modelPackageName = "com.example.models"
            clientId = "testClient"
            // Setting enumUnknownDefaultCase to true should:
            // 1. Add UNKNOWN_DEFAULT_OPEN_API constant to all enums  ✅ works
            // 2. Make fromValue() return UNKNOWN_DEFAULT_OPEN_API for unknown values instead of throwing ❌ broken
            additionalProperties.put("enumUnknownDefaultCase", "true")
        }
    }
}

