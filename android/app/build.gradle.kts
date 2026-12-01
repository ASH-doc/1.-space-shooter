plugins {
    id("com.android.application")
}

// The version comes from the git tag (v9 -> 9) when built by GitHub Actions.
val appVersion = (project.findProperty("appVersion") as String?)?.toIntOrNull() ?: 1

// Private signing key. It is never committed (see .gitignore and android/signing/README.md).
// On GitHub Actions it comes from repository secrets; on this Mac, from android/signing/.
val signingDir = rootProject.file("signing")
val keystoreFile: File = System.getenv("STARWAKE_KEYSTORE")?.let { file(it) }
    ?: File(signingDir, "starwake-release.p12")
val keystorePassword: String? = System.getenv("STARWAKE_KEYSTORE_PASSWORD")?.trim()
    ?: File(signingDir, "keystore-password.txt").takeIf { it.exists() }?.readText()?.trim()
val canSign = keystoreFile.exists() && !keystorePassword.isNullOrEmpty()

android {
    namespace = "com.ashdoc.starwake"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ashdoc.starwake"
        minSdk = 26
        targetSdk = 35
        versionCode = appVersion
        versionName = "v$appVersion"
    }

    signingConfigs {
        create("starwake") {
            if (canSign) {
                storeFile = keystoreFile
                storeType = "pkcs12"
                storePassword = keystorePassword
                keyAlias = "starwake"
                keyPassword = keystorePassword
            }
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            if (canSign) signingConfig = signingConfigs.getByName("starwake")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    sourceSets {
        getByName("main") {
            assets.srcDir(layout.buildDirectory.dir("generated/web"))
        }
    }
}

// Copies the game (../../index.html, the same file as the web version) into the app.
// The online Google Fonts links are swapped for the copies bundled in assets/fonts,
// so the app works with no internet connection.
val copyGame by tasks.registering {
    val src = rootProject.file("../index.html")
    val outDir = layout.buildDirectory.dir("generated/web")
    inputs.file(src)
    outputs.dir(outDir)
    doLast {
        val html = src.readText()
        val fontLinks = Regex("""<link[^>]*fonts\.(googleapis|gstatic)\.com[^>]*>\s*""")
        val found = fontLinks.findAll(html).count()
        check(found == 3) { "Expected 3 Google Fonts links in index.html, found $found" }
        val out = fontLinks.replace(html, "")
            .replaceFirst("<title>", "<link rel=\"stylesheet\" href=\"fonts/fonts.css\">\n<title>")
        check(!out.contains("fonts.googleapis.com")) { "Google Fonts link left in the app copy" }
        val dir = outDir.get().asFile
        dir.mkdirs()
        File(dir, "index.html").writeText(out)
    }
}

tasks.named("preBuild") { dependsOn(copyGame) }

// Stop early with a clear message instead of producing an APK that phones refuse to install.
tasks.matching { it.name == "assembleRelease" }.configureEach {
    doFirst {
        check(canSign) {
            "No signing key. On GitHub add the STARWAKE_KEYSTORE_B64 and STARWAKE_KEYSTORE_PASSWORD " +
                "secrets; on a Mac put starwake-release.p12 and keystore-password.txt in android/signing/."
        }
    }
}
