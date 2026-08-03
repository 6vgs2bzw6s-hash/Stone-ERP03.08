import com.github.spotbugs.snom.Confidence
import com.github.spotbugs.snom.Effort
import com.github.spotbugs.snom.SpotBugsTask
import org.gradle.api.plugins.quality.Checkstyle
import org.gradle.api.plugins.quality.Pmd

plugins {
    checkstyle
    pmd
    id("com.diffplug.spotless")
    id("com.github.spotbugs")
}

spotless {
    java {
        target("src/*/java/**/*.java")
        googleJavaFormat(libs.versions.google.java.format.get())
        trimTrailingWhitespace()
        endWithNewline()
    }
    format("misc") {
        target("*.gradle.kts", "**/*.gradle.kts", "*.md", "**/*.md", ".gitignore", ".gitattributes")
        targetExclude("**/.gradle/**", "**/build/**")
        trimTrailingWhitespace()
        endWithNewline()
    }
}

checkstyle {
    toolVersion = libs.versions.checkstyle.get()
    configFile = rootProject.file("config/checkstyle/checkstyle.xml")
    isShowViolations = true
}

pmd {
    toolVersion = libs.versions.pmd.get()
    ruleSets = listOf("category/java/bestpractices.xml", "category/java/errorprone.xml")
    isConsoleOutput = true
}

spotbugs {
    toolVersion.set(libs.versions.spotbugs.get())
    effort.set(Effort.MAX)
    reportLevel.set(Confidence.LOW)
}

tasks.withType<Checkstyle>().configureEach {
    reports {
        xml.required.set(false)
        html.required.set(true)
    }
}

tasks.withType<Pmd>().configureEach {
    reports {
        xml.required.set(false)
        html.required.set(true)
    }
}

tasks.withType<SpotBugsTask>().configureEach {
    reports {
        html.required.set(true)
        xml.required.set(false)
    }
}
